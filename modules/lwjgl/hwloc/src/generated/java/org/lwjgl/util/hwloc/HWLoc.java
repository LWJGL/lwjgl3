/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.hwloc;

import org.jspecify.annotations.*;

import java.lang.invoke.*;
import java.nio.*;
import java.util.Objects;
import java.util.regex.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class HWLoc {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary HWLOC = Library.loadNative(HWLoc.class, "org.lwjgl.hwloc", Configuration.HWLOC_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("hwloc")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(HWLOC, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("hwloc_")
    public interface Binding {
        @FFMPointer long bitmap_alloc();
        @FFMPointer long bitmap_alloc_full();
        void bitmap_free(@FFMNullable @FFMPointer long bitmap);
        @FFMPointer long bitmap_dup(@FFMNullable @FFMPointer long bitmap);
        int bitmap_copy(@FFMPointer long dst, @FFMPointer long src);
        int bitmap_snprintf(@FFMNullable @FFMPointer long buf, long buflen, @FFMPointer long bitmap);
        int bitmap_asprintf(@FFMPointer long strp, @FFMPointer long bitmap);
        int bitmap_sscanf(@FFMPointer long bitmap, @FFMPointer long string);
        int bitmap_list_snprintf(@FFMNullable @FFMPointer long buf, long buflen, @FFMPointer long bitmap);
        int bitmap_list_asprintf(@FFMPointer long strp, @FFMPointer long bitmap);
        int bitmap_list_sscanf(@FFMPointer long bitmap, @FFMPointer long string);
        int bitmap_taskset_snprintf(@FFMNullable @FFMPointer long buf, long buflen, @FFMPointer long bitmap);
        int bitmap_taskset_asprintf(@FFMPointer long strp, @FFMPointer long bitmap);
        int bitmap_taskset_sscanf(@FFMPointer long bitmap, @FFMPointer long string);
        void bitmap_zero(@FFMPointer long bitmap);
        void bitmap_fill(@FFMPointer long bitmap);
        int bitmap_only(@FFMPointer long bitmap, @FFMUnsigned int id);
        int bitmap_allbut(@FFMPointer long bitmap, @FFMUnsigned int id);
        int bitmap_from_ulong(@FFMPointer long bitmap, @FFMCLong @FFMUnsigned long mask);
        int bitmap_from_ith_ulong(@FFMPointer long bitmap, @FFMUnsigned int i, @FFMCLong @FFMUnsigned long mask);
        int bitmap_from_ulongs(@FFMPointer long bitmap, @FFMUnsigned int nr, @FFMPointer long masks);
        int bitmap_set(@FFMPointer long bitmap, @FFMUnsigned int id);
        int bitmap_set_range(@FFMPointer long bitmap, @FFMUnsigned int begin, int end);
        int bitmap_set_ith_ulong(@FFMPointer long bitmap, @FFMUnsigned int i, @FFMCLong @FFMUnsigned long mask);
        int bitmap_clr(@FFMPointer long bitmap, @FFMUnsigned int id);
        int bitmap_clr_range(@FFMPointer long bitmap, @FFMUnsigned int begin, int end);
        int bitmap_singlify(@FFMPointer long bitmap);
        @FFMCLong @FFMUnsigned long bitmap_to_ulong(@FFMPointer long bitmap);
        @FFMCLong @FFMUnsigned long bitmap_to_ith_ulong(@FFMPointer long bitmap, @FFMUnsigned int i);
        int bitmap_to_ulongs(@FFMPointer long bitmap, @FFMUnsigned int nr, @FFMPointer long masks);
        int bitmap_nr_ulongs(@FFMPointer long bitmap);
        @FFMBooleanInt boolean bitmap_isset(@FFMPointer long bitmap, @FFMUnsigned int id);
        @FFMBooleanInt boolean bitmap_iszero(@FFMPointer long bitmap);
        @FFMBooleanInt boolean bitmap_isfull(@FFMPointer long bitmap);
        int bitmap_first(@FFMPointer long bitmap);
        int bitmap_next(@FFMPointer long bitmap, int prev);
        int bitmap_last(@FFMPointer long bitmap);
        int bitmap_weight(@FFMPointer long bitmap);
        int bitmap_first_unset(@FFMPointer long bitmap);
        int bitmap_next_unset(@FFMPointer long bitmap, int prev);
        int bitmap_last_unset(@FFMPointer long bitmap);
        int bitmap_or(@FFMPointer long res, @FFMPointer long bitmap1, @FFMPointer long bitmap2);
        int bitmap_and(@FFMPointer long res, @FFMPointer long bitmap1, @FFMPointer long bitmap2);
        int bitmap_andnot(@FFMPointer long res, @FFMPointer long bitmap1, @FFMPointer long bitmap2);
        int bitmap_xor(@FFMPointer long res, @FFMPointer long bitmap1, @FFMPointer long bitmap2);
        int bitmap_not(@FFMPointer long res, @FFMPointer long bitmap);
        @FFMBooleanInt boolean bitmap_intersects(@FFMPointer long bitmap1, @FFMPointer long bitmap2);
        @FFMBooleanInt boolean bitmap_isincluded(@FFMPointer long sub_bitmap, @FFMPointer long super_bitmap);
        @FFMBooleanInt boolean bitmap_isequal(@FFMPointer long bitmap1, @FFMPointer long bitmap2);
        int bitmap_compare_first(@FFMPointer long bitmap1, @FFMPointer long bitmap2);
        int bitmap_compare(@FFMPointer long bitmap1, @FFMPointer long bitmap2);
        int get_api_version();
        int compare_types(@FFMUnsigned int type1, @FFMUnsigned int type2);
        int topology_init(@FFMPointer long topologyp);
        int topology_load(@FFMPointer long topology);
        void topology_destroy(@FFMPointer long topology);
        int topology_dup(@FFMPointer long newtopology, @FFMPointer long oldtopology);
        int topology_abi_check(@FFMPointer long topology);
        void topology_check(@FFMPointer long topology);
        int topology_get_depth(@FFMPointer long topology);
        int get_type_depth(@FFMPointer long topology, @FFMUnsigned int type);
        int get_type_depth_with_attr(@FFMPointer long topology, @FFMUnsigned int type, @FFMNullable @FFMPointer long attrp, long attrsize);
        int get_memory_parents_depth(@FFMPointer long topology);
        int get_depth_type(@FFMPointer long topology, int depth);
        int get_nbobjs_by_depth(@FFMPointer long topology, int depth);
        @FFMPointer long get_obj_by_depth(@FFMPointer long topology, int depth, @FFMUnsigned int idx);
        @FFMPointer long obj_type_string(@FFMUnsigned int type);
        int obj_type_snprintf(@FFMNullable @FFMPointer long string, long size, @FFMPointer long obj, @FFMCLong @FFMUnsigned long flags, @FFMNullable @FFMPointer long topology);
        int obj_attr_snprintf(@FFMPointer long string, long size, @FFMPointer long obj, @FFMPointer long separator, @FFMCLong @FFMUnsigned long flags, @FFMNullable @FFMPointer long topology);
        int type_sscanf(@FFMPointer long string, @FFMPointer long typep, @FFMNullable @FFMPointer long attrp, long attrsize);
        int modify_infos(@FFMPointer long infos, @FFMCLong @FFMUnsigned long operation, @FFMPointer long name, @FFMPointer long value);
        @FFMPointer long topology_get_infos(@FFMPointer long topology);
        int obj_set_subtype(@FFMPointer long topology, @FFMPointer long obj, @FFMNullable @FFMPointer long subtype);
        int set_cpubind(@FFMPointer long topology, @FFMPointer long set, int flags);
        int get_cpubind(@FFMPointer long topology, @FFMPointer long set, int flags);
        @FFMName("hwloc_set_proc_cpubind")
        int set_proc_cpubind_pid(@FFMPointer long topology, @FFMUnsigned int pid, @FFMPointer long set, int flags);
        @FFMName("hwloc_set_proc_cpubind")
        int set_proc_cpubind_handle(@FFMPointer long topology, @FFMPointer long pid, @FFMPointer long set, int flags);
        @FFMName("hwloc_get_proc_cpubind")
        int get_proc_cpubind_pid(@FFMPointer long topology, @FFMUnsigned int pid, @FFMPointer long set, int flags);
        @FFMName("hwloc_get_proc_cpubind")
        int get_proc_cpubind_handle(@FFMPointer long topology, @FFMPointer long pid, @FFMPointer long set, int flags);
        @FFMName("hwloc_set_thread_cpubind")
        int set_thread_cpubind_pthread(@FFMPointer long topology, @FFMCLong @FFMUnsigned long thread, @FFMPointer long set, int flags);
        @FFMName("hwloc_set_thread_cpubind")
        int set_thread_cpubind_handle(@FFMPointer long topology, @FFMPointer long thread, @FFMPointer long set, int flags);
        @FFMName("hwloc_get_thread_cpubind")
        int get_thread_cpubind_pthread(@FFMPointer long topology, @FFMCLong @FFMUnsigned long thread, @FFMPointer long set, int flags);
        @FFMName("hwloc_get_thread_cpubind")
        int get_thread_cpubind_handle(@FFMPointer long topology, @FFMPointer long thread, @FFMPointer long set, int flags);
        int get_last_cpu_location(@FFMPointer long topology, @FFMPointer long set, int flags);
        @FFMName("hwloc_get_proc_last_cpu_location")
        int get_proc_last_cpu_location_pid(@FFMPointer long topology, @FFMUnsigned int pid, @FFMPointer long set, int flags);
        @FFMName("hwloc_get_proc_last_cpu_location")
        int get_proc_last_cpu_location_handle(@FFMPointer long topology, @FFMPointer long pid, @FFMPointer long set, int flags);
        int set_membind(@FFMPointer long topology, @FFMPointer long set, int policy, int flags);
        int get_membind(@FFMPointer long topology, @FFMPointer long set, @FFMPointer long policy, int flags);
        @FFMName("hwloc_set_proc_membind")
        int set_proc_membind_pid(@FFMPointer long topology, @FFMUnsigned int pid, @FFMPointer long set, int policy, int flags);
        @FFMName("hwloc_set_proc_membind")
        int set_proc_membind_handle(@FFMPointer long topology, @FFMPointer long pid, @FFMPointer long set, int policy, int flags);
        @FFMName("hwloc_get_proc_membind")
        int get_proc_membind_pid(@FFMPointer long topology, @FFMUnsigned int pid, @FFMPointer long set, @FFMPointer long policy, int flags);
        @FFMName("hwloc_get_proc_membind")
        int get_proc_membind_handle(@FFMPointer long topology, @FFMPointer long pid, @FFMPointer long set, @FFMPointer long policy, int flags);
        int set_area_membind(@FFMPointer long topology, @FFMPointer long addr, long len, @FFMPointer long set, int policy, int flags);
        int get_area_membind(@FFMPointer long topology, @FFMPointer long addr, long len, @FFMPointer long set, @FFMPointer long policy, int flags);
        int get_area_memlocation(@FFMPointer long topology, @FFMPointer long addr, long len, @FFMPointer long set, int flags);
        @FFMPointer long alloc(@FFMPointer long topology, long len);
        @FFMPointer long alloc_membind(@FFMPointer long topology, long len, @FFMPointer long set, int policy, int flags);
        int free(@FFMPointer long topology, @FFMPointer long addr, long len);
        @FFMName("hwloc_topology_set_pid")
        int topology_set_pid_pid(@FFMPointer long topology, @FFMUnsigned int pid);
        @FFMName("hwloc_topology_set_pid")
        int topology_set_pid_handle(@FFMPointer long topology, @FFMPointer long pid);
        int topology_set_synthetic(@FFMPointer long topology, @FFMPointer long description);
        int topology_set_xml(@FFMPointer long topology, @FFMPointer long xmlpath);
        int topology_set_xmlbuffer(@FFMPointer long topology, @FFMPointer long buffer, int size);
        int topology_set_components(@FFMPointer long topology, @FFMCLong @FFMUnsigned long flags, @FFMPointer long name);
        int topology_set_flags(@FFMPointer long topology, @FFMCLong @FFMUnsigned long flags);
        @FFMCLong @FFMUnsigned long topology_get_flags(@FFMPointer long topology);
        @FFMBooleanInt boolean topology_is_thissystem(@FFMPointer long topology);
        @FFMPointer long topology_get_support(@FFMPointer long topology);
        int topology_set_type_filter(@FFMPointer long topology, @FFMUnsigned int type, @FFMUnsigned int filter);
        int topology_get_type_filter(@FFMPointer long topology, @FFMUnsigned int type, @FFMPointer long filter);
        int topology_set_all_types_filter(@FFMPointer long topology, @FFMUnsigned int filter);
        int topology_set_cache_types_filter(@FFMPointer long topology, @FFMUnsigned int filter);
        int topology_set_icache_types_filter(@FFMPointer long topology, @FFMUnsigned int filter);
        int topology_set_io_types_filter(@FFMPointer long topology, @FFMUnsigned int filter);
        void topology_set_userdata(@FFMPointer long topology, @FFMNullable @FFMPointer long userdata);
        @FFMPointer long topology_get_userdata(@FFMPointer long topology);
        int topology_restrict(@FFMPointer long topology, @FFMPointer long set, @FFMCLong @FFMUnsigned long flags);
        int topology_allow(@FFMPointer long topology, @FFMPointer long cpuset, @FFMPointer long nodeset, @FFMCLong @FFMUnsigned long flags);
        @FFMPointer long topology_insert_misc_object(@FFMPointer long topology, @FFMPointer long parent, @FFMPointer long name);
        @FFMPointer long topology_alloc_group_object(@FFMPointer long topology);
        int topology_free_group_object(@FFMPointer long topology, @FFMPointer long group);
        @FFMPointer long topology_insert_group_object(@FFMPointer long topology, @FFMPointer long group);
        int obj_add_other_obj_sets(@FFMPointer long dst, @FFMPointer long src);
        int topology_refresh(@FFMPointer long topology);
        @FFMBooleanInt boolean obj_type_is_normal(@FFMUnsigned int type);
        @FFMBooleanInt boolean obj_type_is_io(@FFMUnsigned int type);
        @FFMBooleanInt boolean obj_type_is_memory(@FFMUnsigned int type);
        @FFMBooleanInt boolean obj_type_is_cache(@FFMUnsigned int type);
        @FFMBooleanInt boolean obj_type_is_dcache(@FFMUnsigned int type);
        @FFMBooleanInt boolean obj_type_is_icache(@FFMUnsigned int type);
        int get_largest_objs_inside_cpuset(@FFMPointer long topology, @FFMPointer long set, @FFMPointer long objs, int max);
        int bitmap_singlify_per_core(@FFMPointer long topology, @FFMPointer long cpuset, @FFMUnsigned int which);
        int get_closest_objs(@FFMPointer long topology, @FFMPointer long src, @FFMPointer long objs, @FFMUnsigned int max);
        @FFMPointer long get_obj_with_same_locality(@FFMPointer long topology, @FFMPointer long src, @FFMUnsigned int type, @FFMNullable @FFMPointer long subtype, @FFMNullable @FFMPointer long nameprefix, @FFMCLong @FFMUnsigned long flags);
        @FFMPointer long topology_get_complete_cpuset(@FFMPointer long topology);
        @FFMPointer long topology_get_topology_cpuset(@FFMPointer long topology);
        @FFMPointer long topology_get_allowed_cpuset(@FFMPointer long topology);
        @FFMPointer long topology_get_complete_nodeset(@FFMPointer long topology);
        @FFMPointer long topology_get_topology_nodeset(@FFMPointer long topology);
        @FFMPointer long topology_get_allowed_nodeset(@FFMPointer long topology);
        int get_pci_busid_cpuset(@FFMPointer long topology, @FFMPointer long cpuset, @FFMUnsigned int domain, @FFMUnsigned int bus, @FFMUnsigned int dev, @FFMUnsigned int func);
        int memattr_get_by_name(@FFMPointer long topology, @FFMPointer long name, @FFMPointer long id);
        int get_local_numanode_objs(@FFMPointer long topology, @FFMPointer long location, @FFMPointer long nr, @FFMPointer long nodes, @FFMCLong @FFMUnsigned long flags);
        int topology_get_default_nodeset(@FFMPointer long topology, @FFMPointer long nodeset, @FFMCLong @FFMUnsigned long flags);
        int memattr_get_value(@FFMPointer long topology, @FFMUnsigned int attribute, @FFMPointer long target_node, @FFMNullable @FFMPointer long initiator, @FFMCLong @FFMUnsigned long flags, @FFMPointer long value);
        int memattr_get_best_target(@FFMPointer long topology, @FFMUnsigned int attribute, @FFMNullable @FFMPointer long initiator, @FFMCLong @FFMUnsigned long flags, @FFMPointer long best_target, @FFMNullable @FFMPointer long value);
        int memattr_get_best_initiator(@FFMPointer long topology, @FFMUnsigned int attribute, @FFMPointer long target_node, @FFMCLong @FFMUnsigned long flags, @FFMPointer long best_initiator, @FFMNullable @FFMPointer long value);
        int memattr_get_targets(@FFMPointer long topology, @FFMUnsigned int attribute, @FFMNullable @FFMPointer long initiator, @FFMCLong @FFMUnsigned long flags, @FFMPointer long nr, @FFMPointer long targets, @FFMNullable @FFMPointer long values);
        int memattr_get_initiators(@FFMPointer long topology, @FFMUnsigned int attribute, @FFMPointer long target_node, @FFMCLong @FFMUnsigned long flags, @FFMPointer long nr, @FFMPointer long initiators, @FFMNullable @FFMPointer long values);
        int memattr_get_name(@FFMPointer long topology, @FFMUnsigned int attribute, @FFMPointer long name);
        int memattr_get_flags(@FFMPointer long topology, @FFMUnsigned int attribute, @FFMPointer long flags);
        int memattr_register(@FFMPointer long topology, @FFMPointer long name, @FFMCLong @FFMUnsigned long flags, @FFMPointer long id);
        int memattr_set_value(@FFMPointer long topology, @FFMUnsigned int attribute, @FFMPointer long target_node, @FFMNullable @FFMPointer long initiator, @FFMCLong @FFMUnsigned long flags, long value);
        int memtiers_get_nr(@FFMPointer long topology, @FFMCLong @FFMUnsigned long flags);
        int memtiers_get_info(@FFMPointer long topology, @FFMUnsigned int tier_index, @FFMNullable @FFMPointer long nodeset, @FFMNullable @FFMPointer long kinds, @FFMNullable @FFMPointer long infosp, @FFMCLong @FFMUnsigned long flags);
        int cpukinds_get_nr(@FFMPointer long topology, @FFMCLong @FFMUnsigned long flags);
        int cpukinds_get_by_cpuset(@FFMPointer long topology, @FFMPointer long cpuset, @FFMCLong @FFMUnsigned long flags);
        int cpukinds_get_info(@FFMPointer long topology, @FFMUnsigned int kind_index, @FFMNullable @FFMPointer long cpuset, @FFMNullable @FFMPointer long efficiency, @FFMPointer long infosp, @FFMCLong @FFMUnsigned long flags);
        int cpukinds_register(@FFMPointer long topology, @FFMPointer long cpuset, int forced_efficiency, @FFMNullable @FFMPointer long infos, @FFMCLong @FFMUnsigned long flags);
        int topology_export_xml(@FFMPointer long topology, @FFMPointer long xmlpath, @FFMCLong @FFMUnsigned long flags);
        int topology_export_xmlbuffer(@FFMPointer long topology, @FFMPointer long xmlbuffer, @FFMPointer long buflen, @FFMCLong @FFMUnsigned long flags);
        void free_xmlbuffer(@FFMPointer long topology, @FFMPointer long xmlbuffer);
        void topology_set_userdata_export_callback(@FFMPointer long topology, @FFMPointer long export_cb);
        int export_obj_userdata(@FFMNullable @FFMPointer long reserved, @FFMPointer long topology, @FFMPointer long obj, @FFMPointer long name, @FFMPointer long buffer, long length);
        int export_obj_userdata_base64(@FFMNullable @FFMPointer long reserved, @FFMPointer long topology, @FFMPointer long obj, @FFMPointer long name, @FFMPointer long buffer, long length);
        void topology_set_userdata_import_callback(@FFMPointer long topology, @FFMPointer long import_cb);
        int topology_export_synthetic(@FFMPointer long topology, @FFMPointer long buffer, long buflen, @FFMCLong @FFMUnsigned long flags);
        int distances_get(@FFMPointer long topology, @FFMPointer long nr, @FFMPointer long distances, @FFMCLong @FFMUnsigned long kind, @FFMCLong @FFMUnsigned long flags);
        int distances_get_by_depth(@FFMPointer long topology, int depth, @FFMPointer long nr, @FFMPointer long distances, @FFMCLong @FFMUnsigned long kind, @FFMCLong @FFMUnsigned long flags);
        int distances_get_by_type(@FFMPointer long topology, @FFMUnsigned int type, @FFMPointer long nr, @FFMPointer long distances, @FFMCLong @FFMUnsigned long kind, @FFMCLong @FFMUnsigned long flags);
        int distances_get_by_name(@FFMPointer long topology, @FFMPointer long name, @FFMPointer long nr, @FFMPointer long distances, @FFMCLong @FFMUnsigned long flags);
        @FFMPointer long distances_get_name(@FFMPointer long topology, @FFMPointer long distances);
        void distances_release(@FFMPointer long topology, @FFMPointer long distances);
        int distances_transform(@FFMPointer long topology, @FFMPointer long distances, @FFMUnsigned int transform, @FFMNullable @FFMPointer long transform_attr, @FFMCLong @FFMUnsigned long flags);
        @FFMPointer long distances_add_create(@FFMPointer long topology, @FFMNullable @FFMPointer long name, @FFMCLong @FFMUnsigned long kind, @FFMCLong @FFMUnsigned long flags);
        int distances_add_values(@FFMPointer long topology, @FFMPointer long handle, @FFMUnsigned int nbobjs, @FFMPointer long objs, @FFMPointer long values, @FFMCLong @FFMUnsigned long flags);
        int distances_add_commit(@FFMPointer long topology, @FFMPointer long handle, @FFMCLong @FFMUnsigned long flags);
        int distances_remove(@FFMPointer long topology);
        int distances_remove_by_depth(@FFMPointer long topology, int depth);
        int distances_release_remove(@FFMPointer long topology, @FFMPointer long distances);
        int topology_diff_build(@FFMPointer long topology, @FFMPointer long newtopology, @FFMCLong @FFMUnsigned long flags, @FFMPointer long diff);
        int topology_diff_apply(@FFMPointer long topology, @FFMPointer long diff, @FFMCLong @FFMUnsigned long flags);
        int topology_diff_destroy(@FFMPointer long diff);
        int topology_diff_load_xml(@FFMPointer long xmlpath, @FFMPointer long diff, @FFMPointer long refname);
        int topology_diff_export_xml(@FFMPointer long diff, @FFMPointer long refname, @FFMPointer long xmlpath);
        int topology_diff_load_xmlbuffer(@FFMPointer long xmlbuffer, int buflen, @FFMPointer long diff, @FFMPointer long refname);
        int topology_diff_export_xmlbuffer(@FFMPointer long diff, @FFMPointer long refname, @FFMPointer long xmlbuffer, @FFMPointer long buflen);
    }

    /** Returns the HWLOC {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return HWLOC;
    }

    public static final int HWLOC_API_VERSION = 0x30000;

    public static final int HWLOC_COMPONENT_ABI = 8;

    public static final int HWLOC_TYPE_UNORDERED = Integer.MAX_VALUE;

    public static final int HWLOC_UNKNOWN_INDEX = -1;

    public static final int
        HWLOC_OBJ_TYPE_MIN   = 0,
        HWLOC_OBJ_MACHINE    = 0,
        HWLOC_OBJ_PACKAGE    = 1,
        HWLOC_OBJ_DIE        = 2,
        HWLOC_OBJ_CORE       = 3,
        HWLOC_OBJ_PU         = 4,
        HWLOC_OBJ_L1CACHE    = 5,
        HWLOC_OBJ_L2CACHE    = 6,
        HWLOC_OBJ_L3CACHE    = 7,
        HWLOC_OBJ_L4CACHE    = 8,
        HWLOC_OBJ_L5CACHE    = 9,
        HWLOC_OBJ_L1ICACHE   = 10,
        HWLOC_OBJ_L2ICACHE   = 11,
        HWLOC_OBJ_L3ICACHE   = 12,
        HWLOC_OBJ_GROUP      = 13,
        HWLOC_OBJ_NUMANODE   = 14,
        HWLOC_OBJ_MEMCACHE   = 15,
        HWLOC_OBJ_BRIDGE     = 16,
        HWLOC_OBJ_PCI_DEVICE = 17,
        HWLOC_OBJ_OS_DEVICE  = 18,
        HWLOC_OBJ_MISC       = 19,
        HWLOC_OBJ_TYPE_MAX   = 20;

    public static final int
        HWLOC_OBJ_CACHE_UNIFIED     = 0,
        HWLOC_OBJ_CACHE_DATA        = 1,
        HWLOC_OBJ_CACHE_INSTRUCTION = 2;

    public static final int
        HWLOC_OBJ_BRIDGE_HOST = 0,
        HWLOC_OBJ_BRIDGE_PCI  = 1;

    public static final int
        HWLOC_OBJ_OSDEV_STORAGE     = 1 << 0,
        HWLOC_OBJ_OSDEV_MEMORY      = 1 << 1,
        HWLOC_OBJ_OSDEV_GPU         = 1 << 2,
        HWLOC_OBJ_OSDEV_COPROC      = 1 << 3,
        HWLOC_OBJ_OSDEV_NETWORK     = 1 << 4,
        HWLOC_OBJ_OSDEV_OPENFABRICS = 1 << 5,
        HWLOC_OBJ_OSDEV_DMA         = 1 << 6;

    public static final int
        HWLOC_TYPE_DEPTH_UNKNOWN    = -1,
        HWLOC_TYPE_DEPTH_MULTIPLE   = -2,
        HWLOC_TYPE_DEPTH_NUMANODE   = -3,
        HWLOC_TYPE_DEPTH_BRIDGE     = -4,
        HWLOC_TYPE_DEPTH_PCI_DEVICE = -5,
        HWLOC_TYPE_DEPTH_OS_DEVICE  = -6,
        HWLOC_TYPE_DEPTH_MISC       = -7,
        HWLOC_TYPE_DEPTH_MEMCACHE   = -8;

    public static final int
        HWLOC_OBJ_SNPRINTF_FLAG_LONG_NAMES  = 1<<1,
        HWLOC_OBJ_SNPRINTF_FLAG_SHORT_NAMES = 1<<2,
        HWLOC_OBJ_SNPRINTF_FLAG_MORE_ATTRS  = 1<<3,
        HWLOC_OBJ_SNPRINTF_FLAG_NO_UNITS    = 1<<4,
        HWLOC_OBJ_SNPRINTF_FLAG_UNITS_1000  = 1<<5,
        HWLOC_OBJ_SNPRINTF_FLAG_OLD_VERBOSE = 1<<0;

    public static final int
        HWLOC_CPUBIND_PROCESS   = 1<<0,
        HWLOC_CPUBIND_THREAD    = 1<<1,
        HWLOC_CPUBIND_STRICT    = 1<<2,
        HWLOC_CPUBIND_NOMEMBIND = 1<<3;

    public static final int
        HWLOC_MEMBIND_DEFAULT             = 0,
        HWLOC_MEMBIND_FIRSTTOUCH          = 1,
        HWLOC_MEMBIND_BIND                = 2,
        HWLOC_MEMBIND_INTERLEAVE          = 3,
        HWLOC_MEMBIND_WEIGHTED_INTERLEAVE = 5,
        HWLOC_MEMBIND_NEXTTOUCH           = 4,
        HWLOC_MEMBIND_MIXED               = -1;

    public static final int
        HWLOC_MEMBIND_PROCESS   = 1<<0,
        HWLOC_MEMBIND_THREAD    = 1<<1,
        HWLOC_MEMBIND_STRICT    = 1<<2,
        HWLOC_MEMBIND_MIGRATE   = 1<<3,
        HWLOC_MEMBIND_NOCPUBIND = 1<<4,
        HWLOC_MEMBIND_BYNODESET = 1<<5;

    public static final int HWLOC_TOPOLOGY_COMPONENTS_FLAG_BLACKLIST = 1<<0;

    public static final int
        HWLOC_TOPOLOGY_FLAG_INCLUDE_DISALLOWED           = 1<<0,
        HWLOC_TOPOLOGY_FLAG_IS_THISSYSTEM                = 1<<1,
        HWLOC_TOPOLOGY_FLAG_THISSYSTEM_ALLOWED_RESOURCES = 1<<2,
        HWLOC_TOPOLOGY_FLAG_IMPORT_SUPPORT               = 1<<3,
        HWLOC_TOPOLOGY_FLAG_RESTRICT_TO_CPUBINDING       = 1<<4,
        HWLOC_TOPOLOGY_FLAG_RESTRICT_TO_MEMBINDING       = 1<<5,
        HWLOC_TOPOLOGY_FLAG_DONT_CHANGE_BINDING          = 1<<6,
        HWLOC_TOPOLOGY_FLAG_NO_DISTANCES                 = 1<<7,
        HWLOC_TOPOLOGY_FLAG_NO_MEMATTRS                  = 1<<8,
        HWLOC_TOPOLOGY_FLAG_NO_CPUKINDS                  = 1<<9;

    public static final int
        HWLOC_TYPE_FILTER_KEEP_ALL       = 0,
        HWLOC_TYPE_FILTER_KEEP_NONE      = 1,
        HWLOC_TYPE_FILTER_KEEP_STRUCTURE = 2,
        HWLOC_TYPE_FILTER_KEEP_IMPORTANT = 3;

    public static final int
        HWLOC_RESTRICT_FLAG_REMOVE_CPULESS = 1<<0,
        HWLOC_RESTRICT_FLAG_BYNODESET      = 1<<3,
        HWLOC_RESTRICT_FLAG_REMOVE_MEMLESS = 1<<4,
        HWLOC_RESTRICT_FLAG_ADAPT_MISC     = 1<<1,
        HWLOC_RESTRICT_FLAG_ADAPT_IO       = 1<<2;

    public static final int
        HWLOC_ALLOW_FLAG_ALL                = 1<<0,
        HWLOC_ALLOW_FLAG_LOCAL_RESTRICTIONS = 1<<1,
        HWLOC_ALLOW_FLAG_CUSTOM             = 1<<2;

    public static final int
        HWLOC_MODIFY_INFOS_OP_ADD        = 1<<0,
        HWLOC_MODIFY_INFOS_OP_ADD_UNIQUE = 1<<1,
        HWLOC_MODIFY_INFOS_OP_REPLACE    = 1<<2,
        HWLOC_MODIFY_INFOS_OP_REMOVE     = 1<<3;

    public static final int HWLOC_DISTRIB_FLAG_REVERSE = 1<<0;

    public static final int
        HWLOC_MEMATTR_ID_CAPACITY        = 0,
        HWLOC_MEMATTR_ID_LOCALITY        = 1,
        HWLOC_MEMATTR_ID_BANDWIDTH       = 2,
        HWLOC_MEMATTR_ID_READ_BANDWIDTH  = 4,
        HWLOC_MEMATTR_ID_WRITE_BANDWIDTH = 5,
        HWLOC_MEMATTR_ID_LATENCY         = 3,
        HWLOC_MEMATTR_ID_READ_LATENCY    = 6,
        HWLOC_MEMATTR_ID_WRITE_LATENCY   = 7;

    public static final int
        HWLOC_LOCATION_TYPE_CPUSET = 1,
        HWLOC_LOCATION_TYPE_OBJECT = 0;

    public static final int
        HWLOC_LOCAL_NUMANODE_FLAG_LARGER_LOCALITY    = 1<<0,
        HWLOC_LOCAL_NUMANODE_FLAG_SMALLER_LOCALITY   = 1<<1,
        HWLOC_LOCAL_NUMANODE_FLAG_INTERSECT_LOCALITY = 1<<3,
        HWLOC_LOCAL_NUMANODE_FLAG_ALL                = 1<<2;

    public static final int
        HWLOC_MEMATTR_FLAG_HIGHER_FIRST   = 1<<0,
        HWLOC_MEMATTR_FLAG_LOWER_FIRST    = 1<<1,
        HWLOC_MEMATTR_FLAG_NEED_INITIATOR = 1<<2;

    public static final int HWLOC_TOPOLOGY_EXPORT_XML_FLAG_V2 = 1<<1;

    public static final int
        HWLOC_TOPOLOGY_EXPORT_SYNTHETIC_FLAG_NO_EXTENDED_TYPES = 1<<0,
        HWLOC_TOPOLOGY_EXPORT_SYNTHETIC_FLAG_NO_ATTRS          = 1<<1,
        HWLOC_TOPOLOGY_EXPORT_SYNTHETIC_FLAG_IGNORE_MEMORY     = 1<<2;

    public static final int
        HWLOC_DISTANCES_KIND_FROM_OS             = 1<<0,
        HWLOC_DISTANCES_KIND_FROM_USER           = 1<<1,
        HWLOC_DISTANCES_KIND_VALUE_LATENCY       = 1<<2,
        HWLOC_DISTANCES_KIND_VALUE_BANDWIDTH     = 1<<3,
        HWLOC_DISTANCES_KIND_VALUE_HOPS          = 1<<5,
        HWLOC_DISTANCES_KIND_HETEROGENEOUS_TYPES = 1<<4;

    public static final int
        HWLOC_DISTANCES_TRANSFORM_REMOVE_NULL        = 0,
        HWLOC_DISTANCES_TRANSFORM_LINKS              = 1,
        HWLOC_DISTANCES_TRANSFORM_MERGE_SWITCH_PORTS = 2,
        HWLOC_DISTANCES_TRANSFORM_TRANSITIVE_CLOSURE = 3;

    public static final int
        HWLOC_DISTANCES_ADD_FLAG_GROUP            = 1<<0,
        HWLOC_DISTANCES_ADD_FLAG_GROUP_INACCURATE = 1<<1;

    public static final int
        HWLOC_TOPOLOGY_DIFF_OBJ_ATTR_SIZE = 0,
        HWLOC_TOPOLOGY_DIFF_OBJ_ATTR_NAME = 1,
        HWLOC_TOPOLOGY_DIFF_OBJ_ATTR_INFO = 2;

    public static final int
        HWLOC_TOPOLOGY_DIFF_OBJ_ATTR    = 0,
        HWLOC_TOPOLOGY_DIFF_TOO_COMPLEX = 1;

    public static final int HWLOC_TOPOLOGY_DIFF_APPLY_REVERSE = 1<<0;

    protected HWLoc() {
        throw new UnsupportedOperationException();
    }

    // --- [ hwloc_bitmap_alloc ] ---

    /** {@code hwloc_bitmap_t hwloc_bitmap_alloc(void)} */
    public static @NativeType("hwloc_bitmap_t") long hwloc_bitmap_alloc() {
        return $.bitmap_alloc();
    }

    // --- [ hwloc_bitmap_alloc_full ] ---

    /** {@code hwloc_bitmap_t hwloc_bitmap_alloc_full(void)} */
    public static @NativeType("hwloc_bitmap_t") long hwloc_bitmap_alloc_full() {
        return $.bitmap_alloc_full();
    }

    // --- [ hwloc_bitmap_free ] ---

    /** {@code void hwloc_bitmap_free(hwloc_bitmap_t bitmap)} */
    public static void hwloc_bitmap_free(@NativeType("hwloc_bitmap_t") long bitmap) {
        $.bitmap_free(bitmap);
    }

    // --- [ hwloc_bitmap_dup ] ---

    /** {@code hwloc_bitmap_t hwloc_bitmap_dup(hwloc_const_bitmap_t bitmap)} */
    public static @NativeType("hwloc_bitmap_t") long hwloc_bitmap_dup(@NativeType("hwloc_const_bitmap_t") long bitmap) {
        return $.bitmap_dup(bitmap);
    }

    // --- [ hwloc_bitmap_copy ] ---

    /** {@code int hwloc_bitmap_copy(hwloc_bitmap_t dst, hwloc_const_bitmap_t src)} */
    public static int hwloc_bitmap_copy(@NativeType("hwloc_bitmap_t") long dst, @NativeType("hwloc_const_bitmap_t") long src) {
        return $.bitmap_copy(dst, src);
    }

    // --- [ hwloc_bitmap_snprintf ] ---

    /** {@code int hwloc_bitmap_snprintf(char * buf, size_t buflen, hwloc_const_bitmap_t bitmap)} */
    public static int hwloc_bitmap_snprintf(@Nullable @NativeType("char *") ByteBuffer buf, @NativeType("hwloc_const_bitmap_t") long bitmap) {
        return $.bitmap_snprintf(memAddressSafe(buf), (long)remainingSafe(buf), bitmap);
    }

    // --- [ hwloc_bitmap_asprintf ] ---

    /** {@code int hwloc_bitmap_asprintf(char ** strp, hwloc_const_bitmap_t bitmap)} */
    public static int hwloc_bitmap_asprintf(@NativeType("char **") PointerBuffer strp, @NativeType("hwloc_const_bitmap_t") long bitmap) {
        if (CHECKS) {
            check(strp, 1);
        }
        return $.bitmap_asprintf(memAddress(strp), bitmap);
    }

    // --- [ hwloc_bitmap_sscanf ] ---

    /** {@code int hwloc_bitmap_sscanf(hwloc_bitmap_t bitmap, char const * string)} */
    public static int hwloc_bitmap_sscanf(@NativeType("hwloc_bitmap_t") long bitmap, @NativeType("char const *") ByteBuffer string) {
        if (CHECKS) {
            checkNT1(string);
        }
        return $.bitmap_sscanf(bitmap, memAddress(string));
    }

    /** {@code int hwloc_bitmap_sscanf(hwloc_bitmap_t bitmap, char const * string)} */
    public static int hwloc_bitmap_sscanf(@NativeType("hwloc_bitmap_t") long bitmap, @NativeType("char const *") CharSequence string) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(string, true);
            var stringEncoded = stack.getPointerAddress();
            return $.bitmap_sscanf(bitmap, stringEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_bitmap_list_snprintf ] ---

    /** {@code int hwloc_bitmap_list_snprintf(char * buf, size_t buflen, hwloc_const_bitmap_t bitmap)} */
    public static int hwloc_bitmap_list_snprintf(@Nullable @NativeType("char *") ByteBuffer buf, @NativeType("hwloc_const_bitmap_t") long bitmap) {
        return $.bitmap_list_snprintf(memAddressSafe(buf), (long)remainingSafe(buf), bitmap);
    }

    // --- [ hwloc_bitmap_list_asprintf ] ---

    /** {@code int hwloc_bitmap_list_asprintf(char ** strp, hwloc_const_bitmap_t bitmap)} */
    public static int hwloc_bitmap_list_asprintf(@NativeType("char **") PointerBuffer strp, @NativeType("hwloc_const_bitmap_t") long bitmap) {
        if (CHECKS) {
            check(strp, 1);
        }
        return $.bitmap_list_asprintf(memAddress(strp), bitmap);
    }

    // --- [ hwloc_bitmap_list_sscanf ] ---

    /** {@code int hwloc_bitmap_list_sscanf(hwloc_bitmap_t bitmap, char const * string)} */
    public static int hwloc_bitmap_list_sscanf(@NativeType("hwloc_bitmap_t") long bitmap, @NativeType("char const *") ByteBuffer string) {
        if (CHECKS) {
            checkNT1(string);
        }
        return $.bitmap_list_sscanf(bitmap, memAddress(string));
    }

    /** {@code int hwloc_bitmap_list_sscanf(hwloc_bitmap_t bitmap, char const * string)} */
    public static int hwloc_bitmap_list_sscanf(@NativeType("hwloc_bitmap_t") long bitmap, @NativeType("char const *") CharSequence string) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(string, true);
            var stringEncoded = stack.getPointerAddress();
            return $.bitmap_list_sscanf(bitmap, stringEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_bitmap_taskset_snprintf ] ---

    /** {@code int hwloc_bitmap_taskset_snprintf(char * buf, size_t buflen, hwloc_const_bitmap_t bitmap)} */
    public static int hwloc_bitmap_taskset_snprintf(@Nullable @NativeType("char *") ByteBuffer buf, @NativeType("hwloc_const_bitmap_t") long bitmap) {
        return $.bitmap_taskset_snprintf(memAddressSafe(buf), (long)remainingSafe(buf), bitmap);
    }

    // --- [ hwloc_bitmap_taskset_asprintf ] ---

    /** {@code int hwloc_bitmap_taskset_asprintf(char ** strp, hwloc_const_bitmap_t bitmap)} */
    public static int hwloc_bitmap_taskset_asprintf(@NativeType("char **") PointerBuffer strp, @NativeType("hwloc_const_bitmap_t") long bitmap) {
        if (CHECKS) {
            check(strp, 1);
        }
        return $.bitmap_taskset_asprintf(memAddress(strp), bitmap);
    }

    // --- [ hwloc_bitmap_taskset_sscanf ] ---

    /** {@code int hwloc_bitmap_taskset_sscanf(hwloc_bitmap_t bitmap, char const * string)} */
    public static int hwloc_bitmap_taskset_sscanf(@NativeType("hwloc_bitmap_t") long bitmap, @NativeType("char const *") ByteBuffer string) {
        if (CHECKS) {
            checkNT1(string);
        }
        return $.bitmap_taskset_sscanf(bitmap, memAddress(string));
    }

    /** {@code int hwloc_bitmap_taskset_sscanf(hwloc_bitmap_t bitmap, char const * string)} */
    public static int hwloc_bitmap_taskset_sscanf(@NativeType("hwloc_bitmap_t") long bitmap, @NativeType("char const *") CharSequence string) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(string, true);
            var stringEncoded = stack.getPointerAddress();
            return $.bitmap_taskset_sscanf(bitmap, stringEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_bitmap_zero ] ---

    /** {@code void hwloc_bitmap_zero(hwloc_bitmap_t bitmap)} */
    public static void hwloc_bitmap_zero(@NativeType("hwloc_bitmap_t") long bitmap) {
        $.bitmap_zero(bitmap);
    }

    // --- [ hwloc_bitmap_fill ] ---

    /** {@code void hwloc_bitmap_fill(hwloc_bitmap_t bitmap)} */
    public static void hwloc_bitmap_fill(@NativeType("hwloc_bitmap_t") long bitmap) {
        $.bitmap_fill(bitmap);
    }

    // --- [ hwloc_bitmap_only ] ---

    /** {@code int hwloc_bitmap_only(hwloc_bitmap_t bitmap, unsigned int id)} */
    public static int hwloc_bitmap_only(@NativeType("hwloc_bitmap_t") long bitmap, @NativeType("unsigned int") int id) {
        return $.bitmap_only(bitmap, id);
    }

    // --- [ hwloc_bitmap_allbut ] ---

    /** {@code int hwloc_bitmap_allbut(hwloc_bitmap_t bitmap, unsigned int id)} */
    public static int hwloc_bitmap_allbut(@NativeType("hwloc_bitmap_t") long bitmap, @NativeType("unsigned int") int id) {
        return $.bitmap_allbut(bitmap, id);
    }

    // --- [ hwloc_bitmap_from_ulong ] ---

    /** {@code int hwloc_bitmap_from_ulong(hwloc_bitmap_t bitmap, unsigned long mask)} */
    public static int hwloc_bitmap_from_ulong(@NativeType("hwloc_bitmap_t") long bitmap, @NativeType("unsigned long") long mask) {
        return $.bitmap_from_ulong(bitmap, mask);
    }

    // --- [ hwloc_bitmap_from_ith_ulong ] ---

    /** {@code int hwloc_bitmap_from_ith_ulong(hwloc_bitmap_t bitmap, unsigned int i, unsigned long mask)} */
    public static int hwloc_bitmap_from_ith_ulong(@NativeType("hwloc_bitmap_t") long bitmap, @NativeType("unsigned int") int i, @NativeType("unsigned long") long mask) {
        return $.bitmap_from_ith_ulong(bitmap, i, mask);
    }

    // --- [ hwloc_bitmap_from_ulongs ] ---

    /** {@code int hwloc_bitmap_from_ulongs(hwloc_bitmap_t bitmap, unsigned int nr, unsigned long const * masks)} */
    public static int hwloc_bitmap_from_ulongs(@NativeType("hwloc_bitmap_t") long bitmap, @NativeType("unsigned long const *") CLongBuffer masks) {
        return $.bitmap_from_ulongs(bitmap, masks.remaining(), memAddress(masks));
    }

    // --- [ hwloc_bitmap_set ] ---

    /** {@code int hwloc_bitmap_set(hwloc_bitmap_t bitmap, unsigned int id)} */
    public static int hwloc_bitmap_set(@NativeType("hwloc_bitmap_t") long bitmap, @NativeType("unsigned int") int id) {
        return $.bitmap_set(bitmap, id);
    }

    // --- [ hwloc_bitmap_set_range ] ---

    /** {@code int hwloc_bitmap_set_range(hwloc_bitmap_t bitmap, unsigned int begin, int end)} */
    public static int hwloc_bitmap_set_range(@NativeType("hwloc_bitmap_t") long bitmap, @NativeType("unsigned int") int begin, int end) {
        return $.bitmap_set_range(bitmap, begin, end);
    }

    // --- [ hwloc_bitmap_set_ith_ulong ] ---

    /** {@code int hwloc_bitmap_set_ith_ulong(hwloc_bitmap_t bitmap, unsigned int i, unsigned long mask)} */
    public static int hwloc_bitmap_set_ith_ulong(@NativeType("hwloc_bitmap_t") long bitmap, @NativeType("unsigned int") int i, @NativeType("unsigned long") long mask) {
        return $.bitmap_set_ith_ulong(bitmap, i, mask);
    }

    // --- [ hwloc_bitmap_clr ] ---

    /** {@code int hwloc_bitmap_clr(hwloc_bitmap_t bitmap, unsigned int id)} */
    public static int hwloc_bitmap_clr(@NativeType("hwloc_bitmap_t") long bitmap, @NativeType("unsigned int") int id) {
        return $.bitmap_clr(bitmap, id);
    }

    // --- [ hwloc_bitmap_clr_range ] ---

    /** {@code int hwloc_bitmap_clr_range(hwloc_bitmap_t bitmap, unsigned int begin, int end)} */
    public static int hwloc_bitmap_clr_range(@NativeType("hwloc_bitmap_t") long bitmap, @NativeType("unsigned int") int begin, int end) {
        return $.bitmap_clr_range(bitmap, begin, end);
    }

    // --- [ hwloc_bitmap_singlify ] ---

    /** {@code int hwloc_bitmap_singlify(hwloc_bitmap_t bitmap)} */
    public static int hwloc_bitmap_singlify(@NativeType("hwloc_bitmap_t") long bitmap) {
        return $.bitmap_singlify(bitmap);
    }

    // --- [ hwloc_bitmap_to_ulong ] ---

    /** {@code unsigned long hwloc_bitmap_to_ulong(hwloc_const_bitmap_t bitmap)} */
    public static @NativeType("unsigned long") long hwloc_bitmap_to_ulong(@NativeType("hwloc_const_bitmap_t") long bitmap) {
        return $.bitmap_to_ulong(bitmap);
    }

    // --- [ hwloc_bitmap_to_ith_ulong ] ---

    /** {@code unsigned long hwloc_bitmap_to_ith_ulong(hwloc_const_bitmap_t bitmap, unsigned int i)} */
    public static @NativeType("unsigned long") long hwloc_bitmap_to_ith_ulong(@NativeType("hwloc_const_bitmap_t") long bitmap, @NativeType("unsigned int") int i) {
        return $.bitmap_to_ith_ulong(bitmap, i);
    }

    // --- [ hwloc_bitmap_to_ulongs ] ---

    /** {@code int hwloc_bitmap_to_ulongs(hwloc_const_bitmap_t bitmap, unsigned int nr, unsigned long * masks)} */
    public static int hwloc_bitmap_to_ulongs(@NativeType("hwloc_const_bitmap_t") long bitmap, @NativeType("unsigned long *") CLongBuffer masks) {
        return $.bitmap_to_ulongs(bitmap, masks.remaining(), memAddress(masks));
    }

    // --- [ hwloc_bitmap_nr_ulongs ] ---

    /** {@code int hwloc_bitmap_nr_ulongs(hwloc_const_bitmap_t bitmap)} */
    public static int hwloc_bitmap_nr_ulongs(@NativeType("hwloc_const_bitmap_t") long bitmap) {
        return $.bitmap_nr_ulongs(bitmap);
    }

    // --- [ hwloc_bitmap_isset ] ---

    /** {@code int hwloc_bitmap_isset(hwloc_const_bitmap_t bitmap, unsigned int id)} */
    public static @NativeType("int") boolean hwloc_bitmap_isset(@NativeType("hwloc_const_bitmap_t") long bitmap, @NativeType("unsigned int") int id) {
        return $.bitmap_isset(bitmap, id);
    }

    // --- [ hwloc_bitmap_iszero ] ---

    /** {@code int hwloc_bitmap_iszero(hwloc_const_bitmap_t bitmap)} */
    public static @NativeType("int") boolean hwloc_bitmap_iszero(@NativeType("hwloc_const_bitmap_t") long bitmap) {
        return $.bitmap_iszero(bitmap);
    }

    // --- [ hwloc_bitmap_isfull ] ---

    /** {@code int hwloc_bitmap_isfull(hwloc_const_bitmap_t bitmap)} */
    public static @NativeType("int") boolean hwloc_bitmap_isfull(@NativeType("hwloc_const_bitmap_t") long bitmap) {
        return $.bitmap_isfull(bitmap);
    }

    // --- [ hwloc_bitmap_first ] ---

    /** {@code int hwloc_bitmap_first(hwloc_const_bitmap_t bitmap)} */
    public static int hwloc_bitmap_first(@NativeType("hwloc_const_bitmap_t") long bitmap) {
        return $.bitmap_first(bitmap);
    }

    // --- [ hwloc_bitmap_next ] ---

    /** {@code int hwloc_bitmap_next(hwloc_const_bitmap_t bitmap, int prev)} */
    public static int hwloc_bitmap_next(@NativeType("hwloc_const_bitmap_t") long bitmap, int prev) {
        return $.bitmap_next(bitmap, prev);
    }

    // --- [ hwloc_bitmap_last ] ---

    /** {@code int hwloc_bitmap_last(hwloc_const_bitmap_t bitmap)} */
    public static int hwloc_bitmap_last(@NativeType("hwloc_const_bitmap_t") long bitmap) {
        return $.bitmap_last(bitmap);
    }

    // --- [ hwloc_bitmap_weight ] ---

    /** {@code int hwloc_bitmap_weight(hwloc_const_bitmap_t bitmap)} */
    public static int hwloc_bitmap_weight(@NativeType("hwloc_const_bitmap_t") long bitmap) {
        return $.bitmap_weight(bitmap);
    }

    // --- [ hwloc_bitmap_first_unset ] ---

    /** {@code int hwloc_bitmap_first_unset(hwloc_const_bitmap_t bitmap)} */
    public static int hwloc_bitmap_first_unset(@NativeType("hwloc_const_bitmap_t") long bitmap) {
        return $.bitmap_first_unset(bitmap);
    }

    // --- [ hwloc_bitmap_next_unset ] ---

    /** {@code int hwloc_bitmap_next_unset(hwloc_const_bitmap_t bitmap, int prev)} */
    public static int hwloc_bitmap_next_unset(@NativeType("hwloc_const_bitmap_t") long bitmap, int prev) {
        return $.bitmap_next_unset(bitmap, prev);
    }

    // --- [ hwloc_bitmap_last_unset ] ---

    /** {@code int hwloc_bitmap_last_unset(hwloc_const_bitmap_t bitmap)} */
    public static int hwloc_bitmap_last_unset(@NativeType("hwloc_const_bitmap_t") long bitmap) {
        return $.bitmap_last_unset(bitmap);
    }

    // --- [ hwloc_bitmap_or ] ---

    /** {@code int hwloc_bitmap_or(hwloc_bitmap_t res, hwloc_const_bitmap_t bitmap1, hwloc_const_bitmap_t bitmap2)} */
    public static int hwloc_bitmap_or(@NativeType("hwloc_bitmap_t") long res, @NativeType("hwloc_const_bitmap_t") long bitmap1, @NativeType("hwloc_const_bitmap_t") long bitmap2) {
        return $.bitmap_or(res, bitmap1, bitmap2);
    }

    // --- [ hwloc_bitmap_and ] ---

    /** {@code int hwloc_bitmap_and(hwloc_bitmap_t res, hwloc_const_bitmap_t bitmap1, hwloc_const_bitmap_t bitmap2)} */
    public static int hwloc_bitmap_and(@NativeType("hwloc_bitmap_t") long res, @NativeType("hwloc_const_bitmap_t") long bitmap1, @NativeType("hwloc_const_bitmap_t") long bitmap2) {
        return $.bitmap_and(res, bitmap1, bitmap2);
    }

    // --- [ hwloc_bitmap_andnot ] ---

    /** {@code int hwloc_bitmap_andnot(hwloc_bitmap_t res, hwloc_const_bitmap_t bitmap1, hwloc_const_bitmap_t bitmap2)} */
    public static int hwloc_bitmap_andnot(@NativeType("hwloc_bitmap_t") long res, @NativeType("hwloc_const_bitmap_t") long bitmap1, @NativeType("hwloc_const_bitmap_t") long bitmap2) {
        return $.bitmap_andnot(res, bitmap1, bitmap2);
    }

    // --- [ hwloc_bitmap_xor ] ---

    /** {@code int hwloc_bitmap_xor(hwloc_bitmap_t res, hwloc_const_bitmap_t bitmap1, hwloc_const_bitmap_t bitmap2)} */
    public static int hwloc_bitmap_xor(@NativeType("hwloc_bitmap_t") long res, @NativeType("hwloc_const_bitmap_t") long bitmap1, @NativeType("hwloc_const_bitmap_t") long bitmap2) {
        return $.bitmap_xor(res, bitmap1, bitmap2);
    }

    // --- [ hwloc_bitmap_not ] ---

    /** {@code int hwloc_bitmap_not(hwloc_bitmap_t res, hwloc_const_bitmap_t bitmap)} */
    public static int hwloc_bitmap_not(@NativeType("hwloc_bitmap_t") long res, @NativeType("hwloc_const_bitmap_t") long bitmap) {
        return $.bitmap_not(res, bitmap);
    }

    // --- [ hwloc_bitmap_intersects ] ---

    /** {@code int hwloc_bitmap_intersects(hwloc_const_bitmap_t bitmap1, hwloc_const_bitmap_t bitmap2)} */
    public static @NativeType("int") boolean hwloc_bitmap_intersects(@NativeType("hwloc_const_bitmap_t") long bitmap1, @NativeType("hwloc_const_bitmap_t") long bitmap2) {
        return $.bitmap_intersects(bitmap1, bitmap2);
    }

    // --- [ hwloc_bitmap_isincluded ] ---

    /** {@code int hwloc_bitmap_isincluded(hwloc_const_bitmap_t sub_bitmap, hwloc_const_bitmap_t super_bitmap)} */
    public static @NativeType("int") boolean hwloc_bitmap_isincluded(@NativeType("hwloc_const_bitmap_t") long sub_bitmap, @NativeType("hwloc_const_bitmap_t") long super_bitmap) {
        return $.bitmap_isincluded(sub_bitmap, super_bitmap);
    }

    // --- [ hwloc_bitmap_isequal ] ---

    /** {@code int hwloc_bitmap_isequal(hwloc_const_bitmap_t bitmap1, hwloc_const_bitmap_t bitmap2)} */
    public static @NativeType("int") boolean hwloc_bitmap_isequal(@NativeType("hwloc_const_bitmap_t") long bitmap1, @NativeType("hwloc_const_bitmap_t") long bitmap2) {
        return $.bitmap_isequal(bitmap1, bitmap2);
    }

    // --- [ hwloc_bitmap_compare_first ] ---

    /** {@code int hwloc_bitmap_compare_first(hwloc_const_bitmap_t bitmap1, hwloc_const_bitmap_t bitmap2)} */
    public static int hwloc_bitmap_compare_first(@NativeType("hwloc_const_bitmap_t") long bitmap1, @NativeType("hwloc_const_bitmap_t") long bitmap2) {
        return $.bitmap_compare_first(bitmap1, bitmap2);
    }

    // --- [ hwloc_bitmap_compare ] ---

    /** {@code int hwloc_bitmap_compare(hwloc_const_bitmap_t bitmap1, hwloc_const_bitmap_t bitmap2)} */
    public static int hwloc_bitmap_compare(@NativeType("hwloc_const_bitmap_t") long bitmap1, @NativeType("hwloc_const_bitmap_t") long bitmap2) {
        return $.bitmap_compare(bitmap1, bitmap2);
    }

    // --- [ hwloc_get_api_version ] ---

    /** {@code unsigned hwloc_get_api_version(void)} */
    public static @NativeType("unsigned") int hwloc_get_api_version() {
        return $.get_api_version();
    }

    // --- [ hwloc_compare_types ] ---

    /** {@code int hwloc_compare_types(hwloc_obj_type_t type1, hwloc_obj_type_t type2)} */
    public static int hwloc_compare_types(@NativeType("hwloc_obj_type_t") int type1, @NativeType("hwloc_obj_type_t") int type2) {
        return $.compare_types(type1, type2);
    }

    // --- [ hwloc_topology_init ] ---

    /** {@code int hwloc_topology_init(hwloc_topology_t * topologyp)} */
    public static int hwloc_topology_init(@NativeType("hwloc_topology_t *") PointerBuffer topologyp) {
        if (CHECKS) {
            check(topologyp, 1);
        }
        return $.topology_init(memAddress(topologyp));
    }

    // --- [ hwloc_topology_load ] ---

    /** {@code int hwloc_topology_load(hwloc_topology_t topology)} */
    public static int hwloc_topology_load(@NativeType("hwloc_topology_t") long topology) {
        return $.topology_load(topology);
    }

    // --- [ hwloc_topology_destroy ] ---

    /** {@code void hwloc_topology_destroy(hwloc_topology_t topology)} */
    public static void hwloc_topology_destroy(@NativeType("hwloc_topology_t") long topology) {
        $.topology_destroy(topology);
    }

    // --- [ hwloc_topology_dup ] ---

    /** {@code int hwloc_topology_dup(hwloc_topology_t * newtopology, hwloc_topology_t oldtopology)} */
    public static int hwloc_topology_dup(@NativeType("hwloc_topology_t *") PointerBuffer newtopology, @NativeType("hwloc_topology_t") long oldtopology) {
        if (CHECKS) {
            check(newtopology, 1);
        }
        return $.topology_dup(memAddress(newtopology), oldtopology);
    }

    // --- [ hwloc_topology_abi_check ] ---

    /** {@code int hwloc_topology_abi_check(hwloc_topology_t topology)} */
    public static int hwloc_topology_abi_check(@NativeType("hwloc_topology_t") long topology) {
        return $.topology_abi_check(topology);
    }

    // --- [ hwloc_topology_check ] ---

    /** {@code void hwloc_topology_check(hwloc_topology_t topology)} */
    public static void hwloc_topology_check(@NativeType("hwloc_topology_t") long topology) {
        $.topology_check(topology);
    }

    // --- [ hwloc_topology_get_depth ] ---

    /** {@code int hwloc_topology_get_depth(hwloc_topology_t topology)} */
    public static int hwloc_topology_get_depth(@NativeType("hwloc_topology_t") long topology) {
        return $.topology_get_depth(topology);
    }

    // --- [ hwloc_get_type_depth ] ---

    /** {@code int hwloc_get_type_depth(hwloc_topology_t topology, hwloc_obj_type_t type)} */
    public static int hwloc_get_type_depth(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_type_t") int type) {
        return $.get_type_depth(topology, type);
    }

    // --- [ hwloc_get_type_depth_with_attr ] ---

    /** {@code int hwloc_get_type_depth_with_attr(hwloc_topology_t topology, hwloc_obj_type_t type, struct hwloc_obj_attr_u * attrp, size_t attrsize)} */
    public static int hwloc_get_type_depth_with_attr(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_type_t") int type, @NativeType("struct hwloc_obj_attr_u *") hwloc_obj_attr_u.@Nullable Buffer attrp) {
        return $.get_type_depth_with_attr(topology, type, memAddressSafe(attrp), (long)remainingSafe(attrp));
    }

    // --- [ hwloc_get_memory_parents_depth ] ---

    /** {@code int hwloc_get_memory_parents_depth(hwloc_topology_t topology)} */
    public static int hwloc_get_memory_parents_depth(@NativeType("hwloc_topology_t") long topology) {
        return $.get_memory_parents_depth(topology);
    }

    // --- [ hwloc_get_depth_type ] ---

    /** {@code hwloc_obj_type_t hwloc_get_depth_type(hwloc_topology_t topology, int depth)} */
    public static @NativeType("hwloc_obj_type_t") int hwloc_get_depth_type(@NativeType("hwloc_topology_t") long topology, int depth) {
        return $.get_depth_type(topology, depth);
    }

    // --- [ hwloc_get_nbobjs_by_depth ] ---

    /** {@code unsigned hwloc_get_nbobjs_by_depth(hwloc_topology_t topology, int depth)} */
    public static @NativeType("unsigned") int hwloc_get_nbobjs_by_depth(@NativeType("hwloc_topology_t") long topology, int depth) {
        return $.get_nbobjs_by_depth(topology, depth);
    }

    // --- [ hwloc_get_obj_by_depth ] ---

    /** {@code hwloc_obj_t hwloc_get_obj_by_depth(hwloc_topology_t topology, int depth, unsigned idx)} */
    public static @Nullable @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_obj_by_depth(@NativeType("hwloc_topology_t") long topology, int depth, @NativeType("unsigned") int idx) {
        var __result = $.get_obj_by_depth(topology, depth, idx);
        return hwloc_obj.createSafe(__result);
    }

    // --- [ hwloc_obj_type_string ] ---

    /** {@code char const * hwloc_obj_type_string(hwloc_obj_type_t type)} */
    public static @Nullable @NativeType("char const *") String hwloc_obj_type_string(@NativeType("hwloc_obj_type_t") int type) {
        var __result = $.obj_type_string(type);
        return memASCIISafe(__result);
    }

    // --- [ hwloc_obj_type_snprintf ] ---

    /** {@code int hwloc_obj_type_snprintf(char * string, size_t size, hwloc_obj_t obj, unsigned long flags, hwloc_topology_t topology)} */
    public static int hwloc_obj_type_snprintf(@Nullable @NativeType("char *") ByteBuffer string, @NativeType("hwloc_obj_t") hwloc_obj obj, @NativeType("unsigned long") long flags, @NativeType("hwloc_topology_t") long topology) {
        return $.obj_type_snprintf(memAddressSafe(string), (long)remainingSafe(string), obj.address(), flags, topology);
    }

    // --- [ hwloc_obj_attr_snprintf ] ---

    /** {@code int hwloc_obj_attr_snprintf(char * string, size_t size, hwloc_obj_t obj, char const * separator, unsigned long flags, hwloc_topology_t topology)} */
    public static int hwloc_obj_attr_snprintf(@NativeType("char *") ByteBuffer string, @NativeType("hwloc_obj_t") hwloc_obj obj, @NativeType("char const *") ByteBuffer separator, @NativeType("unsigned long") long flags, @NativeType("hwloc_topology_t") long topology) {
        if (CHECKS) {
            checkNT1(separator);
        }
        return $.obj_attr_snprintf(memAddress(string), (long)string.remaining(), obj.address(), memAddress(separator), flags, topology);
    }

    /** {@code int hwloc_obj_attr_snprintf(char * string, size_t size, hwloc_obj_t obj, char const * separator, unsigned long flags, hwloc_topology_t topology)} */
    public static int hwloc_obj_attr_snprintf(@NativeType("char *") ByteBuffer string, @NativeType("hwloc_obj_t") hwloc_obj obj, @NativeType("char const *") CharSequence separator, @NativeType("unsigned long") long flags, @NativeType("hwloc_topology_t") long topology) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(separator, true);
            var separatorEncoded = stack.getPointerAddress();
            return $.obj_attr_snprintf(memAddress(string), (long)string.remaining(), obj.address(), separatorEncoded, flags, topology);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_type_sscanf ] ---

    /** {@code int hwloc_type_sscanf(char const * string, hwloc_obj_type_t * typep, struct hwloc_obj_attr_u * attrp, size_t attrsize)} */
    public static int hwloc_type_sscanf(@NativeType("char const *") ByteBuffer string, @NativeType("hwloc_obj_type_t *") IntBuffer typep, @NativeType("struct hwloc_obj_attr_u *") hwloc_obj_attr_u.@Nullable Buffer attrp) {
        if (CHECKS) {
            checkNT1(string);
            check(typep, 1);
        }
        return $.type_sscanf(memAddress(string), memAddress(typep), memAddressSafe(attrp), (long)remainingSafe(attrp));
    }

    /** {@code int hwloc_type_sscanf(char const * string, hwloc_obj_type_t * typep, struct hwloc_obj_attr_u * attrp, size_t attrsize)} */
    public static int hwloc_type_sscanf(@NativeType("char const *") CharSequence string, @NativeType("hwloc_obj_type_t *") IntBuffer typep, @NativeType("struct hwloc_obj_attr_u *") hwloc_obj_attr_u.@Nullable Buffer attrp) {
        if (CHECKS) {
            check(typep, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(string, true);
            var stringEncoded = stack.getPointerAddress();
            return $.type_sscanf(stringEncoded, memAddress(typep), memAddressSafe(attrp), (long)remainingSafe(attrp));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_modify_infos ] ---

    /** {@code int hwloc_modify_infos(struct hwloc_infos_s * infos, unsigned long operation, char const * name, char const * value)} */
    public static int hwloc_modify_infos(@NativeType("struct hwloc_infos_s *") hwloc_infos_s infos, @NativeType("unsigned long") long operation, @NativeType("char const *") ByteBuffer name, @NativeType("char const *") ByteBuffer value) {
        if (CHECKS) {
            checkNT1(name);
            checkNT1(value);
        }
        return $.modify_infos(infos.address(), operation, memAddress(name), memAddress(value));
    }

    /** {@code int hwloc_modify_infos(struct hwloc_infos_s * infos, unsigned long operation, char const * name, char const * value)} */
    public static int hwloc_modify_infos(@NativeType("struct hwloc_infos_s *") hwloc_infos_s infos, @NativeType("unsigned long") long operation, @NativeType("char const *") CharSequence name, @NativeType("char const *") CharSequence value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            stack.nASCII(value, true);
            var valueEncoded = stack.getPointerAddress();
            return $.modify_infos(infos.address(), operation, nameEncoded, valueEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_topology_get_infos ] ---

    /** {@code struct hwloc_infos_s * hwloc_topology_get_infos(hwloc_topology_t topology)} */
    public static @NativeType("struct hwloc_infos_s *") hwloc_infos_s hwloc_topology_get_infos(@NativeType("hwloc_topology_t") long topology) {
        var __result = $.topology_get_infos(topology);
        return hwloc_infos_s.create(__result);
    }

    // --- [ hwloc_obj_set_subtype ] ---

    /** {@code int hwloc_obj_set_subtype(hwloc_topology_t topology, hwloc_obj_t obj, char const * subtype)} */
    public static int hwloc_obj_set_subtype(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj obj, @Nullable @NativeType("char const *") ByteBuffer subtype) {
        if (CHECKS) {
            checkNT1Safe(subtype);
        }
        return $.obj_set_subtype(topology, obj.address(), memAddressSafe(subtype));
    }

    /** {@code int hwloc_obj_set_subtype(hwloc_topology_t topology, hwloc_obj_t obj, char const * subtype)} */
    public static int hwloc_obj_set_subtype(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj obj, @Nullable @NativeType("char const *") CharSequence subtype) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCIISafe(subtype, true);
            var subtypeEncoded = subtype == null ? NULL : stack.getPointerAddress();
            return $.obj_set_subtype(topology, obj.address(), subtypeEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_set_cpubind ] ---

    /** {@code int hwloc_set_cpubind(hwloc_topology_t topology, hwloc_const_cpuset_t set, int flags)} */
    public static int hwloc_set_cpubind(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long set, int flags) {
        return $.set_cpubind(topology, set, flags);
    }

    // --- [ hwloc_get_cpubind ] ---

    /** {@code int hwloc_get_cpubind(hwloc_topology_t topology, hwloc_cpuset_t set, int flags)} */
    public static int hwloc_get_cpubind(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_cpuset_t") long set, int flags) {
        return $.get_cpubind(topology, set, flags);
    }

    // --- [ hwloc_set_proc_cpubind_pid ] ---

    /** {@code int hwloc_set_proc_cpubind_pid(hwloc_topology_t topology, pid_t pid, hwloc_const_cpuset_t set, int flags)} */
    public static int hwloc_set_proc_cpubind_pid(@NativeType("hwloc_topology_t") long topology, @NativeType("pid_t") int pid, @NativeType("hwloc_const_cpuset_t") long set, int flags) {
        if (Platform.get() == Platform.WINDOWS) throw new UnsupportedOperationException();
        return $.set_proc_cpubind_pid(topology, pid, set, flags);
    }

    // --- [ hwloc_set_proc_cpubind_handle ] ---

    /** {@code int hwloc_set_proc_cpubind_handle(hwloc_topology_t topology, HANDLE pid, hwloc_const_cpuset_t set, int flags)} */
    public static int hwloc_set_proc_cpubind_handle(@NativeType("hwloc_topology_t") long topology, @NativeType("HANDLE") long pid, @NativeType("hwloc_const_cpuset_t") long set, int flags) {
        if (Platform.get() != Platform.WINDOWS) throw new UnsupportedOperationException();
        return $.set_proc_cpubind_handle(topology, pid, set, flags);
    }

    // --- [ hwloc_get_proc_cpubind_pid ] ---

    /** {@code int hwloc_get_proc_cpubind_pid(hwloc_topology_t topology, pid_t pid, hwloc_cpuset_t set, int flags)} */
    public static int hwloc_get_proc_cpubind_pid(@NativeType("hwloc_topology_t") long topology, @NativeType("pid_t") int pid, @NativeType("hwloc_cpuset_t") long set, int flags) {
        if (Platform.get() == Platform.WINDOWS) throw new UnsupportedOperationException();
        return $.get_proc_cpubind_pid(topology, pid, set, flags);
    }

    // --- [ hwloc_get_proc_cpubind_handle ] ---

    /** {@code int hwloc_get_proc_cpubind_handle(hwloc_topology_t topology, HANDLE pid, hwloc_cpuset_t set, int flags)} */
    public static int hwloc_get_proc_cpubind_handle(@NativeType("hwloc_topology_t") long topology, @NativeType("HANDLE") long pid, @NativeType("hwloc_cpuset_t") long set, int flags) {
        if (Platform.get() != Platform.WINDOWS) throw new UnsupportedOperationException();
        return $.get_proc_cpubind_handle(topology, pid, set, flags);
    }

    // --- [ hwloc_set_thread_cpubind_pthread ] ---

    /** {@code int hwloc_set_thread_cpubind_pthread(hwloc_topology_t topology, pthread_t thread, hwloc_const_cpuset_t set, int flags)} */
    public static int hwloc_set_thread_cpubind_pthread(@NativeType("hwloc_topology_t") long topology, @NativeType("pthread_t") long thread, @NativeType("hwloc_const_cpuset_t") long set, int flags) {
        if (Platform.get() == Platform.WINDOWS) throw new UnsupportedOperationException();
        return $.set_thread_cpubind_pthread(topology, thread, set, flags);
    }

    // --- [ hwloc_set_thread_cpubind_handle ] ---

    /** {@code int hwloc_set_thread_cpubind_handle(hwloc_topology_t topology, HANDLE thread, hwloc_const_cpuset_t set, int flags)} */
    public static int hwloc_set_thread_cpubind_handle(@NativeType("hwloc_topology_t") long topology, @NativeType("HANDLE") long thread, @NativeType("hwloc_const_cpuset_t") long set, int flags) {
        if (Platform.get() != Platform.WINDOWS) throw new UnsupportedOperationException();
        return $.set_thread_cpubind_handle(topology, thread, set, flags);
    }

    // --- [ hwloc_get_thread_cpubind_pthread ] ---

    /** {@code int hwloc_get_thread_cpubind_pthread(hwloc_topology_t topology, pthread_t thread, hwloc_cpuset_t set, int flags)} */
    public static int hwloc_get_thread_cpubind_pthread(@NativeType("hwloc_topology_t") long topology, @NativeType("pthread_t") long thread, @NativeType("hwloc_cpuset_t") long set, int flags) {
        if (Platform.get() == Platform.WINDOWS) throw new UnsupportedOperationException();
        return $.get_thread_cpubind_pthread(topology, thread, set, flags);
    }

    // --- [ hwloc_get_thread_cpubind_handle ] ---

    /** {@code int hwloc_get_thread_cpubind_handle(hwloc_topology_t topology, HANDLE thread, hwloc_cpuset_t set, int flags)} */
    public static int hwloc_get_thread_cpubind_handle(@NativeType("hwloc_topology_t") long topology, @NativeType("HANDLE") long thread, @NativeType("hwloc_cpuset_t") long set, int flags) {
        if (Platform.get() != Platform.WINDOWS) throw new UnsupportedOperationException();
        return $.get_thread_cpubind_handle(topology, thread, set, flags);
    }

    // --- [ hwloc_get_last_cpu_location ] ---

    /** {@code int hwloc_get_last_cpu_location(hwloc_topology_t topology, hwloc_cpuset_t set, int flags)} */
    public static int hwloc_get_last_cpu_location(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_cpuset_t") long set, int flags) {
        return $.get_last_cpu_location(topology, set, flags);
    }

    // --- [ hwloc_get_proc_last_cpu_location_pid ] ---

    /** {@code int hwloc_get_proc_last_cpu_location_pid(hwloc_topology_t topology, pid_t pid, hwloc_cpuset_t set, int flags)} */
    public static int hwloc_get_proc_last_cpu_location_pid(@NativeType("hwloc_topology_t") long topology, @NativeType("pid_t") int pid, @NativeType("hwloc_cpuset_t") long set, int flags) {
        if (Platform.get() == Platform.WINDOWS) throw new UnsupportedOperationException();
        return $.get_proc_last_cpu_location_pid(topology, pid, set, flags);
    }

    // --- [ hwloc_get_proc_last_cpu_location_handle ] ---

    /** {@code int hwloc_get_proc_last_cpu_location_handle(hwloc_topology_t topology, HANDLE pid, hwloc_cpuset_t set, int flags)} */
    public static int hwloc_get_proc_last_cpu_location_handle(@NativeType("hwloc_topology_t") long topology, @NativeType("HANDLE") long pid, @NativeType("hwloc_cpuset_t") long set, int flags) {
        if (Platform.get() != Platform.WINDOWS) throw new UnsupportedOperationException();
        return $.get_proc_last_cpu_location_handle(topology, pid, set, flags);
    }

    // --- [ hwloc_set_membind ] ---

    /** {@code int hwloc_set_membind(hwloc_topology_t topology, hwloc_const_bitmap_t set, hwloc_membind_policy_t policy, int flags)} */
    public static int hwloc_set_membind(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_bitmap_t") long set, @NativeType("hwloc_membind_policy_t") int policy, int flags) {
        return $.set_membind(topology, set, policy, flags);
    }

    // --- [ hwloc_get_membind ] ---

    /** {@code int hwloc_get_membind(hwloc_topology_t topology, hwloc_bitmap_t set, hwloc_membind_policy_t * policy, int flags)} */
    public static int hwloc_get_membind(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_bitmap_t") long set, @NativeType("hwloc_membind_policy_t *") IntBuffer policy, int flags) {
        if (CHECKS) {
            check(policy, 1);
        }
        return $.get_membind(topology, set, memAddress(policy), flags);
    }

    // --- [ hwloc_set_proc_membind_pid ] ---

    /** {@code int hwloc_set_proc_membind_pid(hwloc_topology_t topology, pid_t pid, hwloc_const_bitmap_t set, hwloc_membind_policy_t policy, int flags)} */
    public static int hwloc_set_proc_membind_pid(@NativeType("hwloc_topology_t") long topology, @NativeType("pid_t") int pid, @NativeType("hwloc_const_bitmap_t") long set, @NativeType("hwloc_membind_policy_t") int policy, int flags) {
        if (Platform.get() == Platform.WINDOWS) throw new UnsupportedOperationException();
        return $.set_proc_membind_pid(topology, pid, set, policy, flags);
    }

    // --- [ hwloc_set_proc_membind_handle ] ---

    /** {@code int hwloc_set_proc_membind_handle(hwloc_topology_t topology, HANDLE pid, hwloc_const_bitmap_t set, hwloc_membind_policy_t policy, int flags)} */
    public static int hwloc_set_proc_membind_handle(@NativeType("hwloc_topology_t") long topology, @NativeType("HANDLE") long pid, @NativeType("hwloc_const_bitmap_t") long set, @NativeType("hwloc_membind_policy_t") int policy, int flags) {
        if (Platform.get() != Platform.WINDOWS) throw new UnsupportedOperationException();
        return $.set_proc_membind_handle(topology, pid, set, policy, flags);
    }

    // --- [ hwloc_get_proc_membind_pid ] ---

    /** {@code int hwloc_get_proc_membind_pid(hwloc_topology_t topology, pid_t pid, hwloc_bitmap_t set, hwloc_membind_policy_t * policy, int flags)} */
    public static int hwloc_get_proc_membind_pid(@NativeType("hwloc_topology_t") long topology, @NativeType("pid_t") int pid, @NativeType("hwloc_bitmap_t") long set, @NativeType("hwloc_membind_policy_t *") IntBuffer policy, int flags) {
        if (Platform.get() == Platform.WINDOWS) throw new UnsupportedOperationException();
        if (CHECKS) {
            check(policy, 1);
        }
        return $.get_proc_membind_pid(topology, pid, set, memAddress(policy), flags);
    }

    // --- [ hwloc_get_proc_membind_handle ] ---

    /** {@code int hwloc_get_proc_membind_handle(hwloc_topology_t topology, HANDLE pid, hwloc_bitmap_t set, hwloc_membind_policy_t * policy, int flags)} */
    public static int hwloc_get_proc_membind_handle(@NativeType("hwloc_topology_t") long topology, @NativeType("HANDLE") long pid, @NativeType("hwloc_bitmap_t") long set, @NativeType("hwloc_membind_policy_t *") IntBuffer policy, int flags) {
        if (Platform.get() != Platform.WINDOWS) throw new UnsupportedOperationException();
        if (CHECKS) {
            check(policy, 1);
        }
        return $.get_proc_membind_handle(topology, pid, set, memAddress(policy), flags);
    }

    // --- [ hwloc_set_area_membind ] ---

    /** {@code int hwloc_set_area_membind(hwloc_topology_t topology, void const * addr, size_t len, hwloc_const_bitmap_t set, hwloc_membind_policy_t policy, int flags)} */
    public static int hwloc_set_area_membind(@NativeType("hwloc_topology_t") long topology, @NativeType("void const *") ByteBuffer addr, @NativeType("hwloc_const_bitmap_t") long set, @NativeType("hwloc_membind_policy_t") int policy, int flags) {
        return $.set_area_membind(topology, memAddress(addr), (long)addr.remaining(), set, policy, flags);
    }

    // --- [ hwloc_get_area_membind ] ---

    /** {@code int hwloc_get_area_membind(hwloc_topology_t topology, void const * addr, size_t len, hwloc_bitmap_t set, hwloc_membind_policy_t * policy, int flags)} */
    public static int hwloc_get_area_membind(@NativeType("hwloc_topology_t") long topology, @NativeType("void const *") ByteBuffer addr, @NativeType("hwloc_bitmap_t") long set, @NativeType("hwloc_membind_policy_t *") IntBuffer policy, int flags) {
        if (CHECKS) {
            check(policy, 1);
        }
        return $.get_area_membind(topology, memAddress(addr), (long)addr.remaining(), set, memAddress(policy), flags);
    }

    // --- [ hwloc_get_area_memlocation ] ---

    /** {@code int hwloc_get_area_memlocation(hwloc_topology_t topology, void const * addr, size_t len, hwloc_bitmap_t set, int flags)} */
    public static int hwloc_get_area_memlocation(@NativeType("hwloc_topology_t") long topology, @NativeType("void const *") ByteBuffer addr, @NativeType("hwloc_bitmap_t") long set, int flags) {
        return $.get_area_memlocation(topology, memAddress(addr), (long)addr.remaining(), set, flags);
    }

    // --- [ hwloc_alloc ] ---

    /** {@code void * hwloc_alloc(hwloc_topology_t topology, size_t len)} */
    public static @Nullable @NativeType("void *") ByteBuffer hwloc_alloc(@NativeType("hwloc_topology_t") long topology, @NativeType("size_t") long len) {
        var __result = $.alloc(topology, len);
        return memByteBufferSafe(__result, (int)len);
    }

    // --- [ hwloc_alloc_membind ] ---

    /** {@code void * hwloc_alloc_membind(hwloc_topology_t topology, size_t len, hwloc_const_bitmap_t set, hwloc_membind_policy_t policy, int flags)} */
    public static @Nullable @NativeType("void *") ByteBuffer hwloc_alloc_membind(@NativeType("hwloc_topology_t") long topology, @NativeType("size_t") long len, @NativeType("hwloc_const_bitmap_t") long set, @NativeType("hwloc_membind_policy_t") int policy, int flags) {
        var __result = $.alloc_membind(topology, len, set, policy, flags);
        return memByteBufferSafe(__result, (int)len);
    }

    // --- [ hwloc_free ] ---

    /** {@code int hwloc_free(hwloc_topology_t topology, void * addr, size_t len)} */
    public static int hwloc_free(@NativeType("hwloc_topology_t") long topology, @NativeType("void *") ByteBuffer addr) {
        return $.free(topology, memAddress(addr), (long)addr.remaining());
    }

    // --- [ hwloc_topology_set_pid_pid ] ---

    /** {@code int hwloc_topology_set_pid_pid(hwloc_topology_t topology, pid_t pid)} */
    public static int hwloc_topology_set_pid_pid(@NativeType("hwloc_topology_t") long topology, @NativeType("pid_t") int pid) {
        if (Platform.get() == Platform.WINDOWS) throw new UnsupportedOperationException();
        return $.topology_set_pid_pid(topology, pid);
    }

    // --- [ hwloc_topology_set_pid_handle ] ---

    /** {@code int hwloc_topology_set_pid_handle(hwloc_topology_t topology, HANDLE pid)} */
    public static int hwloc_topology_set_pid_handle(@NativeType("hwloc_topology_t") long topology, @NativeType("HANDLE") long pid) {
        if (Platform.get() != Platform.WINDOWS) throw new UnsupportedOperationException();
        return $.topology_set_pid_handle(topology, pid);
    }

    // --- [ hwloc_topology_set_synthetic ] ---

    /** {@code int hwloc_topology_set_synthetic(hwloc_topology_t topology, char const * description)} */
    public static int hwloc_topology_set_synthetic(@NativeType("hwloc_topology_t") long topology, @NativeType("char const *") ByteBuffer description) {
        if (CHECKS) {
            checkNT1(description);
        }
        return $.topology_set_synthetic(topology, memAddress(description));
    }

    /** {@code int hwloc_topology_set_synthetic(hwloc_topology_t topology, char const * description)} */
    public static int hwloc_topology_set_synthetic(@NativeType("hwloc_topology_t") long topology, @NativeType("char const *") CharSequence description) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(description, true);
            var descriptionEncoded = stack.getPointerAddress();
            return $.topology_set_synthetic(topology, descriptionEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_topology_set_xml ] ---

    /** {@code int hwloc_topology_set_xml(hwloc_topology_t topology, char const * xmlpath)} */
    public static int hwloc_topology_set_xml(@NativeType("hwloc_topology_t") long topology, @NativeType("char const *") ByteBuffer xmlpath) {
        if (CHECKS) {
            checkNT1(xmlpath);
        }
        return $.topology_set_xml(topology, memAddress(xmlpath));
    }

    /** {@code int hwloc_topology_set_xml(hwloc_topology_t topology, char const * xmlpath)} */
    public static int hwloc_topology_set_xml(@NativeType("hwloc_topology_t") long topology, @NativeType("char const *") CharSequence xmlpath) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(xmlpath, true);
            var xmlpathEncoded = stack.getPointerAddress();
            return $.topology_set_xml(topology, xmlpathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_topology_set_xmlbuffer ] ---

    /** {@code int hwloc_topology_set_xmlbuffer(hwloc_topology_t topology, char const * buffer, int size)} */
    public static int hwloc_topology_set_xmlbuffer(@NativeType("hwloc_topology_t") long topology, @NativeType("char const *") ByteBuffer buffer) {
        return $.topology_set_xmlbuffer(topology, memAddress(buffer), buffer.remaining());
    }

    /** {@code int hwloc_topology_set_xmlbuffer(hwloc_topology_t topology, char const * buffer, int size)} */
    public static int hwloc_topology_set_xmlbuffer(@NativeType("hwloc_topology_t") long topology, @NativeType("char const *") CharSequence buffer) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var bufferEncodedLength = stack.nASCII(buffer, false);
            var bufferEncoded = stack.getPointerAddress();
            return $.topology_set_xmlbuffer(topology, bufferEncoded, bufferEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_topology_set_components ] ---

    /** {@code int hwloc_topology_set_components(hwloc_topology_t topology, unsigned long flags, char const * name)} */
    public static int hwloc_topology_set_components(@NativeType("hwloc_topology_t") long topology, @NativeType("unsigned long") long flags, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.topology_set_components(topology, flags, memAddress(name));
    }

    /** {@code int hwloc_topology_set_components(hwloc_topology_t topology, unsigned long flags, char const * name)} */
    public static int hwloc_topology_set_components(@NativeType("hwloc_topology_t") long topology, @NativeType("unsigned long") long flags, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.topology_set_components(topology, flags, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_topology_set_flags ] ---

    /** {@code int hwloc_topology_set_flags(hwloc_topology_t topology, unsigned long flags)} */
    public static int hwloc_topology_set_flags(@NativeType("hwloc_topology_t") long topology, @NativeType("unsigned long") long flags) {
        return $.topology_set_flags(topology, flags);
    }

    // --- [ hwloc_topology_get_flags ] ---

    /** {@code unsigned long hwloc_topology_get_flags(hwloc_topology_t topology)} */
    public static @NativeType("unsigned long") long hwloc_topology_get_flags(@NativeType("hwloc_topology_t") long topology) {
        return $.topology_get_flags(topology);
    }

    // --- [ hwloc_topology_is_thissystem ] ---

    /** {@code int hwloc_topology_is_thissystem(hwloc_topology_t topology)} */
    public static @NativeType("int") boolean hwloc_topology_is_thissystem(@NativeType("hwloc_topology_t") long topology) {
        return $.topology_is_thissystem(topology);
    }

    // --- [ hwloc_topology_get_support ] ---

    /** {@code struct hwloc_topology_support const * hwloc_topology_get_support(hwloc_topology_t topology)} */
    public static @Nullable @NativeType("struct hwloc_topology_support const *") hwloc_topology_support hwloc_topology_get_support(@NativeType("hwloc_topology_t") long topology) {
        var __result = $.topology_get_support(topology);
        return hwloc_topology_support.createSafe(__result);
    }

    // --- [ hwloc_topology_set_type_filter ] ---

    /** {@code int hwloc_topology_set_type_filter(hwloc_topology_t topology, hwloc_obj_type_t type, enum hwloc_type_filter_e filter)} */
    public static int hwloc_topology_set_type_filter(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_type_t") int type, @NativeType("enum hwloc_type_filter_e") int filter) {
        return $.topology_set_type_filter(topology, type, filter);
    }

    // --- [ hwloc_topology_get_type_filter ] ---

    /** {@code int hwloc_topology_get_type_filter(hwloc_topology_t topology, hwloc_obj_type_t type, enum hwloc_type_filter_e * filter)} */
    public static int hwloc_topology_get_type_filter(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_type_t") int type, @NativeType("enum hwloc_type_filter_e *") IntBuffer filter) {
        if (CHECKS) {
            check(filter, 1);
        }
        return $.topology_get_type_filter(topology, type, memAddress(filter));
    }

    // --- [ hwloc_topology_set_all_types_filter ] ---

    /** {@code int hwloc_topology_set_all_types_filter(hwloc_topology_t topology, enum hwloc_type_filter_e filter)} */
    public static int hwloc_topology_set_all_types_filter(@NativeType("hwloc_topology_t") long topology, @NativeType("enum hwloc_type_filter_e") int filter) {
        return $.topology_set_all_types_filter(topology, filter);
    }

    // --- [ hwloc_topology_set_cache_types_filter ] ---

    /** {@code int hwloc_topology_set_cache_types_filter(hwloc_topology_t topology, enum hwloc_type_filter_e filter)} */
    public static int hwloc_topology_set_cache_types_filter(@NativeType("hwloc_topology_t") long topology, @NativeType("enum hwloc_type_filter_e") int filter) {
        return $.topology_set_cache_types_filter(topology, filter);
    }

    // --- [ hwloc_topology_set_icache_types_filter ] ---

    /** {@code int hwloc_topology_set_icache_types_filter(hwloc_topology_t topology, enum hwloc_type_filter_e filter)} */
    public static int hwloc_topology_set_icache_types_filter(@NativeType("hwloc_topology_t") long topology, @NativeType("enum hwloc_type_filter_e") int filter) {
        return $.topology_set_icache_types_filter(topology, filter);
    }

    // --- [ hwloc_topology_set_io_types_filter ] ---

    /** {@code int hwloc_topology_set_io_types_filter(hwloc_topology_t topology, enum hwloc_type_filter_e filter)} */
    public static int hwloc_topology_set_io_types_filter(@NativeType("hwloc_topology_t") long topology, @NativeType("enum hwloc_type_filter_e") int filter) {
        return $.topology_set_io_types_filter(topology, filter);
    }

    // --- [ hwloc_topology_set_userdata ] ---

    /** {@code void hwloc_topology_set_userdata(hwloc_topology_t topology, void const * userdata)} */
    public static void hwloc_topology_set_userdata(@NativeType("hwloc_topology_t") long topology, @NativeType("void const *") long userdata) {
        $.topology_set_userdata(topology, userdata);
    }

    // --- [ hwloc_topology_get_userdata ] ---

    /** {@code void * hwloc_topology_get_userdata(hwloc_topology_t topology)} */
    public static @NativeType("void *") long hwloc_topology_get_userdata(@NativeType("hwloc_topology_t") long topology) {
        return $.topology_get_userdata(topology);
    }

    // --- [ hwloc_topology_restrict ] ---

    /** {@code int hwloc_topology_restrict(hwloc_topology_t topology, hwloc_const_bitmap_t set, unsigned long flags)} */
    public static int hwloc_topology_restrict(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_bitmap_t") long set, @NativeType("unsigned long") long flags) {
        return $.topology_restrict(topology, set, flags);
    }

    // --- [ hwloc_topology_allow ] ---

    /** {@code int hwloc_topology_allow(hwloc_topology_t topology, hwloc_const_cpuset_t cpuset, hwloc_const_nodeset_t nodeset, unsigned long flags)} */
    public static int hwloc_topology_allow(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long cpuset, @NativeType("hwloc_const_nodeset_t") long nodeset, @NativeType("unsigned long") long flags) {
        return $.topology_allow(topology, cpuset, nodeset, flags);
    }

    // --- [ hwloc_topology_insert_misc_object ] ---

    /** {@code hwloc_obj_t hwloc_topology_insert_misc_object(hwloc_topology_t topology, hwloc_obj_t parent, char const * name)} */
    public static @Nullable @NativeType("hwloc_obj_t") hwloc_obj hwloc_topology_insert_misc_object(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj parent, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        var __result = $.topology_insert_misc_object(topology, parent.address(), memAddress(name));
        return hwloc_obj.createSafe(__result);
    }

    /** {@code hwloc_obj_t hwloc_topology_insert_misc_object(hwloc_topology_t topology, hwloc_obj_t parent, char const * name)} */
    public static @Nullable @NativeType("hwloc_obj_t") hwloc_obj hwloc_topology_insert_misc_object(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj parent, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            var __result = $.topology_insert_misc_object(topology, parent.address(), nameEncoded);
            return hwloc_obj.createSafe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_topology_alloc_group_object ] ---

    /** {@code hwloc_obj_t hwloc_topology_alloc_group_object(hwloc_topology_t topology)} */
    public static @Nullable @NativeType("hwloc_obj_t") hwloc_obj hwloc_topology_alloc_group_object(@NativeType("hwloc_topology_t") long topology) {
        var __result = $.topology_alloc_group_object(topology);
        return hwloc_obj.createSafe(__result);
    }

    // --- [ hwloc_topology_free_group_object ] ---

    /** {@code int hwloc_topology_free_group_object(hwloc_topology_t topology, hwloc_obj_t group)} */
    public static int hwloc_topology_free_group_object(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj group) {
        return $.topology_free_group_object(topology, group.address());
    }

    // --- [ hwloc_topology_insert_group_object ] ---

    /** {@code hwloc_obj_t hwloc_topology_insert_group_object(hwloc_topology_t topology, hwloc_obj_t group)} */
    public static @Nullable @NativeType("hwloc_obj_t") hwloc_obj hwloc_topology_insert_group_object(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj group) {
        var __result = $.topology_insert_group_object(topology, group.address());
        return hwloc_obj.createSafe(__result);
    }

    // --- [ hwloc_obj_add_other_obj_sets ] ---

    /** {@code int hwloc_obj_add_other_obj_sets(hwloc_obj_t dst, hwloc_obj_t src)} */
    public static int hwloc_obj_add_other_obj_sets(@NativeType("hwloc_obj_t") hwloc_obj dst, @NativeType("hwloc_obj_t") hwloc_obj src) {
        return $.obj_add_other_obj_sets(dst.address(), src.address());
    }

    // --- [ hwloc_topology_refresh ] ---

    /** {@code int hwloc_topology_refresh(hwloc_topology_t topology)} */
    public static int hwloc_topology_refresh(@NativeType("hwloc_topology_t") long topology) {
        return $.topology_refresh(topology);
    }

    // --- [ hwloc_obj_type_is_normal ] ---

    /** {@code int hwloc_obj_type_is_normal(hwloc_obj_type_t type)} */
    public static @NativeType("int") boolean hwloc_obj_type_is_normal(@NativeType("hwloc_obj_type_t") int type) {
        return $.obj_type_is_normal(type);
    }

    // --- [ hwloc_obj_type_is_io ] ---

    /** {@code int hwloc_obj_type_is_io(hwloc_obj_type_t type)} */
    public static @NativeType("int") boolean hwloc_obj_type_is_io(@NativeType("hwloc_obj_type_t") int type) {
        return $.obj_type_is_io(type);
    }

    // --- [ hwloc_obj_type_is_memory ] ---

    /** {@code int hwloc_obj_type_is_memory(hwloc_obj_type_t type)} */
    public static @NativeType("int") boolean hwloc_obj_type_is_memory(@NativeType("hwloc_obj_type_t") int type) {
        return $.obj_type_is_memory(type);
    }

    // --- [ hwloc_obj_type_is_cache ] ---

    /** {@code int hwloc_obj_type_is_cache(hwloc_obj_type_t type)} */
    public static @NativeType("int") boolean hwloc_obj_type_is_cache(@NativeType("hwloc_obj_type_t") int type) {
        return $.obj_type_is_cache(type);
    }

    // --- [ hwloc_obj_type_is_dcache ] ---

    /** {@code int hwloc_obj_type_is_dcache(hwloc_obj_type_t type)} */
    public static @NativeType("int") boolean hwloc_obj_type_is_dcache(@NativeType("hwloc_obj_type_t") int type) {
        return $.obj_type_is_dcache(type);
    }

    // --- [ hwloc_obj_type_is_icache ] ---

    /** {@code int hwloc_obj_type_is_icache(hwloc_obj_type_t type)} */
    public static @NativeType("int") boolean hwloc_obj_type_is_icache(@NativeType("hwloc_obj_type_t") int type) {
        return $.obj_type_is_icache(type);
    }

    // --- [ hwloc_get_largest_objs_inside_cpuset ] ---

    /** {@code int hwloc_get_largest_objs_inside_cpuset(hwloc_topology_t topology, hwloc_const_cpuset_t set, hwloc_obj_t * objs, int max)} */
    public static int hwloc_get_largest_objs_inside_cpuset(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long set, @NativeType("hwloc_obj_t *") PointerBuffer objs) {
        return $.get_largest_objs_inside_cpuset(topology, set, memAddress(objs), objs.remaining());
    }

    // --- [ hwloc_bitmap_singlify_per_core ] ---

    /** {@code int hwloc_bitmap_singlify_per_core(hwloc_topology_t topology, hwloc_bitmap_t cpuset, unsigned which)} */
    public static int hwloc_bitmap_singlify_per_core(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_bitmap_t") long cpuset, @NativeType("unsigned") int which) {
        return $.bitmap_singlify_per_core(topology, cpuset, which);
    }

    // --- [ hwloc_get_closest_objs ] ---

    /** {@code unsigned hwloc_get_closest_objs(hwloc_topology_t topology, hwloc_obj_t src, hwloc_obj_t * objs, unsigned max)} */
    public static @NativeType("unsigned") int hwloc_get_closest_objs(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj src, @NativeType("hwloc_obj_t *") PointerBuffer objs) {
        return $.get_closest_objs(topology, src.address(), memAddress(objs), objs.remaining());
    }

    // --- [ hwloc_get_obj_with_same_locality ] ---

    /** {@code hwloc_obj_t hwloc_get_obj_with_same_locality(hwloc_topology_t topology, hwloc_obj_t src, hwloc_obj_type_t type, char const * subtype, char const * nameprefix, unsigned long flags)} */
    public static @Nullable @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_obj_with_same_locality(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj src, @NativeType("hwloc_obj_type_t") int type, @Nullable @NativeType("char const *") ByteBuffer subtype, @Nullable @NativeType("char const *") ByteBuffer nameprefix, @NativeType("unsigned long") long flags) {
        if (CHECKS) {
            checkNT1Safe(subtype);
            checkNT1Safe(nameprefix);
        }
        var __result = $.get_obj_with_same_locality(topology, src.address(), type, memAddressSafe(subtype), memAddressSafe(nameprefix), flags);
        return hwloc_obj.createSafe(__result);
    }

    /** {@code hwloc_obj_t hwloc_get_obj_with_same_locality(hwloc_topology_t topology, hwloc_obj_t src, hwloc_obj_type_t type, char const * subtype, char const * nameprefix, unsigned long flags)} */
    public static @Nullable @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_obj_with_same_locality(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj src, @NativeType("hwloc_obj_type_t") int type, @Nullable @NativeType("char const *") CharSequence subtype, @Nullable @NativeType("char const *") CharSequence nameprefix, @NativeType("unsigned long") long flags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCIISafe(subtype, true);
            var subtypeEncoded = subtype == null ? NULL : stack.getPointerAddress();
            stack.nASCIISafe(nameprefix, true);
            var nameprefixEncoded = nameprefix == null ? NULL : stack.getPointerAddress();
            var __result = $.get_obj_with_same_locality(topology, src.address(), type, subtypeEncoded, nameprefixEncoded, flags);
            return hwloc_obj.createSafe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_topology_get_complete_cpuset ] ---

    /** {@code hwloc_const_cpuset_t hwloc_topology_get_complete_cpuset(hwloc_topology_t topology)} */
    public static @NativeType("hwloc_const_cpuset_t") long hwloc_topology_get_complete_cpuset(@NativeType("hwloc_topology_t") long topology) {
        return $.topology_get_complete_cpuset(topology);
    }

    // --- [ hwloc_topology_get_topology_cpuset ] ---

    /** {@code hwloc_const_cpuset_t hwloc_topology_get_topology_cpuset(hwloc_topology_t topology)} */
    public static @NativeType("hwloc_const_cpuset_t") long hwloc_topology_get_topology_cpuset(@NativeType("hwloc_topology_t") long topology) {
        return $.topology_get_topology_cpuset(topology);
    }

    // --- [ hwloc_topology_get_allowed_cpuset ] ---

    /** {@code hwloc_const_cpuset_t hwloc_topology_get_allowed_cpuset(hwloc_topology_t topology)} */
    public static @NativeType("hwloc_const_cpuset_t") long hwloc_topology_get_allowed_cpuset(@NativeType("hwloc_topology_t") long topology) {
        return $.topology_get_allowed_cpuset(topology);
    }

    // --- [ hwloc_topology_get_complete_nodeset ] ---

    /** {@code hwloc_const_nodeset_t hwloc_topology_get_complete_nodeset(hwloc_topology_t topology)} */
    public static @NativeType("hwloc_const_nodeset_t") long hwloc_topology_get_complete_nodeset(@NativeType("hwloc_topology_t") long topology) {
        return $.topology_get_complete_nodeset(topology);
    }

    // --- [ hwloc_topology_get_topology_nodeset ] ---

    /** {@code hwloc_const_nodeset_t hwloc_topology_get_topology_nodeset(hwloc_topology_t topology)} */
    public static @NativeType("hwloc_const_nodeset_t") long hwloc_topology_get_topology_nodeset(@NativeType("hwloc_topology_t") long topology) {
        return $.topology_get_topology_nodeset(topology);
    }

    // --- [ hwloc_topology_get_allowed_nodeset ] ---

    /** {@code hwloc_const_nodeset_t hwloc_topology_get_allowed_nodeset(hwloc_topology_t topology)} */
    public static @NativeType("hwloc_const_nodeset_t") long hwloc_topology_get_allowed_nodeset(@NativeType("hwloc_topology_t") long topology) {
        return $.topology_get_allowed_nodeset(topology);
    }

    // --- [ hwloc_get_pci_busid_cpuset ] ---

    /** {@code int hwloc_get_pci_busid_cpuset(hwloc_topology_t topology, hwloc_cpuset_t cpuset, unsigned domain, unsigned bus, unsigned dev, unsigned func)} */
    public static int hwloc_get_pci_busid_cpuset(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_cpuset_t") long cpuset, @NativeType("unsigned") int domain, @NativeType("unsigned") int bus, @NativeType("unsigned") int dev, @NativeType("unsigned") int func) {
        return $.get_pci_busid_cpuset(topology, cpuset, domain, bus, dev, func);
    }

    // --- [ hwloc_memattr_get_by_name ] ---

    /** {@code int hwloc_memattr_get_by_name(hwloc_topology_t topology, char const * name, hwloc_memattr_id_t * id)} */
    public static int hwloc_memattr_get_by_name(@NativeType("hwloc_topology_t") long topology, @NativeType("char const *") ByteBuffer name, @NativeType("hwloc_memattr_id_t *") IntBuffer id) {
        if (CHECKS) {
            checkNT1(name);
            check(id, 1);
        }
        return $.memattr_get_by_name(topology, memAddress(name), memAddress(id));
    }

    /** {@code int hwloc_memattr_get_by_name(hwloc_topology_t topology, char const * name, hwloc_memattr_id_t * id)} */
    public static int hwloc_memattr_get_by_name(@NativeType("hwloc_topology_t") long topology, @NativeType("char const *") CharSequence name, @NativeType("hwloc_memattr_id_t *") IntBuffer id) {
        if (CHECKS) {
            check(id, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.memattr_get_by_name(topology, nameEncoded, memAddress(id));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_get_local_numanode_objs ] ---

    /** {@code int hwloc_get_local_numanode_objs(hwloc_topology_t topology, struct hwloc_location * location, unsigned int * nr, hwloc_obj_t * nodes, unsigned long flags)} */
    public static int hwloc_get_local_numanode_objs(@NativeType("hwloc_topology_t") long topology, @NativeType("struct hwloc_location *") hwloc_location location, @NativeType("unsigned int *") IntBuffer nr, @NativeType("hwloc_obj_t *") PointerBuffer nodes, @NativeType("unsigned long") long flags) {
        if (CHECKS) {
            check(nr, 1);
            check(nodes, nr.get(nr.position()));
        }
        return $.get_local_numanode_objs(topology, location.address(), memAddress(nr), memAddress(nodes), flags);
    }

    // --- [ hwloc_topology_get_default_nodeset ] ---

    /** {@code int hwloc_topology_get_default_nodeset(hwloc_topology_t topology, hwloc_nodeset_t nodeset, unsigned long flags)} */
    public static int hwloc_topology_get_default_nodeset(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_nodeset_t") long nodeset, @NativeType("unsigned long") long flags) {
        return $.topology_get_default_nodeset(topology, nodeset, flags);
    }

    // --- [ hwloc_memattr_get_value ] ---

    /** {@code int hwloc_memattr_get_value(hwloc_topology_t topology, hwloc_memattr_id_t attribute, hwloc_obj_t target_node, struct hwloc_location * initiator, unsigned long flags, hwloc_uint64_t * value)} */
    public static int hwloc_memattr_get_value(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_memattr_id_t") int attribute, @NativeType("hwloc_obj_t") hwloc_obj target_node, @Nullable @NativeType("struct hwloc_location *") hwloc_location initiator, @NativeType("unsigned long") long flags, @NativeType("hwloc_uint64_t *") LongBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.memattr_get_value(topology, attribute, target_node.address(), memAddressSafe(initiator), flags, memAddress(value));
    }

    // --- [ hwloc_memattr_get_best_target ] ---

    /** {@code int hwloc_memattr_get_best_target(hwloc_topology_t topology, hwloc_memattr_id_t attribute, struct hwloc_location * initiator, unsigned long flags, hwloc_obj_t * best_target, hwloc_uint64_t * value)} */
    public static int hwloc_memattr_get_best_target(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_memattr_id_t") int attribute, @Nullable @NativeType("struct hwloc_location *") hwloc_location initiator, @NativeType("unsigned long") long flags, @NativeType("hwloc_obj_t *") PointerBuffer best_target, @Nullable @NativeType("hwloc_uint64_t *") LongBuffer value) {
        if (CHECKS) {
            check(best_target, 1);
            checkSafe(value, 1);
        }
        return $.memattr_get_best_target(topology, attribute, memAddressSafe(initiator), flags, memAddress(best_target), memAddressSafe(value));
    }

    // --- [ hwloc_memattr_get_best_initiator ] ---

    /** {@code int hwloc_memattr_get_best_initiator(hwloc_topology_t topology, hwloc_memattr_id_t attribute, hwloc_obj_t target_node, unsigned long flags, struct hwloc_location * best_initiator, hwloc_uint64_t * value)} */
    public static int hwloc_memattr_get_best_initiator(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_memattr_id_t") int attribute, @NativeType("hwloc_obj_t") hwloc_obj target_node, @NativeType("unsigned long") long flags, @NativeType("struct hwloc_location *") hwloc_location.Buffer best_initiator, @Nullable @NativeType("hwloc_uint64_t *") LongBuffer value) {
        if (CHECKS) {
            check(best_initiator, 1);
            checkSafe(value, 1);
        }
        return $.memattr_get_best_initiator(topology, attribute, target_node.address(), flags, best_initiator.address(), memAddressSafe(value));
    }

    // --- [ hwloc_memattr_get_targets ] ---

    /** {@code int hwloc_memattr_get_targets(hwloc_topology_t topology, hwloc_memattr_id_t attribute, struct hwloc_location * initiator, unsigned long flags, unsigned int * nr, hwloc_obj_t * targets, hwloc_uint64_t * values)} */
    public static int hwloc_memattr_get_targets(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_memattr_id_t") int attribute, @Nullable @NativeType("struct hwloc_location *") hwloc_location initiator, @NativeType("unsigned long") long flags, @NativeType("unsigned int *") IntBuffer nr, @NativeType("hwloc_obj_t *") PointerBuffer targets, @Nullable @NativeType("hwloc_uint64_t *") LongBuffer values) {
        if (CHECKS) {
            check(nr, 1);
            check(targets, nr.get(nr.position()));
            checkSafe(values, nr.get(nr.position()));
        }
        return $.memattr_get_targets(topology, attribute, memAddressSafe(initiator), flags, memAddress(nr), memAddress(targets), memAddressSafe(values));
    }

    // --- [ hwloc_memattr_get_initiators ] ---

    /** {@code int hwloc_memattr_get_initiators(hwloc_topology_t topology, hwloc_memattr_id_t attribute, hwloc_obj_t target_node, unsigned long flags, unsigned int * nr, struct hwloc_location * initiators, hwloc_uint64_t * values)} */
    public static int hwloc_memattr_get_initiators(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_memattr_id_t") int attribute, @NativeType("hwloc_obj_t") hwloc_obj target_node, @NativeType("unsigned long") long flags, @NativeType("unsigned int *") IntBuffer nr, @NativeType("struct hwloc_location *") hwloc_location.Buffer initiators, @Nullable @NativeType("hwloc_uint64_t *") LongBuffer values) {
        if (CHECKS) {
            check(nr, 1);
            check(initiators, nr.get(nr.position()));
            checkSafe(values, nr.get(nr.position()));
        }
        return $.memattr_get_initiators(topology, attribute, target_node.address(), flags, memAddress(nr), initiators.address(), memAddressSafe(values));
    }

    // --- [ hwloc_memattr_get_name ] ---

    /** {@code int hwloc_memattr_get_name(hwloc_topology_t topology, hwloc_memattr_id_t attribute, char const ** name)} */
    public static int hwloc_memattr_get_name(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_memattr_id_t") int attribute, @NativeType("char const **") PointerBuffer name) {
        if (CHECKS) {
            check(name, 1);
        }
        return $.memattr_get_name(topology, attribute, memAddress(name));
    }

    // --- [ hwloc_memattr_get_flags ] ---

    /** {@code int hwloc_memattr_get_flags(hwloc_topology_t topology, hwloc_memattr_id_t attribute, unsigned long * flags)} */
    public static int hwloc_memattr_get_flags(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_memattr_id_t") int attribute, @NativeType("unsigned long *") CLongBuffer flags) {
        if (CHECKS) {
            check(flags, 1);
        }
        return $.memattr_get_flags(topology, attribute, memAddress(flags));
    }

    // --- [ hwloc_memattr_register ] ---

    /** {@code int hwloc_memattr_register(hwloc_topology_t topology, char const * name, unsigned long flags, hwloc_memattr_id_t * id)} */
    public static int hwloc_memattr_register(@NativeType("hwloc_topology_t") long topology, @NativeType("char const *") ByteBuffer name, @NativeType("unsigned long") long flags, @NativeType("hwloc_memattr_id_t *") IntBuffer id) {
        if (CHECKS) {
            checkNT1(name);
            check(id, 1);
        }
        return $.memattr_register(topology, memAddress(name), flags, memAddress(id));
    }

    /** {@code int hwloc_memattr_register(hwloc_topology_t topology, char const * name, unsigned long flags, hwloc_memattr_id_t * id)} */
    public static int hwloc_memattr_register(@NativeType("hwloc_topology_t") long topology, @NativeType("char const *") CharSequence name, @NativeType("unsigned long") long flags, @NativeType("hwloc_memattr_id_t *") IntBuffer id) {
        if (CHECKS) {
            check(id, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.memattr_register(topology, nameEncoded, flags, memAddress(id));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_memattr_set_value ] ---

    /** {@code int hwloc_memattr_set_value(hwloc_topology_t topology, hwloc_memattr_id_t attribute, hwloc_obj_t target_node, struct hwloc_location * initiator, unsigned long flags, hwloc_uint64_t value)} */
    public static int hwloc_memattr_set_value(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_memattr_id_t") int attribute, @NativeType("hwloc_obj_t") hwloc_obj target_node, @Nullable @NativeType("struct hwloc_location *") hwloc_location initiator, @NativeType("unsigned long") long flags, @NativeType("hwloc_uint64_t") long value) {
        return $.memattr_set_value(topology, attribute, target_node.address(), memAddressSafe(initiator), flags, value);
    }

    // --- [ hwloc_memtiers_get_nr ] ---

    /** {@code int hwloc_memtiers_get_nr(hwloc_topology_t topology, unsigned long flags)} */
    public static int hwloc_memtiers_get_nr(@NativeType("hwloc_topology_t") long topology, @NativeType("unsigned long") long flags) {
        return $.memtiers_get_nr(topology, flags);
    }

    // --- [ hwloc_memtiers_get_info ] ---

    /** {@code int hwloc_memtiers_get_info(hwloc_topology_t topology, unsigned int tier_index, hwloc_bitmap_t nodeset, unsigned long * kinds, struct hwloc_infos_s ** infosp, unsigned long flags)} */
    public static int hwloc_memtiers_get_info(@NativeType("hwloc_topology_t") long topology, @NativeType("unsigned int") int tier_index, @NativeType("hwloc_bitmap_t") long nodeset, @Nullable @NativeType("unsigned long *") CLongBuffer kinds, @Nullable @NativeType("struct hwloc_infos_s **") PointerBuffer infosp, @NativeType("unsigned long") long flags) {
        if (CHECKS) {
            checkSafe(kinds, 1);
            checkSafe(infosp, 1);
        }
        return $.memtiers_get_info(topology, tier_index, nodeset, memAddressSafe(kinds), memAddressSafe(infosp), flags);
    }

    // --- [ hwloc_cpukinds_get_nr ] ---

    /** {@code int hwloc_cpukinds_get_nr(hwloc_topology_t topology, unsigned long flags)} */
    public static int hwloc_cpukinds_get_nr(@NativeType("hwloc_topology_t") long topology, @NativeType("unsigned long") long flags) {
        return $.cpukinds_get_nr(topology, flags);
    }

    // --- [ hwloc_cpukinds_get_by_cpuset ] ---

    /** {@code int hwloc_cpukinds_get_by_cpuset(hwloc_topology_t topology, hwloc_const_bitmap_t cpuset, unsigned long flags)} */
    public static int hwloc_cpukinds_get_by_cpuset(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_bitmap_t") long cpuset, @NativeType("unsigned long") long flags) {
        return $.cpukinds_get_by_cpuset(topology, cpuset, flags);
    }

    // --- [ hwloc_cpukinds_get_info ] ---

    /** {@code int hwloc_cpukinds_get_info(hwloc_topology_t topology, unsigned int kind_index, hwloc_bitmap_t cpuset, int * efficiency, struct hwloc_infos_s ** infosp, unsigned long flags)} */
    public static int hwloc_cpukinds_get_info(@NativeType("hwloc_topology_t") long topology, @NativeType("unsigned int") int kind_index, @NativeType("hwloc_bitmap_t") long cpuset, @Nullable @NativeType("int *") IntBuffer efficiency, @NativeType("struct hwloc_infos_s **") PointerBuffer infosp, @NativeType("unsigned long") long flags) {
        if (CHECKS) {
            checkSafe(efficiency, 1);
            check(infosp, 1);
        }
        return $.cpukinds_get_info(topology, kind_index, cpuset, memAddressSafe(efficiency), memAddress(infosp), flags);
    }

    // --- [ hwloc_cpukinds_register ] ---

    /** {@code int hwloc_cpukinds_register(hwloc_topology_t topology, hwloc_bitmap_t cpuset, int forced_efficiency, struct hwloc_infos_s * infos, unsigned long flags)} */
    public static int hwloc_cpukinds_register(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_bitmap_t") long cpuset, int forced_efficiency, @Nullable @NativeType("struct hwloc_infos_s *") hwloc_infos_s infos, @NativeType("unsigned long") long flags) {
        return $.cpukinds_register(topology, cpuset, forced_efficiency, memAddressSafe(infos), flags);
    }

    // --- [ hwloc_topology_export_xml ] ---

    /** {@code int hwloc_topology_export_xml(hwloc_topology_t topology, char const * xmlpath, unsigned long flags)} */
    public static int hwloc_topology_export_xml(@NativeType("hwloc_topology_t") long topology, @NativeType("char const *") ByteBuffer xmlpath, @NativeType("unsigned long") long flags) {
        if (CHECKS) {
            checkNT1(xmlpath);
        }
        return $.topology_export_xml(topology, memAddress(xmlpath), flags);
    }

    /** {@code int hwloc_topology_export_xml(hwloc_topology_t topology, char const * xmlpath, unsigned long flags)} */
    public static int hwloc_topology_export_xml(@NativeType("hwloc_topology_t") long topology, @NativeType("char const *") CharSequence xmlpath, @NativeType("unsigned long") long flags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(xmlpath, true);
            var xmlpathEncoded = stack.getPointerAddress();
            return $.topology_export_xml(topology, xmlpathEncoded, flags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_topology_export_xmlbuffer ] ---

    /** {@code int hwloc_topology_export_xmlbuffer(hwloc_topology_t topology, char ** xmlbuffer, int * buflen, unsigned long flags)} */
    public static int hwloc_topology_export_xmlbuffer(@NativeType("hwloc_topology_t") long topology, @NativeType("char **") PointerBuffer xmlbuffer, @NativeType("int *") IntBuffer buflen, @NativeType("unsigned long") long flags) {
        if (CHECKS) {
            check(xmlbuffer, 1);
            check(buflen, 1);
        }
        return $.topology_export_xmlbuffer(topology, memAddress(xmlbuffer), memAddress(buflen), flags);
    }

    // --- [ hwloc_free_xmlbuffer ] ---

    /** {@code void hwloc_free_xmlbuffer(hwloc_topology_t topology, char * xmlbuffer)} */
    public static void hwloc_free_xmlbuffer(@NativeType("hwloc_topology_t") long topology, @NativeType("char *") ByteBuffer xmlbuffer) {
        $.free_xmlbuffer(topology, memAddress(xmlbuffer));
    }

    // --- [ hwloc_topology_set_userdata_export_callback ] ---

    /** {@code void hwloc_topology_set_userdata_export_callback(hwloc_topology_t topology, void (*) (void *, hwloc_topology_t, hwloc_obj_t) export_cb)} */
    public static void hwloc_topology_set_userdata_export_callback(@NativeType("hwloc_topology_t") long topology, @NativeType("void (*) (void *, hwloc_topology_t, hwloc_obj_t)") topology_set_userdata_export_callback export_cb) {
        $.topology_set_userdata_export_callback(topology, export_cb.address());
    }

    // --- [ hwloc_export_obj_userdata ] ---

    /** {@code int hwloc_export_obj_userdata(void * reserved, hwloc_topology_t topology, hwloc_obj_t obj, char const * name, void const * buffer, size_t length)} */
    public static int hwloc_export_obj_userdata(@NativeType("void *") long reserved, @NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj obj, @NativeType("char const *") ByteBuffer name, @NativeType("void const *") ByteBuffer buffer) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.export_obj_userdata(reserved, topology, obj.address(), memAddress(name), memAddress(buffer), (long)buffer.remaining());
    }

    /** {@code int hwloc_export_obj_userdata(void * reserved, hwloc_topology_t topology, hwloc_obj_t obj, char const * name, void const * buffer, size_t length)} */
    public static int hwloc_export_obj_userdata(@NativeType("void *") long reserved, @NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj obj, @NativeType("char const *") CharSequence name, @NativeType("void const *") ByteBuffer buffer) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.export_obj_userdata(reserved, topology, obj.address(), nameEncoded, memAddress(buffer), (long)buffer.remaining());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_export_obj_userdata_base64 ] ---

    /** {@code int hwloc_export_obj_userdata_base64(void * reserved, hwloc_topology_t topology, hwloc_obj_t obj, char const * name, void const * buffer, size_t length)} */
    public static int hwloc_export_obj_userdata_base64(@NativeType("void *") long reserved, @NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj obj, @NativeType("char const *") ByteBuffer name, @NativeType("void const *") ByteBuffer buffer) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.export_obj_userdata_base64(reserved, topology, obj.address(), memAddress(name), memAddress(buffer), (long)buffer.remaining());
    }

    /** {@code int hwloc_export_obj_userdata_base64(void * reserved, hwloc_topology_t topology, hwloc_obj_t obj, char const * name, void const * buffer, size_t length)} */
    public static int hwloc_export_obj_userdata_base64(@NativeType("void *") long reserved, @NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj obj, @NativeType("char const *") CharSequence name, @NativeType("void const *") ByteBuffer buffer) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.export_obj_userdata_base64(reserved, topology, obj.address(), nameEncoded, memAddress(buffer), (long)buffer.remaining());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_topology_set_userdata_import_callback ] ---

    /** {@code void hwloc_topology_set_userdata_import_callback(hwloc_topology_t topology, void (*) (hwloc_topology_t, hwloc_obj_t, char const *, void const *, size_t) import_cb)} */
    public static void hwloc_topology_set_userdata_import_callback(@NativeType("hwloc_topology_t") long topology, @NativeType("void (*) (hwloc_topology_t, hwloc_obj_t, char const *, void const *, size_t)") topology_set_userdata_import_callback import_cb) {
        $.topology_set_userdata_import_callback(topology, import_cb.address());
    }

    // --- [ hwloc_topology_export_synthetic ] ---

    /** {@code int hwloc_topology_export_synthetic(hwloc_topology_t topology, char * buffer, size_t buflen, unsigned long flags)} */
    public static int hwloc_topology_export_synthetic(@NativeType("hwloc_topology_t") long topology, @NativeType("char *") ByteBuffer buffer, @NativeType("unsigned long") long flags) {
        return $.topology_export_synthetic(topology, memAddress(buffer), (long)buffer.remaining(), flags);
    }

    // --- [ hwloc_distances_get ] ---

    /** {@code int hwloc_distances_get(hwloc_topology_t topology, unsigned int * nr, struct hwloc_distances_s ** distances, unsigned long kind, unsigned long flags)} */
    public static int hwloc_distances_get(@NativeType("hwloc_topology_t") long topology, @NativeType("unsigned int *") IntBuffer nr, @NativeType("struct hwloc_distances_s **") PointerBuffer distances, @NativeType("unsigned long") long kind, @NativeType("unsigned long") long flags) {
        if (CHECKS) {
            check(nr, 1);
            check(distances, nr.get(nr.position()));
        }
        return $.distances_get(topology, memAddress(nr), memAddress(distances), kind, flags);
    }

    // --- [ hwloc_distances_get_by_depth ] ---

    /** {@code int hwloc_distances_get_by_depth(hwloc_topology_t topology, int depth, unsigned int * nr, struct hwloc_distances_s ** distances, unsigned long kind, unsigned long flags)} */
    public static int hwloc_distances_get_by_depth(@NativeType("hwloc_topology_t") long topology, int depth, @NativeType("unsigned int *") IntBuffer nr, @NativeType("struct hwloc_distances_s **") PointerBuffer distances, @NativeType("unsigned long") long kind, @NativeType("unsigned long") long flags) {
        if (CHECKS) {
            check(nr, 1);
            check(distances, nr.get(nr.position()));
        }
        return $.distances_get_by_depth(topology, depth, memAddress(nr), memAddress(distances), kind, flags);
    }

    // --- [ hwloc_distances_get_by_type ] ---

    /** {@code int hwloc_distances_get_by_type(hwloc_topology_t topology, hwloc_obj_type_t type, unsigned int * nr, struct hwloc_distances_s ** distances, unsigned long kind, unsigned long flags)} */
    public static int hwloc_distances_get_by_type(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_type_t") int type, @NativeType("unsigned int *") IntBuffer nr, @NativeType("struct hwloc_distances_s **") PointerBuffer distances, @NativeType("unsigned long") long kind, @NativeType("unsigned long") long flags) {
        if (CHECKS) {
            check(nr, 1);
            check(distances, nr.get(nr.position()));
        }
        return $.distances_get_by_type(topology, type, memAddress(nr), memAddress(distances), kind, flags);
    }

    // --- [ hwloc_distances_get_by_name ] ---

    /** {@code int hwloc_distances_get_by_name(hwloc_topology_t topology, char const * name, unsigned int * nr, struct hwloc_distances_s ** distances, unsigned long flags)} */
    public static int hwloc_distances_get_by_name(@NativeType("hwloc_topology_t") long topology, @NativeType("char const *") ByteBuffer name, @NativeType("unsigned int *") IntBuffer nr, @NativeType("struct hwloc_distances_s **") PointerBuffer distances, @NativeType("unsigned long") long flags) {
        if (CHECKS) {
            checkNT1(name);
            check(nr, 1);
            check(distances, nr.get(nr.position()));
        }
        return $.distances_get_by_name(topology, memAddress(name), memAddress(nr), memAddress(distances), flags);
    }

    /** {@code int hwloc_distances_get_by_name(hwloc_topology_t topology, char const * name, unsigned int * nr, struct hwloc_distances_s ** distances, unsigned long flags)} */
    public static int hwloc_distances_get_by_name(@NativeType("hwloc_topology_t") long topology, @NativeType("char const *") CharSequence name, @NativeType("unsigned int *") IntBuffer nr, @NativeType("struct hwloc_distances_s **") PointerBuffer distances, @NativeType("unsigned long") long flags) {
        if (CHECKS) {
            check(nr, 1);
            check(distances, nr.get(nr.position()));
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.distances_get_by_name(topology, nameEncoded, memAddress(nr), memAddress(distances), flags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_distances_get_name ] ---

    /** {@code char const * hwloc_distances_get_name(hwloc_topology_t topology, struct hwloc_distances_s * distances)} */
    public static @Nullable @NativeType("char const *") String hwloc_distances_get_name(@NativeType("hwloc_topology_t") long topology, @NativeType("struct hwloc_distances_s *") hwloc_distances_s distances) {
        var __result = $.distances_get_name(topology, distances.address());
        return memASCIISafe(__result);
    }

    // --- [ hwloc_distances_release ] ---

    /** {@code void hwloc_distances_release(hwloc_topology_t topology, struct hwloc_distances_s * distances)} */
    public static void hwloc_distances_release(@NativeType("hwloc_topology_t") long topology, @NativeType("struct hwloc_distances_s *") hwloc_distances_s distances) {
        $.distances_release(topology, distances.address());
    }

    // --- [ hwloc_distances_transform ] ---

    /** {@code int hwloc_distances_transform(hwloc_topology_t topology, struct hwloc_distances_s * distances, enum hwloc_distances_transform_e transform, void * transform_attr, unsigned long flags)} */
    public static int hwloc_distances_transform(@NativeType("hwloc_topology_t") long topology, @NativeType("struct hwloc_distances_s *") hwloc_distances_s distances, @NativeType("enum hwloc_distances_transform_e") int transform, @NativeType("void *") long transform_attr, @NativeType("unsigned long") long flags) {
        return $.distances_transform(topology, distances.address(), transform, transform_attr, flags);
    }

    // --- [ hwloc_distances_add_create ] ---

    /** {@code hwloc_distances_add_handle_t hwloc_distances_add_create(hwloc_topology_t topology, char const * name, unsigned long kind, unsigned long flags)} */
    public static @NativeType("hwloc_distances_add_handle_t") long hwloc_distances_add_create(@NativeType("hwloc_topology_t") long topology, @Nullable @NativeType("char const *") ByteBuffer name, @NativeType("unsigned long") long kind, @NativeType("unsigned long") long flags) {
        if (CHECKS) {
            checkNT1Safe(name);
        }
        return $.distances_add_create(topology, memAddressSafe(name), kind, flags);
    }

    /** {@code hwloc_distances_add_handle_t hwloc_distances_add_create(hwloc_topology_t topology, char const * name, unsigned long kind, unsigned long flags)} */
    public static @NativeType("hwloc_distances_add_handle_t") long hwloc_distances_add_create(@NativeType("hwloc_topology_t") long topology, @Nullable @NativeType("char const *") CharSequence name, @NativeType("unsigned long") long kind, @NativeType("unsigned long") long flags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCIISafe(name, true);
            var nameEncoded = name == null ? NULL : stack.getPointerAddress();
            return $.distances_add_create(topology, nameEncoded, kind, flags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_distances_add_values ] ---

    /** {@code int hwloc_distances_add_values(hwloc_topology_t topology, hwloc_distances_add_handle_t handle, unsigned int nbobjs, hwloc_obj_t * objs, hwloc_uint64_t * values, unsigned long flags)} */
    public static int hwloc_distances_add_values(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_distances_add_handle_t") long handle, @NativeType("unsigned int") int nbobjs, @NativeType("hwloc_obj_t *") PointerBuffer objs, @NativeType("hwloc_uint64_t *") LongBuffer values, @NativeType("unsigned long") long flags) {
        if (CHECKS) {
            check(objs, nbobjs);
            check(values, nbobjs * nbobjs);
        }
        return $.distances_add_values(topology, handle, nbobjs, memAddress(objs), memAddress(values), flags);
    }

    // --- [ hwloc_distances_add_commit ] ---

    /** {@code int hwloc_distances_add_commit(hwloc_topology_t topology, hwloc_distances_add_handle_t handle, unsigned long flags)} */
    public static int hwloc_distances_add_commit(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_distances_add_handle_t") long handle, @NativeType("unsigned long") long flags) {
        return $.distances_add_commit(topology, handle, flags);
    }

    // --- [ hwloc_distances_remove ] ---

    /** {@code int hwloc_distances_remove(hwloc_topology_t topology)} */
    public static int hwloc_distances_remove(@NativeType("hwloc_topology_t") long topology) {
        return $.distances_remove(topology);
    }

    // --- [ hwloc_distances_remove_by_depth ] ---

    /** {@code int hwloc_distances_remove_by_depth(hwloc_topology_t topology, int depth)} */
    public static int hwloc_distances_remove_by_depth(@NativeType("hwloc_topology_t") long topology, int depth) {
        return $.distances_remove_by_depth(topology, depth);
    }

    // --- [ hwloc_distances_release_remove ] ---

    /** {@code int hwloc_distances_release_remove(hwloc_topology_t topology, struct hwloc_distances_s * distances)} */
    public static int hwloc_distances_release_remove(@NativeType("hwloc_topology_t") long topology, @NativeType("struct hwloc_distances_s *") hwloc_distances_s distances) {
        return $.distances_release_remove(topology, distances.address());
    }

    // --- [ hwloc_topology_diff_build ] ---

    /** {@code int hwloc_topology_diff_build(hwloc_topology_t topology, hwloc_topology_t newtopology, unsigned long flags, hwloc_topology_diff_t * diff)} */
    public static int hwloc_topology_diff_build(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_topology_t") long newtopology, @NativeType("unsigned long") long flags, @NativeType("hwloc_topology_diff_t *") PointerBuffer diff) {
        if (CHECKS) {
            check(diff, 1);
        }
        return $.topology_diff_build(topology, newtopology, flags, memAddress(diff));
    }

    // --- [ hwloc_topology_diff_apply ] ---

    /** {@code int hwloc_topology_diff_apply(hwloc_topology_t topology, hwloc_topology_diff_t diff, unsigned long flags)} */
    public static int hwloc_topology_diff_apply(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_topology_diff_t") long diff, @NativeType("unsigned long") long flags) {
        return $.topology_diff_apply(topology, diff, flags);
    }

    // --- [ hwloc_topology_diff_destroy ] ---

    /** {@code int hwloc_topology_diff_destroy(hwloc_topology_diff_t diff)} */
    public static int hwloc_topology_diff_destroy(@NativeType("hwloc_topology_diff_t") long diff) {
        return $.topology_diff_destroy(diff);
    }

    // --- [ hwloc_topology_diff_load_xml ] ---

    /** {@code int hwloc_topology_diff_load_xml(char const * xmlpath, hwloc_topology_diff_t * diff, char ** refname)} */
    public static int hwloc_topology_diff_load_xml(@NativeType("char const *") ByteBuffer xmlpath, @NativeType("hwloc_topology_diff_t *") PointerBuffer diff, @NativeType("char **") PointerBuffer refname) {
        if (CHECKS) {
            checkNT1(xmlpath);
            check(diff, 1);
            check(refname, 1);
        }
        return $.topology_diff_load_xml(memAddress(xmlpath), memAddress(diff), memAddress(refname));
    }

    /** {@code int hwloc_topology_diff_load_xml(char const * xmlpath, hwloc_topology_diff_t * diff, char ** refname)} */
    public static int hwloc_topology_diff_load_xml(@NativeType("char const *") CharSequence xmlpath, @NativeType("hwloc_topology_diff_t *") PointerBuffer diff, @NativeType("char **") PointerBuffer refname) {
        if (CHECKS) {
            check(diff, 1);
            check(refname, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(xmlpath, true);
            var xmlpathEncoded = stack.getPointerAddress();
            return $.topology_diff_load_xml(xmlpathEncoded, memAddress(diff), memAddress(refname));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_topology_diff_export_xml ] ---

    /** {@code int hwloc_topology_diff_export_xml(hwloc_topology_diff_t diff, char const * refname, char const * xmlpath)} */
    public static int hwloc_topology_diff_export_xml(@NativeType("hwloc_topology_diff_t") long diff, @NativeType("char const *") ByteBuffer refname, @NativeType("char const *") ByteBuffer xmlpath) {
        if (CHECKS) {
            checkNT1(refname);
            checkNT1(xmlpath);
        }
        return $.topology_diff_export_xml(diff, memAddress(refname), memAddress(xmlpath));
    }

    /** {@code int hwloc_topology_diff_export_xml(hwloc_topology_diff_t diff, char const * refname, char const * xmlpath)} */
    public static int hwloc_topology_diff_export_xml(@NativeType("hwloc_topology_diff_t") long diff, @NativeType("char const *") CharSequence refname, @NativeType("char const *") CharSequence xmlpath) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(refname, true);
            var refnameEncoded = stack.getPointerAddress();
            stack.nUTF8(xmlpath, true);
            var xmlpathEncoded = stack.getPointerAddress();
            return $.topology_diff_export_xml(diff, refnameEncoded, xmlpathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hwloc_topology_diff_load_xmlbuffer ] ---

    /** {@code int hwloc_topology_diff_load_xmlbuffer(char const * xmlbuffer, int buflen, hwloc_topology_diff_t * diff, char ** refname)} */
    public static int hwloc_topology_diff_load_xmlbuffer(@NativeType("char const *") ByteBuffer xmlbuffer, @NativeType("hwloc_topology_diff_t *") PointerBuffer diff, @NativeType("char **") PointerBuffer refname) {
        if (CHECKS) {
            check(diff, 1);
            check(refname, 1);
        }
        return $.topology_diff_load_xmlbuffer(memAddress(xmlbuffer), xmlbuffer.remaining(), memAddress(diff), memAddress(refname));
    }

    // --- [ hwloc_topology_diff_export_xmlbuffer ] ---

    /** {@code int hwloc_topology_diff_export_xmlbuffer(hwloc_topology_diff_t diff, char const * refname, char ** xmlbuffer, int * buflen)} */
    public static int hwloc_topology_diff_export_xmlbuffer(@NativeType("hwloc_topology_diff_t") long diff, @NativeType("char const *") ByteBuffer refname, @NativeType("char **") PointerBuffer xmlbuffer, @NativeType("int *") IntBuffer buflen) {
        if (CHECKS) {
            checkNT1(refname);
            check(xmlbuffer, 1);
            check(buflen, 1);
        }
        return $.topology_diff_export_xmlbuffer(diff, memAddress(refname), memAddress(xmlbuffer), memAddress(buflen));
    }

    /** {@code int hwloc_topology_diff_export_xmlbuffer(hwloc_topology_diff_t diff, char const * refname, char ** xmlbuffer, int * buflen)} */
    public static int hwloc_topology_diff_export_xmlbuffer(@NativeType("hwloc_topology_diff_t") long diff, @NativeType("char const *") CharSequence refname, @NativeType("char **") PointerBuffer xmlbuffer, @NativeType("int *") IntBuffer buflen) {
        if (CHECKS) {
            check(xmlbuffer, 1);
            check(buflen, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(refname, true);
            var refnameEncoded = stack.getPointerAddress();
            return $.topology_diff_export_xmlbuffer(diff, refnameEncoded, memAddress(xmlbuffer), memAddress(buflen));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static int hwloc_get_type_or_below_depth(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_type_t") int type) {
        int depth = hwloc_get_type_depth(topology, type);

        if (depth != HWLOC_TYPE_DEPTH_UNKNOWN) {
            return depth;
        }

        /* find the lowest existing level with type order <= */
        for (depth = 0; ; depth++) {
            if (hwloc_compare_types(hwloc_get_depth_type(topology, depth), type) > 0) {
                return depth - 1;
            }
        }

        /* Shouldn't ever happen, as there is always a PU level with higher order and known depth.  */
        /* abort(); */
    }

    public static int hwloc_get_type_or_above_depth(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_type_t") int type) {
        int depth = hwloc_get_type_depth(topology, type);

        if (depth != HWLOC_TYPE_DEPTH_UNKNOWN) {
            return depth;
        }

        /* find the lowest existing level with type order <= */
        for (depth = 0; ; depth++) {
            if (hwloc_compare_types(hwloc_get_depth_type(topology, depth), type) > 0) {
                return depth - 1;
            }
        }

        /* Shouldn't ever happen, as there is always a PU level with higher order and known depth.  */
        /* abort(); */
    }

    public static int hwloc_get_nbobjs_by_type(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_type_t") int type) {
        int depth = hwloc_get_type_depth(topology, type);
        if (depth == HWLOC_TYPE_DEPTH_UNKNOWN) {
            return 0;
        }
        if (depth == HWLOC_TYPE_DEPTH_MULTIPLE) {
            return -1; /* FIXME: agregate nbobjs from different levels? */
        }
        return hwloc_get_nbobjs_by_depth(topology, depth);
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_root_obj(@NativeType("hwloc_topology_t") long topology) {
        return hwloc_get_obj_by_depth (topology, 0, 0);
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_obj_by_type(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_type_t") int type, @NativeType("unsigned") int idx) {
        int depth = hwloc_get_type_depth(topology, type);
        if (depth == HWLOC_TYPE_DEPTH_UNKNOWN) {
            return null;
        }
        if (depth == HWLOC_TYPE_DEPTH_MULTIPLE) {
            return null;
        }
        return hwloc_get_obj_by_depth(topology, depth, idx);
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_next_obj_by_depth(@NativeType("hwloc_topology_t") long topology, int depth, @Nullable @NativeType("hwloc_obj_t") hwloc_obj prev) {
        if (prev == null) {
            return hwloc_get_obj_by_depth(topology, depth, 0);
        }
        if (prev.depth() != depth) {
            return null;
        }
        return prev.next_cousin();
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_next_obj_by_type(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_type_t") int type, @Nullable @NativeType("hwloc_obj_t") hwloc_obj prev) {
        int depth = hwloc_get_type_depth(topology, type);
        if (depth == HWLOC_TYPE_DEPTH_UNKNOWN || depth == HWLOC_TYPE_DEPTH_MULTIPLE) {
            return null;
        }
        return hwloc_get_next_obj_by_depth(topology, depth, prev);
    }

    @Nullable
    public static @NativeType("char const *") String hwloc_obj_get_info_by_name(@NativeType("hwloc_obj_t") hwloc_obj obj, String name) {
        return hwloc_get_info_by_name(obj.infos(), name);
    }

    @Nullable
    public static @NativeType("char const *") String hwloc_get_info_by_name(@NativeType("struct hwloc_infos_s") hwloc_infos_s infos, String name) {
        if (infos.count() == 0) {
            return null;
        }
        hwloc_info_s.Buffer array = Objects.requireNonNull(infos.array());
        for (hwloc_info_s info : array) {
            if (info.nameString().equals(name)) {
                return info.valueString();
            }
        }
        return null;
    }

    public static int hwloc_obj_add_info(@NativeType("hwloc_obj_t") hwloc_obj obj, @NativeType("char const *") ByteBuffer name, @NativeType("char const *") ByteBuffer value) {
        return hwloc_modify_infos(obj.infos(), HWLOC_MODIFY_INFOS_OP_ADD, name, value) >= 0 ? 0 : -1;
    }

    public static int hwloc_obj_add_info(@NativeType("hwloc_obj_t") hwloc_obj obj, @NativeType("char const *") CharSequence name, @NativeType("char const *") CharSequence value) {
        return hwloc_modify_infos(obj.infos(), HWLOC_MODIFY_INFOS_OP_ADD, name, value) >= 0 ? 0 : -1;
    }

    @Nullable
    public static ByteBuffer hwloc_alloc_membind_policy(@NativeType("hwloc_topology_t") long topology, @NativeType("size_t") long len, @NativeType("hwloc_const_cpuset_t") long set, @NativeType("hwloc_membind_policy_t") int policy, int flags) {
        ByteBuffer p = hwloc_alloc_membind(topology, len, set, policy, flags);
        if (p != null) {
            return p;
        }

        if (hwloc_set_membind(topology, set, policy, flags) < 0)
            /* hwloc_set_membind() takes care of ignoring errors if non-STRICT */ {
            return null;
        }

        p = hwloc_alloc(topology, len);
        if (p != null && policy != HWLOC_MEMBIND_FIRSTTOUCH)
            /* Enforce the binding by touching the data */ {
            memSet(p, 0);
        }
        return p;
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_first_largest_obj_inside_cpuset(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long set) {
        hwloc_obj obj = Objects.requireNonNull(hwloc_get_root_obj(topology));
        if (!hwloc_bitmap_intersects(obj.cpuset(), set)) {
            return null;
        }
        while (!hwloc_bitmap_isincluded(obj.cpuset(), set)) {
            /* while the object intersects without being included, look at its children */
            hwloc_obj child = obj.first_child();
            while (child != null) {
                if (hwloc_bitmap_intersects(child.cpuset(), set)) {
                    break;
                }
                child = child.next_sibling();
            }
            if (child == null)
                /* no child intersects, return their father */ {
                return obj;
            }
            /* found one intersecting child, look at its children */
            obj = child;
        }
        /* obj is included, return it */
        return obj;
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_next_obj_inside_cpuset_by_depth(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long set, int depth, @Nullable @NativeType("hwloc_obj_t") hwloc_obj prev) {
        hwloc_obj next = hwloc_get_next_obj_by_depth(topology, depth, prev);
        while (next != null && (hwloc_bitmap_iszero(next.cpuset()) || !hwloc_bitmap_isincluded(next.cpuset(), set))) {
            next = next.next_cousin();
        }
        return next;
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_next_obj_inside_cpuset_by_type(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long set, @NativeType("hwloc_obj_type_t") int type, @Nullable @NativeType("hwloc_obj_t") hwloc_obj prev) {
        int depth = hwloc_get_type_depth(topology, type);
        if (depth == HWLOC_TYPE_DEPTH_UNKNOWN || depth == HWLOC_TYPE_DEPTH_MULTIPLE) {
            return null;
        }
        return hwloc_get_next_obj_inside_cpuset_by_depth(topology, set, depth, prev);
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_obj_inside_cpuset_by_depth(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long set, int depth, @NativeType("unsigned") int idx) {
        hwloc_obj obj = hwloc_get_obj_by_depth(topology, depth, 0);

        int count = 0;
        while (obj != null) {
            if (!hwloc_bitmap_iszero(obj.cpuset()) && hwloc_bitmap_isincluded(obj.cpuset(), set)) {
                if (count == idx) {
                    return obj;
                }
                count++;
            }
            obj = obj.next_cousin();
        }
        return null;
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_obj_inside_cpuset_by_type(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long set, @NativeType("hwloc_obj_type_t") int type, @NativeType("unsigned") int idx) {
        int depth = hwloc_get_type_depth(topology, type);
        if (depth == HWLOC_TYPE_DEPTH_UNKNOWN || depth == HWLOC_TYPE_DEPTH_MULTIPLE) {
            return null;
        }
        return hwloc_get_obj_inside_cpuset_by_depth(topology, set, depth, idx);
    }

    public static @NativeType("unsigned") int hwloc_get_nbobjs_inside_cpuset_by_depth(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long set, int depth) {
        hwloc_obj obj = hwloc_get_obj_by_depth(topology, depth, 0);

        int count = 0;
        while (obj != null) {
            if (!hwloc_bitmap_iszero(obj.cpuset()) && hwloc_bitmap_isincluded(obj.cpuset(), set)) {
                count++;
            }
            obj = obj.next_cousin();
        }
        return count;
    }

    public static int hwloc_get_nbobjs_inside_cpuset_by_type(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long set, @NativeType("hwloc_obj_type_t") int type) {
        int depth = hwloc_get_type_depth(topology, type);
        if (depth == HWLOC_TYPE_DEPTH_UNKNOWN) {
            return 0;
        }
        if (depth == HWLOC_TYPE_DEPTH_MULTIPLE) {
            return -1; /* FIXME: agregate nbobjs from different levels? */
        }
        return hwloc_get_nbobjs_inside_cpuset_by_depth(topology, set, depth);
    }

    public static int hwloc_get_obj_index_inside_cpuset(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long set, @NativeType("hwloc_obj_t") hwloc_obj obj) {
        if (!hwloc_bitmap_isincluded(obj.cpuset(), set)) {
            return -1;
        }
        /* count how many objects are inside the cpuset on the way from us to the beginning of the level */
        int idx = 0;
        while ((obj = obj.prev_cousin()) != null) {
            if (!hwloc_bitmap_iszero(obj.cpuset()) && hwloc_bitmap_isincluded(obj.cpuset(), set)) {
                idx++;
            }
        }
        return idx;
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_child_covering_cpuset(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long set, @NativeType("hwloc_obj_t") hwloc_obj parent) {
        if (hwloc_bitmap_iszero(set)) {
            return null;
        }
        hwloc_obj child = parent.first_child();
        while (child != null) {
            if (child.cpuset() != NULL && hwloc_bitmap_isincluded(set, child.cpuset())) {
                return child;
            }
            child = child.next_sibling();
        }
        return null;
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_obj_covering_cpuset(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long set) {
        if (hwloc_bitmap_iszero(set)) {
            return null;
        }
        hwloc_obj current = Objects.requireNonNull(hwloc_get_root_obj(topology));
        if (!hwloc_bitmap_isincluded(set, current.cpuset())) {
            return null;
        }
        while (true) {
            hwloc_obj child = hwloc_get_child_covering_cpuset(topology, set, current);
            if (child == null) {
                return current;
            }
            current = child;
        }
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_next_obj_covering_cpuset_by_depth(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long set, int depth, @Nullable @NativeType("hwloc_obj_t") hwloc_obj prev) {
        hwloc_obj next = hwloc_get_next_obj_by_depth(topology, depth, prev);
        while (next != null && !hwloc_bitmap_intersects(set, next.cpuset())) {
            next = next.next_cousin();
        }
        return next;
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_next_obj_covering_cpuset_by_type(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long set, @NativeType("hwloc_obj_type_t") int type, @Nullable @NativeType("hwloc_obj_t") hwloc_obj prev) {
        int depth = hwloc_get_type_depth(topology, type);
        if (depth == HWLOC_TYPE_DEPTH_UNKNOWN || depth == HWLOC_TYPE_DEPTH_MULTIPLE) {
            return null;
        }
        return hwloc_get_next_obj_covering_cpuset_by_depth(topology, set, depth, prev);
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_ancestor_obj_by_depth(@NativeType("hwloc_topology_t") long topology, int depth, @NativeType("hwloc_obj_t") hwloc_obj obj) {
        hwloc_obj ancestor = obj;
        if (obj.depth() < depth) {
            return null;
        }
        while (ancestor != null && ancestor.depth() > depth) {
            ancestor = ancestor.parent();
        }
        return ancestor;
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_ancestor_obj_by_type(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_type_t") int type, @NativeType("hwloc_obj_t") hwloc_obj obj) {
        hwloc_obj ancestor = obj.parent();
        while (ancestor != null && ancestor.type() != type) {
            ancestor = ancestor.parent();
        }
        return ancestor;
    }

    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_common_ancestor_obj(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj obj1, @NativeType("hwloc_obj_t") hwloc_obj obj2) {
        /* the loop isn't so easy since intermediate ancestors may have
         * different depth, causing us to alternate between using obj1->parent
         * and obj2->parent. Also, even if at some point we find ancestors of
         * of the same depth, their ancestors may have different depth again.
         */
        while (obj1.address() != obj2.address()) {
            while (obj1.depth() > obj2.depth()) {
                obj1 = Objects.requireNonNull(obj1.parent());
            }
            while (obj2.depth() > obj1.depth()) {
                obj2 = Objects.requireNonNull(obj2.parent());
            }
            if (obj1.address() != obj2.address() && obj1.depth() == obj2.depth()) {
                obj1 = Objects.requireNonNull(obj1.parent());
                obj2 = Objects.requireNonNull(obj2.parent());
            }
        }
        return obj1;
    }

    public static @NativeType("int") boolean hwloc_obj_is_in_subtree(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj obj, @NativeType("hwloc_obj_t") hwloc_obj subtree_root) {
        long sub_bitmap   = obj.cpuset();
        long super_bitmap = subtree_root.cpuset();
        return sub_bitmap != NULL && super_bitmap != NULL && hwloc_bitmap_isincluded(sub_bitmap, super_bitmap);
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_next_child(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj parent, @Nullable @NativeType("hwloc_obj_t") hwloc_obj prev) {
        hwloc_obj obj;

        int state = 0;
        if (prev != null) {
            int type = prev.type();
            if (type == HWLOC_OBJ_MISC) {
                state = 3;
            } else if (hwloc_obj_type_is_io(type)) {
                state = 2;
            } else if (hwloc_obj_type_is_memory(type)) {
                state = 1;
            }
            obj = prev.next_sibling();
        } else {
            obj = parent.first_child();
        }
        if (obj == null && state == 0) {
            obj = parent.memory_first_child();
            state = 1;
        }
        if (obj == null && state == 1) {
            obj = parent.io_first_child();
            state = 2;
        }
        if (obj == null && state == 2) {
            obj = parent.misc_first_child();
            //state = 3;
        }
        return obj;
    }

    public static int hwloc_get_cache_type_depth(@NativeType("hwloc_topology_t") long topology, @NativeType("unsigned") int cachelevel, @NativeType("hwloc_obj_cache_type_t") int cachetype) {
        int depth;
        int found = HWLOC_TYPE_DEPTH_UNKNOWN;
        for (depth = 0; ; depth++) {
            hwloc_obj obj = hwloc_get_obj_by_depth(topology, depth, 0);
            if (obj == null) {
                break;
            }
            if (!hwloc_obj_type_is_dcache(obj.type()) || obj.attr().cache().depth() != cachelevel)
                /* doesn't match, try next depth */ {
                continue;
            }
            if (cachetype == -1) {
                if (found != HWLOC_TYPE_DEPTH_UNKNOWN) {
                    /* second match, return MULTIPLE */
                    return HWLOC_TYPE_DEPTH_MULTIPLE;
                }
                /* first match, mark it as found */
                found = depth;
                continue;
            }
            if (obj.attr().cache().type() == cachetype || obj.attr().cache().type() == HWLOC_OBJ_CACHE_UNIFIED)
                /* exact match (either unified is alone, or we match instruction or data), return immediately */ {
                return depth;
            }
        }
        /* went to the bottom, return what we found */
        return found;
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_cache_covering_cpuset(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long set) {
        hwloc_obj current = hwloc_get_obj_covering_cpuset(topology, set);
        while (current != null) {
            if (hwloc_obj_type_is_dcache(current.type())) {
                return current;
            }
            current = current.parent();
        }
        return null;
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_shared_cache_covering_obj(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj obj) {
        if (obj.cpuset() == NULL) {
            return null;
        }
        hwloc_obj current = obj.parent();
        while (current != null) {
            if (!hwloc_bitmap_isequal(current.cpuset(), obj.cpuset()) && hwloc_obj_type_is_dcache(current.type())) {
                return current;
            }
            current = current.parent();
        }
        return null;
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_pu_obj_by_os_index(@NativeType("hwloc_topology_t") long topology, @NativeType("unsigned") int os_index) {
        hwloc_obj obj = null;
        while ((obj = hwloc_get_next_obj_by_type(topology, HWLOC_OBJ_PU, obj)) != null) {
            if (obj.os_index() == os_index) {
                return obj;
            }
        }
        return null;
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_numanode_obj_by_os_index(@NativeType("hwloc_topology_t") long topology, @NativeType("unsigned") int os_index) {
        hwloc_obj obj = null;
        while ((obj = hwloc_get_next_obj_by_type(topology, HWLOC_OBJ_NUMANODE, obj)) != null) {
            if (obj.os_index() == os_index) {
                return obj;
            }
        }
        return null;
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_obj_below_by_type(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_type_t") int type1, @NativeType("unsigned") int idx1, @NativeType("hwloc_obj_type_t") int type2, @NativeType("unsigned") int idx2) {
        hwloc_obj obj = hwloc_get_obj_by_type(topology, type1, idx1);
        if (obj == null) {
            return null;
        }
        return hwloc_get_obj_inside_cpuset_by_type(topology, obj.cpuset(), type2, idx2);
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_obj_below_array_by_type(@NativeType("hwloc_topology_t") long topology, int nr, @NativeType("hwloc_obj_type_t *") IntBuffer typev, @NativeType("unsigned *") IntBuffer idxv) {
        hwloc_obj obj = hwloc_get_root_obj(topology);
        for (int i = 0; i < nr; i++) {
            if (obj == null) {
                return null;
            }
            obj = hwloc_get_obj_inside_cpuset_by_type(topology, obj.cpuset(), typev.get(typev.position() + i), idxv.get(idxv.position() + i));
        }
        return obj;
    }

    public static int hwloc_distrib(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t *") PointerBuffer roots, @NativeType("unsigned") int n_roots, @NativeType("hwloc_cpuset_t *") PointerBuffer set, @NativeType("unsigned") int n, int until, @NativeType("unsigned long") long flags) {
        if ((flags & ~HWLOC_DISTRIB_FLAG_REVERSE) != 0) {
            return -1;
        }

        int tot_weight = 0;
        for (int i = 0; i < n_roots; i++) {
            tot_weight += hwloc_bitmap_weight(hwloc_obj.create(roots.get(roots.position() + i)).cpuset());
        }

        PointerBuffer cpusetp = set.slice();
        for (int i = 0, given = 0, givenweight = 0; i < n_roots; i++) {
            hwloc_obj root   = hwloc_obj.create(roots.get(roots.position() + ((flags & HWLOC_DISTRIB_FLAG_REVERSE) != 0 ? n_roots - 1 - i : i)));
            long      cpuset = root.cpuset();
            while (!hwloc_obj_type_is_normal(root.type()))
                /* If memory/io/misc, walk up to normal parent */ {
                root = Objects.requireNonNull(root.parent());
            }
            int weight = hwloc_bitmap_weight(cpuset);
            if (weight == 0) {
                continue;
            }
            /* Give to root a chunk proportional to its weight.
             * If previous chunks got rounded-up, we may get a bit less. */
            int chunk = (((givenweight + weight) * n + tot_weight - 1) / tot_weight)
                        - ((givenweight * n + tot_weight - 1) / tot_weight);
            if (root.arity() == 0 || chunk <= 1 || root.depth() >= until) {
                /* We can't split any more, put everything there.  */
                if (chunk != 0) {
                    /* Fill cpusets with ours */
                    int j;
                    for (j = 0; j < chunk; j++) {
                        cpusetp.put(cpusetp.position() + j, hwloc_bitmap_dup(cpuset));
                    }
                } else {
                    /* We got no chunk, just merge our cpuset to a previous one
                     * (the first chunk cannot be empty)
                     * so that this root doesn't get ignored.
                     */
                    hwloc_bitmap_or(cpusetp.get(cpusetp.position() - 1), cpusetp.get(cpusetp.position() - 1), cpuset);
                }
            } else {
                /* Still more to distribute, recurse into children */
                hwloc_distrib(topology, root.children(), root.arity(), cpusetp, chunk, until, flags);
            }
            cpusetp.position(cpusetp.position() + chunk);
            given += chunk;
            givenweight += weight;
        }

        return 0;
    }

    public static int hwloc_cpuset_to_nodeset(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long _cpuset, @NativeType("hwloc_nodeset_t") long nodeset) {
        int depth = hwloc_get_type_depth(topology, HWLOC_OBJ_NUMANODE);

        hwloc_bitmap_zero(nodeset);

        hwloc_obj obj = null;
        while ((obj = hwloc_get_next_obj_covering_cpuset_by_depth(topology, _cpuset, depth, obj)) != null) {
            if (hwloc_bitmap_set(nodeset, obj.os_index()) < 0) {
                return -1;
            }
        }
        return 0;
    }

    public static int hwloc_cpuset_from_nodeset(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_const_cpuset_t") long _cpuset, @NativeType("hwloc_nodeset_t") long nodeset) {
        int depth = hwloc_get_type_depth(topology, HWLOC_OBJ_NUMANODE);

        hwloc_bitmap_zero(_cpuset);

        hwloc_obj obj = null;
        while ((obj = hwloc_get_next_obj_by_depth(topology, depth, obj)) != null) {
            if (hwloc_bitmap_isset(nodeset, obj.os_index()))
                /* no need to check obj->cpuset because objects in levels always have a cpuset */ {
                if (hwloc_bitmap_or(_cpuset, _cpuset, obj.cpuset()) < 0) {
                    return -1;
                }
            }
        }
        return 0;
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_non_io_ancestor_obj(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_t") hwloc_obj ioobj) {
        hwloc_obj obj = ioobj;
        while (obj != null && obj.cpuset() == NULL) {
            obj = obj.parent();
        }
        return obj;
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_next_pcidev(@NativeType("hwloc_topology_t") long topology, @Nullable @NativeType("hwloc_obj_t") hwloc_obj prev) {
        return hwloc_get_next_obj_by_type(topology, HWLOC_OBJ_PCI_DEVICE, prev);
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_pcidev_by_busid(@NativeType("hwloc_topology_t") long topology, @NativeType("unsigned") int domain, @NativeType("unsigned") int bus, @NativeType("unsigned") int dev, @NativeType("unsigned") int func) {
        hwloc_obj obj = null;
        while ((obj = hwloc_get_next_pcidev(topology, obj)) != null) {
            hwloc_pcidev_attr_s pcidev = obj.attr().pcidev();
            if (pcidev.domain() == domain
                && pcidev.bus() == bus
                && pcidev.dev() == dev
                && pcidev.func() == func) {
                return obj;
            }
        }
        return null;
    }

    private static final Pattern BUSID_PATTERN = Pattern.compile("^(?:(\\p{XDigit}+):)?(\\p{XDigit}+):(\\p{XDigit}+)\\.(\\p{XDigit}+)$");

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_pcidev_by_busidstring(@NativeType("hwloc_topology_t") long topology, @NativeType("char const *") CharSequence busid) {
        Matcher m = BUSID_PATTERN.matcher(busid);
        if (!m.find()) {
            return null;
        }

        String domainGroup = m.group(1);

        int domain = domainGroup == null ? 0 /* default */ : Integer.parseInt(domainGroup, 16);
        int bus    = Integer.parseInt(m.group(2), 16);
        int dev    = Integer.parseInt(m.group(3), 16);
        int func   = Integer.parseInt(m.group(4), 16);

        return hwloc_get_pcidev_by_busid(topology, domain, bus, dev, func);
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_next_osdev(@NativeType("hwloc_topology_t") long topology, @Nullable @NativeType("hwloc_obj_t") hwloc_obj prev) {
        return hwloc_get_next_obj_by_type(topology, HWLOC_OBJ_OS_DEVICE, prev);
    }

    @Nullable
    public static @NativeType("hwloc_obj_t") hwloc_obj hwloc_get_next_bridge(@NativeType("hwloc_topology_t") long topology, @Nullable @NativeType("hwloc_obj_t") hwloc_obj prev) {
        return hwloc_get_next_obj_by_type(topology, HWLOC_OBJ_BRIDGE, prev);
    }

    public static @NativeType("int") boolean hwloc_bridge_covers_pcibus(@NativeType("hwloc_obj_t") hwloc_obj bridge, @NativeType("unsigned") int domain, @NativeType("unsigned") int bus) {
        if (bridge.type() != HWLOC_OBJ_BRIDGE) {
            return false;
        }

        hwloc_bridge_attr_s attr = bridge.attr().bridge();
        return attr.downstream_type() == HWLOC_OBJ_BRIDGE_PCI
               && attr.downstream_pci_domain() == domain
               && attr.downstream_pci_secondary_bus() <= bus
               && attr.downstream_pci_secondary_bus() >= bus;
    }

    public static int hwloc_distances_obj_index(@NativeType("struct hwloc_distances_s *") hwloc_distances_s distances, @NativeType("hwloc_obj_t") hwloc_obj obj) {
        PointerBuffer objs = distances.objs();
        for (int i = 0; i < objs.remaining(); i++) {
            if (objs.get(i) == obj.address()) {
                return i;
            }
        }
        return -1;
    }

    public static int hwloc_distances_obj_pair_values(@NativeType("struct hwloc_distances_s *") hwloc_distances_s distances, @NativeType("hwloc_obj_t") hwloc_obj obj1, @NativeType("hwloc_obj_t") hwloc_obj obj2, LongBuffer value1to2, LongBuffer value2to1) {
        int i1 = hwloc_distances_obj_index(distances, obj1);
        int i2 = hwloc_distances_obj_index(distances, obj2);
        if (i1 < 0 || i2 < 0) {
            return -1;
        }
        LongBuffer values = distances.values();
        value1to2.put(value1to2.position(), values.get(i1 * distances.nbobjs() + i2));
        value2to1.put(value2to1.position(), values.get(i2 * distances.nbobjs() + i1));
        return 0;
    }

    public static int hwloc_distances_remove_by_type(@NativeType("hwloc_topology_t") long topology, @NativeType("hwloc_obj_type_t") int type) {
        int depth = hwloc_get_type_depth(topology, type);
        if (depth == HWLOC_TYPE_DEPTH_UNKNOWN || depth == HWLOC_TYPE_DEPTH_MULTIPLE) {
            return 0;
        }
        return hwloc_distances_remove_by_depth(topology, depth);
    }

}