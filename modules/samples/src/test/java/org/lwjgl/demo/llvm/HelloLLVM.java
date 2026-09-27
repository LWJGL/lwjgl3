/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.llvm;

import org.lwjgl.*;
import org.lwjgl.llvm.*;
import org.lwjgl.system.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.lang.reflect.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;
import java.util.concurrent.*;

import static org.lwjgl.llvm.LLVMAnalysis.*;
import static org.lwjgl.llvm.LLVMBitWriter.*;
import static org.lwjgl.llvm.LLVMCore.*;
import static org.lwjgl.llvm.LLVMExecutionEngine.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.testng.Assert.*;

public final class HelloLLVM {

    @FFMFunctionAddress
    interface Sum {
        Sum INSTANCE = ffmGenerate(Sum.class, MethodHandles.lookup());
        int sum(MemorySegment functionAddress, int x, int y);
    }

    private HelloLLVM() { }

    static void main() {
        try {
            //noinspection ResultOfMethodCallIgnored
            LLVMCore.getLibrary();
        } catch (UnsatisfiedLinkError e) {
            throw new IllegalStateException(
                """
                Please configure the LLVM shared libraries path with:
                \t-Dorg.lwjgl.llvm.libname=<LLVM shared library path> or
                \t-Dorg.lwjgl.librarypath=<path that contains LLVM shared libraries>""", e);
        }

        var module = LLVMModuleCreateWithName("LWJGL");
        if (LLVMCore.getLibrary().getFunctionAddress("LLVMSetSourceFileName") != NULL) { // LLVM 7+
            LLVMSetSourceFileName(module, "lwjgl.c");
        }

        try (var stack = stackPush()) {
            var functionType = LLVMFunctionType(
                LLVMInt32Type(),
                stack.pointers(
                    LLVMInt32Type(),
                    LLVMInt32Type()
                ),
                false
            );
            var sum = LLVMAddFunction(module, "sum", functionType);

            var builder = LLVMCreateBuilder();
            try {
                var entry = LLVMAppendBasicBlock(sum, "entry");
                LLVMPositionBuilderAtEnd(builder, entry);

                var tmp = LLVMBuildAdd(
                    builder,
                    LLVMGetParam(sum, 0),
                    LLVMGetParam(sum, 1),
                    "tmp"
                );
                LLVMBuildRet(builder, tmp);
            } finally {
                LLVMDisposeBuilder(builder);
            }

            var error = stack.callocPointer(1);

            check(LLVMVerifyModule(module, LLVMReturnStatusAction, error), error);

            // Write out bitcode to file
            if (LLVMWriteBitcodeToFile(module, "sum.bc") != 0) {
                System.err.println("error writing bitcode to file, skipping");
            }

            // Print LLVM IR
            System.out.println(LLVMPrintModuleToString(module));

            // Test execution engines
            var pp = stack.callocPointer(1);

            testExecutionEngineInterpreter(module, sum, pp, error, stack);
            testExecutionEngineMCJIT(module, "sum", pp, error);
        } finally {
            LLVMDisposeModule(module);
        }
    }


    private static void testExecutionEngineInterpreter(long module, long sum, PointerBuffer pp, PointerBuffer error, MemoryStack stack) {
        LLVMLinkInInterpreter();

        check(LLVMCreateInterpreterForModule(pp, module, error), error);

        var interpreter = pp.get(0);

        // Test
        var rand = ThreadLocalRandom.current();
        for (var i = 0; i < 100; i++) {
            var x = rand.nextInt();
            var y = rand.nextInt();

            var gvX = LLVMCreateGenericValueOfInt(LLVMInt32Type(), x, false);
            var gvY = LLVMCreateGenericValueOfInt(LLVMInt32Type(), y, false);

            long gvResult;
            try (var frame = stack.push()) {
                gvResult = LLVMRunFunction(interpreter, sum, frame.pointers(gvX, gvY));
            }

            assertEquals((int)LLVMGenericValueToInt(gvResult, false), x + y);

            LLVMDisposeGenericValue(gvResult);
            LLVMDisposeGenericValue(gvY);
            LLVMDisposeGenericValue(gvX);
        }

        // Clean-up
        LLVMRemoveModule(interpreter, module, pp, error);
        LLVMDisposeExecutionEngine(interpreter);
    }

    private static void testExecutionEngineMCJIT(long module, String functionName, PointerBuffer pp, PointerBuffer error) {
        LLVMLinkInMCJIT();
        LLVMInitializeAllTargetInfos();
        LLVMInitializeAllTargets();
        LLVMInitializeAllTargetMCs();
        //LLVMInitializeAllAsmParsers();
        LLVMInitializeAllAsmPrinters();
        //LLVMInitializeAllDisassemblers();

        check(LLVMCreateExecutionEngineForModule(pp, module, error), error);

        var engine = pp.get(0);

        var functionAddress = LLVMGetFunctionAddress(engine, functionName);

        // Test
        var rand = ThreadLocalRandom.current();
        for (var i = 0; i < 100; i++) {
            var x = rand.nextInt();
            var y = rand.nextInt();

            var result = Sum.INSTANCE.sum(MemorySegment.ofAddress(functionAddress), x, y);

            assertEquals(result, x + y);
        }

        // Clean-up
        LLVMRemoveModule(engine, module, pp, error);
        LLVMDisposeExecutionEngine(engine);
    }

    private static void check(boolean result, PointerBuffer error) {
        if (error.get(0) != NULL) {
            var message = error.getStringUTF8(0);
            if (!message.isEmpty()) {
                System.err.println("Error: " + message);
            }
            LLVMCore.$.DisposeMessage(error.get(0));
            error.put(0, NULL);
        }
        if (result) {
            throw new IllegalStateException();
        }
    }

    public static void LLVMInitializeAllTargetInfos()   { LLVMInitialize("TargetInfo"); }
    public static void LLVMInitializeAllTargets()       { LLVMInitialize("Target"); }
    public static void LLVMInitializeAllTargetMCs()     { LLVMInitialize("TargetMC"); }
    public static void LLVMInitializeAllAsmPrinters()   { LLVMInitialize("AsmPrinter"); }
    public static void LLVMInitializeAllAsmParsers()    { LLVMInitialize("AsmParser"); }
    public static void LLVMInitializeAllDisassemblers() { LLVMInitialize("Disassembler"); }

    private static void LLVMInitialize(String type) {
        for (var target : new String[] {
            "AArch64",
            "AMDGPU",
            "ARM",
            "Mips",
            "PowerPC",
            "RISCV",
            "WebAssembly",
            "X86"
        }) {
            var functionName = "LLVMInitialize" + target + type;
            if (LLVMCore.getLibrary().getFunctionAddress(functionName) == NULL) {
                continue;
            }

            try {
                var m = Class
                    .forName("org.lwjgl.llvm.LLVMTarget" + target)
                    .getDeclaredMethod(functionName);

                if (m.getReturnType() != void.class) {
                    continue;
                }

                var modifiers = m.getModifiers();
                if (!(Modifier.isPublic(modifiers) && Modifier.isStatic(modifiers))) {
                    continue;
                }

                m.invoke(null);
            } catch (ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
