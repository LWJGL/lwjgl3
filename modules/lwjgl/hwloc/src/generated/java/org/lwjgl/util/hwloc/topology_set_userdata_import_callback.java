/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.hwloc;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke (* anonymous)} */
@FunctionalInterface
@NativeType("void (*) (hwloc_topology_t, hwloc_obj_t, char const *, void const *, size_t)")
public interface topology_set_userdata_import_callback extends Callback {

    UpcallBinder<topology_set_userdata_import_callback> $ = ffmUpcall(topology_set_userdata_import_callback.class, HWLoc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<topology_set_userdata_import_callback> binder() { return $; }

    /** Creates a {@code topology_set_userdata_import_callback} instance from the specified function pointer. */
    static topology_set_userdata_import_callback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable topology_set_userdata_import_callback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code topology_set_userdata_import_callback} instance that delegates to the specified callback. */
    static topology_set_userdata_import_callback create(topology_set_userdata_import_callback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (hwloc_topology_t topology, hwloc_obj_t obj, char const * name, void const * buffer, size_t length)} */
    void invoke(@FFMPointer @NativeType("hwloc_topology_t") long topology, @FFMPointer @NativeType("hwloc_obj_t") long obj, @FFMPointer @NativeType("char const *") long name, @FFMPointer @NativeType("void const *") long buffer, @FFMPointer @NativeType("size_t") long length);

}