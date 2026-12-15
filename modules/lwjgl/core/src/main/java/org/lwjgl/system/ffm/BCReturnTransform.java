/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import java.lang.classfile.*;
import java.lang.constant.*;
import java.lang.reflect.*;

import static java.lang.constant.ConstantDescs.*;
import static org.lwjgl.system.ffm.BCDescriptors.*;
import static org.lwjgl.system.ffm.BCUtil.*;

record BCReturnTransform(
    int bufferIndex, int bufferSlot,
    SizeCarrier sizeCarrier, boolean unsigned,
    int sizeOutputIndex, int sizeOutputSlot
) {

    static BCReturnTransform create(
        CodeBuilder cb,
        MethodTypeDesc methodTypeDesc, Method method, Parameter[] parameters, int parameterOffset,
        FFMReturn returnAnnotation, int allocatorSlot
    ) {
        var bufferIndex = returnAnnotation.value();

        var sizeInputIndex = -1;
        for (var p = 0; p < methodTypeDesc.parameterCount(); p++) {
            if (parameters[p].isAnnotationPresent(FFMReturn.Size.class)) {
                sizeInputIndex = p;
                break;
            }
        }

        if (sizeInputIndex == -1) {
            if (CD_MemorySegment.equals(methodTypeDesc.returnType()) || CD_String.equals(methodTypeDesc.returnType())) {
                throw new IllegalStateException("Missing @FFMReturn.Size annotation");
            }
        }

        // Output storage and returned lengths use the C width, independent of the argument carrier.
        var sizeType = sizeInputIndex == -1
            ? method.getReturnType()
            : parameters[sizeInputIndex].getType();
        var sizeElement = sizeInputIndex == -1
            ? method
            : parameters[sizeInputIndex];
        var sizeCarrier = SizeCarrier.get(BCCall.valueLayout(sizeElement, sizeType).carrier());

        var unsigned = UnsignedABI.isUnsigned(sizeElement, sizeType);

        var returnOutputAnnotation = method.getAnnotation(FFMReturn.SizeOut.class);

        var sizeOutputIndex = returnOutputAnnotation == null ? -1 : returnOutputAnnotation.value();
        var sizeOutputSlot  = sizeOutputIndex == -1 ? -1 : allocateOutputSlot(cb, sizeCarrier, allocatorSlot);

        var bufferSlot = cb.allocateLocal(TypeKind.REFERENCE);

        if (sizeInputIndex == -1) {
            cb.aload(allocatorSlot);
            sizeCarrier
                .allocateSingle(cb)
                .astore(bufferSlot);
        } else {
            var slot = cb.parameterSlot(sizeInputIndex + parameterOffset);
            var kind = TypeKind.from(methodTypeDesc.parameterType(sizeInputIndex));

            cb
                .aload(allocatorSlot)
                .loadLocal(kind, slot);
            if (kind == TypeKind.LONG && sizeCarrier == SizeCarrier.INT) {
                cb.l2i(); // C long on Windows
            }
            buildByteSize(cb, method, sizeCarrier, unsigned);
            cb
                .invokeinterface(CD_SegmentAllocator, "allocate", BCDescriptors.MTD_MemorySegment_long)
                .astore(bufferSlot);
        }

        return new BCReturnTransform(
            bufferIndex, bufferSlot,
            sizeCarrier, unsigned,
            sizeOutputIndex, sizeOutputSlot
        );
    }

    private static int allocateOutputSlot(CodeBuilder cb, SizeCarrier sizeCarrier, int allocatorSlot) {
        var slot = cb.allocateLocal(TypeKind.REFERENCE);
        cb.aload(allocatorSlot);
        sizeCarrier
            .allocateSingle(cb)
            .astore(slot);
        return slot;
    }

    private static void buildByteSize(CodeBuilder cb, Method method, SizeCarrier carrier, boolean unsigned) {
        if (unsigned && carrier != SizeCarrier.LONG) {
            BCCall.zeroExtend(cb, carrier.layout.carrier());
        }
        if (carrier != SizeCarrier.LONG && !(unsigned && carrier == SizeCarrier.INT)) {
            cb.i2l();
        }
        if (method.getReturnType() == String.class) {
            var width = getCharsetType(method).layout.byteSize();
            if (width != 1L) {
                cb
                    .loadConstant(width)
                    .lmul();
            }
        }
    }

    int loadOutputs(CodeBuilder cb, int index) {
        while (index == bufferIndex || index == sizeOutputIndex) {
            cb.aload(index == bufferIndex ? bufferSlot : sizeOutputSlot);
            index++;
        }
        return index;
    }

    void buildResult(CodeBuilder bcb, Method method) {
        if (method.getReturnType().isPrimitive()) {
            bcb
                .aload(bufferSlot)
                .getstatic(CD_ValueLayout, sizeCarrier.name, sizeCarrier.type)
                .lconst_0()
                .invokeinterface(CD_MemorySegment, "get", sizeCarrier.getter);
            if (method.getReturnType() == long.class && sizeCarrier == SizeCarrier.INT) {
                BCCall.widenCLong(bcb, method);
            }
        } else {
            // var _length = HANDLE.invokeExact(...);
            // ..or..
            // var _length = sizeOutputBuffer.get(layout, 0L);

            // return _buffer.asSlice(0L, (long)_length);
            // ..or..
            // var _array = _buffer.asSlice(0L, _lengthInBytes).toArray(ValueLayout.JAVA_BYTE);
            // _result = new String(_array, StandardCharsets.<charset>);
            var sizeSlot = bcb.allocateLocal(TypeKind.LONG);

            if (sizeOutputSlot != -1) {
                bcb
                    .aload(sizeOutputSlot)
                    .getstatic(CD_ValueLayout, sizeCarrier.name, sizeCarrier.type)
                    .lconst_0()
                    .invokeinterface(CD_MemorySegment, "get", sizeCarrier.getter);
            }
            buildByteSize(bcb, method, sizeCarrier, unsigned);
            bcb
                .lstore(sizeSlot)
                .aload(bufferSlot)
                .lconst_0()
                .lload(sizeSlot)
                .invokeinterface(CD_MemorySegment, "asSlice", MTD_MemorySegment_long_long);

            if (method.getReturnType() == String.class) {
                var arraySlot = bcb.allocateLocal(TypeKind.REFERENCE);
                bcb
                    .getstatic(CD_ValueLayout, "JAVA_BYTE", CD_ValueLayout$OfByte)
                    .invokeinterface(CD_MemorySegment, "toArray", MTD_byteArray_ValueLayout$OfByte)
                    .astore(arraySlot)
                    .new_(CD_String)
                    .dup()
                    .aload(arraySlot);
                buildCharsetInstance(bcb, getCharsetType(method))
                    .invokespecial(CD_String, INIT_NAME, MTD_void_byteArray_Charset);
            }
        }
    }
}