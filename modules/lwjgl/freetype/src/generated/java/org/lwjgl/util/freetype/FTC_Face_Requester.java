/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.freetype;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke FTC_Face_Requester} */
@FunctionalInterface
@NativeType("FTC_Face_Requester")
public interface FTC_Face_Requester extends Callback {

    UpcallBinder<FTC_Face_Requester> $ = ffmUpcall(FTC_Face_Requester.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FTC_Face_Requester> binder() { return $; }

    /** Creates a {@code FTC_Face_Requester} instance from the specified function pointer. */
    static FTC_Face_Requester create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FTC_Face_Requester createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FTC_Face_Requester} instance that delegates to the specified callback. */
    static FTC_Face_Requester create(FTC_Face_Requester instance) { return $.container(instance, instance.address()); }

    /** {@code FT_Error (* FTC_Face_Requester) (FTC_FaceID face_id, FT_Library library, FT_Pointer req_data, FT_Face * aface)} */
    @NativeType("FT_Error") int invoke(@FFMPointer @NativeType("FTC_FaceID") long face_id, @FFMPointer @NativeType("FT_Library") long library, @FFMPointer @NativeType("FT_Pointer") long req_data, @FFMPointer @NativeType("FT_Face *") long aface);

}