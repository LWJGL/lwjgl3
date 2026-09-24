/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opencl.templates

import org.lwjgl.generator.*
import opencl.*

val CL30 = "CL30".nativeClassCL("CL30") {
    extends = CL22
    ints(
        "VERSION_3_0".."1"
    )

    ints(
        "PLATFORM_NUMERIC_VERSION"..0x0906
    )

    ints(
        "PLATFORM_EXTENSIONS_WITH_VERSION"..0x0907
    )

    ints(
        "DEVICE_NUMERIC_VERSION"..0x105E
    )

    ints(
        "DEVICE_EXTENSIONS_WITH_VERSION"..0x1060
    )

    ints(
        "DEVICE_ILS_WITH_VERSION"..0x1061
    )

    ints(
        "DEVICE_BUILT_IN_KERNELS_WITH_VERSION"..0x1062
    )

    ints(
        "DEVICE_ATOMIC_MEMORY_CAPABILITIES"..0x1063
    )

    ints(
        "DEVICE_ATOMIC_FENCE_CAPABILITIES"..0x1064
    )

    ints(
        "DEVICE_NON_UNIFORM_WORK_GROUP_SUPPORT"..0x1065
    )

    ints(
        "DEVICE_OPENCL_C_ALL_VERSIONS"..0x1066
    )

    ints(
        "DEVICE_PREFERRED_WORK_GROUP_SIZE_MULTIPLE"..0x1067
    )

    ints(
        "DEVICE_WORK_GROUP_COLLECTIVE_FUNCTIONS_SUPPORT"..0x1068
    )

    ints(
        "DEVICE_GENERIC_ADDRESS_SPACE_SUPPORT"..0x1069
    )

    ints(
        "DEVICE_OPENCL_C_FEATURES"..0x106F
    )

    ints(
        "DEVICE_DEVICE_ENQUEUE_CAPABILITIES"..0x1070
    )

    ints(
        "DEVICE_PIPE_SUPPORT"..0x1071
    )

    ints(
        "DEVICE_LATEST_CONFORMANCE_VERSION_PASSED"..0x1072
    )

    ints(
        "QUEUE_PROPERTIES_ARRAY"..0x1098
    )

    ints(
        "MEM_PROPERTIES"..0x110A
    )

    ints(
        "PIPE_PROPERTIES"..0x1122
    )

    ints(
        "SAMPLER_PROPERTIES"..0x1158
    )

    ints(
        "COMMAND_SVM_MIGRATE_MEM"..0x120E
    )

    longs(
        "DEVICE_ATOMIC_ORDER_RELAXED".."(1L << 0)",
        "DEVICE_ATOMIC_ORDER_ACQ_REL".."(1L << 1)",
        "DEVICE_ATOMIC_ORDER_SEQ_CST".."(1L << 2)",
        "DEVICE_ATOMIC_SCOPE_WORK_ITEM".."(1L << 3)",
        "DEVICE_ATOMIC_SCOPE_WORK_GROUP".."(1L << 4)",
        "DEVICE_ATOMIC_SCOPE_DEVICE".."(1L << 5)",
        "DEVICE_ATOMIC_SCOPE_ALL_DEVICES".."(1L << 6)"
    )

    longs(
        "DEVICE_QUEUE_SUPPORTED".."(1L << 0)",
        "DEVICE_QUEUE_REPLACEABLE_DEFAULT".."(1L << 1)"
    )

    ints(
        "VERSION_MAJOR_BITS".."10",
        "VERSION_MINOR_BITS".."10",
        "VERSION_PATCH_BITS".."12",

        "VERSION_MAJOR_MASK".."((1 << CL_VERSION_MAJOR_BITS) - 1)",
        "VERSION_MINOR_MASK".."((1 << CL_VERSION_MINOR_BITS) - 1)",
        "VERSION_PATCH_MASK".."((1 << CL_VERSION_PATCH_BITS) - 1)",
    )

    macro(expression = "version >>> (CL_VERSION_MINOR_BITS + CL_VERSION_PATCH_BITS)")..uint32_t(
        "CL_VERSION_MAJOR",

        uint32_t("version"),

        noPrefix = true
    )

    macro(expression = "(version >>> CL_VERSION_PATCH_BITS) & CL_VERSION_MINOR_MASK")..uint32_t(
        "CL_VERSION_MINOR",

        uint32_t("version"),

        noPrefix = true
    )

    macro(expression = "version & CL_VERSION_PATCH_MASK")..uint32_t(
        "CL_VERSION_PATCH",

        uint32_t("version"),

        noPrefix = true
    )

    macro(expression = """((major & CL_VERSION_MAJOR_MASK) << (CL_VERSION_MINOR_BITS + CL_VERSION_PATCH_BITS)) |
               ((minor & CL_VERSION_MINOR_MASK) << CL_VERSION_PATCH_BITS) |
               (patch & CL_VERSION_PATCH_MASK)""")..uint32_t(
        "CL_MAKE_VERSION",

        uint32_t("major"),
        uint32_t("minor"),
        uint32_t("patch"),

        noPrefix = true
    )

    cl_int(
        "SetContextDestructorCallback",

        cl_context("context"),
        cl_context_destructor_callback("pfn_notify"),
        nullable..opaque_p("user_data")
    )

    cl_mem(
        "CreateBufferWithProperties",

        cl_context("context"),
        nullable..NullTerminated..cl_mem_properties.const.p("properties"),
        cl_mem_flags("flags"),
        AutoSize("host_ptr")..size_t("size"),
        MultiType(
            PointerMapping.DATA_SHORT,
            PointerMapping.DATA_INT,
            PointerMapping.DATA_FLOAT,
            PointerMapping.DATA_DOUBLE
        )..optional..void.p("host_ptr"),
        ERROR_RET
    )

    cl_mem(
        "CreateImageWithProperties",

        cl_context("context"),
        nullable..NullTerminated..cl_mem_properties.const.p("properties"),
        cl_mem_flags("flags"),
        cl_image_format.const.p("image_format"),
        cl_image_desc.const.p("image_desc"),
        MultiType(
            PointerMapping.DATA_SHORT,
            PointerMapping.DATA_INT,
            PointerMapping.DATA_FLOAT
        )..Unsafe..nullable..void.p("host_ptr"),
        ERROR_RET
    )
}
