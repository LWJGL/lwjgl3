/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package bgfx.templates

import bgfx.*
import org.lwjgl.generator.*

val BGFX = "BGFX".nativeClass(Module.BGFX, prefix = "BGFX", prefixMethod = "bgfx_", binding = BGFX_BINDING) {
    ints(
        "API_VERSION".."178"
    )

    shorts(
        "INVALID_HANDLE"..0xFFFF.s
    )

    longs(
        "STATE_WRITE_R"..0x0000000000000001L,
        "STATE_WRITE_G"..0x0000000000000002L,
        "STATE_WRITE_B"..0x0000000000000004L,
        "STATE_WRITE_A"..0x0000000000000008L,
        "STATE_WRITE_Z"..0x0000004000000000L,
        "STATE_WRITE_RGB".."BGFX_STATE_WRITE_R | BGFX_STATE_WRITE_G | BGFX_STATE_WRITE_B",
        "STATE_WRITE_MASK".."BGFX_STATE_WRITE_RGB | BGFX_STATE_WRITE_A | BGFX_STATE_WRITE_Z",

        "STATE_DEPTH_TEST_LESS"..0x0000000000000010L,
        "STATE_DEPTH_TEST_LEQUAL"..0x0000000000000020L,
        "STATE_DEPTH_TEST_EQUAL"..0x0000000000000030L,
        "STATE_DEPTH_TEST_GEQUAL"..0x0000000000000040L,
        "STATE_DEPTH_TEST_GREATER"..0x0000000000000050L,
        "STATE_DEPTH_TEST_NOTEQUAL"..0x0000000000000060L,
        "STATE_DEPTH_TEST_NEVER"..0x0000000000000070L,
        "STATE_DEPTH_TEST_ALWAYS"..0x0000000000000080L,

        "STATE_BLEND_ZERO"..0x0000000000001000L,
        "STATE_BLEND_ONE"..0x0000000000002000L,
        "STATE_BLEND_SRC_COLOR"..0x0000000000003000L,
        "STATE_BLEND_INV_SRC_COLOR"..0x0000000000004000L,
        "STATE_BLEND_SRC_ALPHA"..0x0000000000005000L,
        "STATE_BLEND_INV_SRC_ALPHA"..0x0000000000006000L,
        "STATE_BLEND_DST_ALPHA"..0x0000000000007000L,
        "STATE_BLEND_INV_DST_ALPHA"..0x0000000000008000L,
        "STATE_BLEND_DST_COLOR"..0x0000000000009000L,
        "STATE_BLEND_INV_DST_COLOR"..0x000000000000a000L,
        "STATE_BLEND_SRC_ALPHA_SAT"..0x000000000000b000L,
        "STATE_BLEND_FACTOR"..0x000000000000c000L,
        "STATE_BLEND_INV_FACTOR"..0x000000000000d000L,

        "STATE_BLEND_EQUATION_ADD"..0x0000000000000000L,
        "STATE_BLEND_EQUATION_SUB"..0x0000000010000000L,
        "STATE_BLEND_EQUATION_REVSUB"..0x0000000020000000L,
        "STATE_BLEND_EQUATION_MIN"..0x0000000030000000L,
        "STATE_BLEND_EQUATION_MAX"..0x0000000040000000L,

        "STATE_CULL_CW"..0x0000001000000000L,
        "STATE_CULL_CCW"..0x0000002000000000L,

        "STATE_PT_TRISTRIP"..0x0001000000000000L,
        "STATE_PT_LINES"..0x0002000000000000L,
        "STATE_PT_LINESTRIP"..0x0003000000000000L,
        "STATE_PT_POINTS"..0x0004000000000000L,

        "STATE_MSAA"..0x0100000000000000L,
        "STATE_LINEAA"..0x0200000000000000L,
        "STATE_CONSERVATIVE_RASTER"..0x0400000000000000L,

        "STATE_NONE"..0x0000000000000000L,

        "STATE_FRONT_CCW"..0x0000008000000000L,

        "STATE_BLEND_INDEPENDENT"..0x0000000400000000L,
        "STATE_BLEND_ALPHA_TO_COVERAGE"..0x0000000800000000L,

        "STATE_DEFAULT".."""(0L
        | BGFX_STATE_WRITE_RGB
        | BGFX_STATE_WRITE_A
        | BGFX_STATE_WRITE_Z
        | BGFX_STATE_DEPTH_TEST_LESS
        | BGFX_STATE_CULL_CW
        | BGFX_STATE_MSAA)
        """
    )

    longs(
        "STATE_DEPTH_TEST_MASK"..0x00000000000000f0L,
        "STATE_BLEND_MASK"..0x000000000ffff000L,
        "STATE_BLEND_EQUATION_MASK"..0x00000003f0000000L,
        "STATE_CULL_MASK"..0x0000003000000000L,
        "STATE_ALPHA_REF_MASK"..0x0000ff0000000000L,
        "STATE_PT_MASK"..0x0007000000000000L,
        "STATE_POINT_SIZE_MASK"..0x00f0000000000000L,
        "STATE_RESERVED_MASK".."0xe000000000000000L",
        "STATE_MASK".."0xffffffffffffffffL"
    )

    ints(
        "STATE_DEPTH_TEST_SHIFT".."4",
        "STATE_BLEND_SHIFT".."12",
        "STATE_BLEND_EQUATION_SHIFT".."28",
        "STATE_CULL_SHIFT".."36",
        "STATE_ALPHA_REF_SHIFT".."40",
        "STATE_PT_SHIFT".."48",
        "STATE_POINT_SIZE_SHIFT".."52",
        "STATE_RESERVED_SHIFT".."61"
    )

    ints(
        "STENCIL_TEST_LESS"..0x00010000,
        "STENCIL_TEST_LEQUAL"..0x00020000,
        "STENCIL_TEST_EQUAL"..0x00030000,
        "STENCIL_TEST_GEQUAL"..0x00040000,
        "STENCIL_TEST_GREATER"..0x00050000,
        "STENCIL_TEST_NOTEQUAL"..0x00060000,
        "STENCIL_TEST_NEVER"..0x00070000,
        "STENCIL_TEST_ALWAYS"..0x00080000,

        "STENCIL_OP_FAIL_S_ZERO"..0x00000000,
        "STENCIL_OP_FAIL_S_KEEP"..0x00100000,
        "STENCIL_OP_FAIL_S_REPLACE"..0x00200000,
        "STENCIL_OP_FAIL_S_INCR"..0x00300000,
        "STENCIL_OP_FAIL_S_INCRSAT"..0x00400000,
        "STENCIL_OP_FAIL_S_DECR"..0x00500000,
        "STENCIL_OP_FAIL_S_DECRSAT"..0x00600000,
        "STENCIL_OP_FAIL_S_INVERT"..0x00700000,

        "STENCIL_OP_FAIL_Z_ZERO"..0x00000000,
        "STENCIL_OP_FAIL_Z_KEEP"..0x01000000,
        "STENCIL_OP_FAIL_Z_REPLACE"..0x02000000,
        "STENCIL_OP_FAIL_Z_INCR"..0x03000000,
        "STENCIL_OP_FAIL_Z_INCRSAT"..0x04000000,
        "STENCIL_OP_FAIL_Z_DECR"..0x05000000,
        "STENCIL_OP_FAIL_Z_DECRSAT"..0x06000000,
        "STENCIL_OP_FAIL_Z_INVERT"..0x07000000,

        "STENCIL_OP_PASS_Z_ZERO"..0x00000000,
        "STENCIL_OP_PASS_Z_KEEP"..0x10000000,
        "STENCIL_OP_PASS_Z_REPLACE"..0x20000000,
        "STENCIL_OP_PASS_Z_INCR"..0x30000000,
        "STENCIL_OP_PASS_Z_INCRSAT"..0x40000000,
        "STENCIL_OP_PASS_Z_DECR"..0x50000000,
        "STENCIL_OP_PASS_Z_DECRSAT"..0x60000000,
        "STENCIL_OP_PASS_Z_INVERT"..0x70000000,

        "STENCIL_NONE"..0x0000ff00
    )

    ints(
        "STENCIL_FUNC_REF_SHIFT".."0",
        "STENCIL_FUNC_REF_MASK"..0x000000ff,
        "STENCIL_FUNC_RMASK_SHIFT".."8",
        "STENCIL_FUNC_RMASK_MASK"..0x0000ff00,

        "STENCIL_TEST_SHIFT".."16",
        "STENCIL_TEST_MASK"..0x000f0000,

        "STENCIL_OP_FAIL_S_SHIFT".."20",
        "STENCIL_OP_FAIL_S_MASK"..0x00f00000,

        "STENCIL_OP_FAIL_Z_SHIFT".."24",
        "STENCIL_OP_FAIL_Z_MASK"..0x0f000000,

        "STENCIL_OP_PASS_Z_SHIFT".."28",
        "STENCIL_OP_PASS_Z_MASK".."0xf0000000",

        "STENCIL_MASK".."0xffffffff"
    )

    ints(
        "CLEAR_NONE"..0x0000,
        "CLEAR_COLOR"..0x0001,
        "CLEAR_DEPTH"..0x0002,
        "CLEAR_STENCIL"..0x0004,
        "CLEAR_DISCARD_COLOR_0"..0x0008,
        "CLEAR_DISCARD_COLOR_1"..0x0010,
        "CLEAR_DISCARD_COLOR_2"..0x0020,
        "CLEAR_DISCARD_COLOR_3"..0x0040,
        "CLEAR_DISCARD_COLOR_4"..0x0080,
        "CLEAR_DISCARD_COLOR_5"..0x0100,
        "CLEAR_DISCARD_COLOR_6"..0x0200,
        "CLEAR_DISCARD_COLOR_7"..0x0400,
        "CLEAR_DISCARD_DEPTH"..0x0800,
        "CLEAR_DISCARD_STENCIL"..0x1000,

        "CLEAR_DISCARD_COLOR_MASK".."""(0
        | BGFX_CLEAR_DISCARD_COLOR_0
        | BGFX_CLEAR_DISCARD_COLOR_1
        | BGFX_CLEAR_DISCARD_COLOR_2
        | BGFX_CLEAR_DISCARD_COLOR_3
        | BGFX_CLEAR_DISCARD_COLOR_4
        | BGFX_CLEAR_DISCARD_COLOR_5
        | BGFX_CLEAR_DISCARD_COLOR_6
        | BGFX_CLEAR_DISCARD_COLOR_7)
        """,

        "CLEAR_DISCARD_MASK".."""(0
        | BGFX_CLEAR_DISCARD_COLOR_MASK
        | BGFX_CLEAR_DISCARD_DEPTH
        | BGFX_CLEAR_DISCARD_STENCIL)
        """
    )

    bytes(
        "DISCARD_NONE"..0x00.b,
        "DISCARD_BINDINGS"..0x01.b,
        "DISCARD_INDEX_BUFFER"..0x02.b,
        "DISCARD_INSTANCE_DATA"..0x04.b,
        "DISCARD_STATE"..0x08.b,
        "DISCARD_TRANSFORM"..0x10.b,
        "DISCARD_VERTEX_STREAMS"..0x20.b,
        "DISCARD_ALL"..0xff.b
    )

    ints(
        "DEBUG_NONE"..0x00000000,
        "DEBUG_WIREFRAME"..0x00000001,
        "DEBUG_IFH"..0x00000002,
        "DEBUG_STATS"..0x00000004,
        "DEBUG_TEXT"..0x00000008,
        "DEBUG_PROFILER"..0x00000010
    )

    ints(
        "DIAGNOSTIC_NONE"..0x00000000,
        "DIAGNOSTIC_VERBOSE"..0x00000001,
        "DIAGNOSTIC_GPU_VALIDATION"..0x00000002,
        "DIAGNOSTIC_SYNC_VALIDATION"..0x00000004,
        "DIAGNOSTIC_SERIALIZE"..0x00000008,
        "DIAGNOSTIC_DRAW_VALIDATION"..0x00000010
    )

    ints(
        "BUFFER_NONE"..0x0000,
        "BUFFER_COMPUTE_READ"..0x0100,
        "BUFFER_COMPUTE_WRITE"..0x0200,
        "BUFFER_DRAW_INDIRECT"..0x0400,
        "BUFFER_ALLOW_RESIZE"..0x0800,
        "BUFFER_INDEX32"..0x1000,

        "BUFFER_COMPUTE_READ_WRITE".."""(0
        | BGFX_BUFFER_COMPUTE_READ
        | BGFX_BUFFER_COMPUTE_WRITE)
        """
    )

    longs(
        "TEXTURE_NONE"..0x0000000000000000L,
        "TEXTURE_MSAA_SAMPLE"..0x0000000800000000L,
        "TEXTURE_RT"..0x0000001000000000L,
        "TEXTURE_RT_MSAA_X2"..0x0000002000000000L,
        "TEXTURE_RT_MSAA_X4"..0x0000003000000000L,
        "TEXTURE_RT_MSAA_X8"..0x0000004000000000L,
        "TEXTURE_RT_MSAA_X16"..0x0000005000000000L,
        "TEXTURE_RT_WRITE_ONLY"..0x0000008000000000L,
        "TEXTURE_COMPUTE_WRITE"..0x0000100000000000L,
        "TEXTURE_SRGB"..0x0000200000000000L,
        "TEXTURE_BLIT_DST"..0x0000400000000000L,
        "TEXTURE_READ_BACK"..0x0000800000000000L,
        "TEXTURE_RT_TRANSIENT"..0x0000010000000000L,
        "TEXTURE_EXTERNAL_SHARED"..0x0001000000000000L,
        "TEXTURE_SRGB_MUTABLE"..0x0040000000000000L
    )

    ints(
        "TEXTURE_RT_MSAA_SHIFT".."36",
        "TEXTURE_RT_SHIFT".."36",
        "TEXTURE_MIP_COUNT_SHIFT".."49"
    )

    longs(
        "TEXTURE_RT_MSAA_MASK"..0x0000007000000000L,
        "TEXTURE_RT_MASK"..0x000000f000000000L,
        "TEXTURE_MIP_COUNT_MASK"..0x003e000000000000L
    )

    ints(
        "SAMPLER_NONE"..0x00000000,

        "SAMPLER_U_MIRROR"..0x00000001,
        "SAMPLER_U_CLAMP"..0x00000002,
        "SAMPLER_U_BORDER"..0x00000003,

        "SAMPLER_V_MIRROR"..0x00000004,
        "SAMPLER_V_CLAMP"..0x00000008,
        "SAMPLER_V_BORDER"..0x0000000c,

        "SAMPLER_W_MIRROR"..0x00000010,
        "SAMPLER_W_CLAMP"..0x00000020,
        "SAMPLER_W_BORDER"..0x00000030,

        "SAMPLER_UVW_MIRROR".."(0 | BGFX_SAMPLER_U_MIRROR | BGFX_SAMPLER_V_MIRROR | BGFX_SAMPLER_W_MIRROR)",
        "SAMPLER_UVW_CLAMP".."(0 | BGFX_SAMPLER_U_CLAMP | BGFX_SAMPLER_V_CLAMP | BGFX_SAMPLER_W_CLAMP)",
        "SAMPLER_UVW_BORDER".."(0 | BGFX_SAMPLER_U_BORDER | BGFX_SAMPLER_V_BORDER | BGFX_SAMPLER_W_BORDER)",

        "SAMPLER_MIN_POINT"..0x00000040,
        "SAMPLER_MIN_ANISOTROPIC"..0x00000080,

        "SAMPLER_MAG_POINT"..0x00000100,
        "SAMPLER_MAG_ANISOTROPIC"..0x00000200,

        "SAMPLER_MIP_POINT"..0x00000400,

        "SAMPLER_POINT".."(0 | BGFX_SAMPLER_MIN_POINT | BGFX_SAMPLER_MAG_POINT | BGFX_SAMPLER_MIP_POINT)",

        "SAMPLER_COMPARE_LESS"..0x00010000,
        "SAMPLER_COMPARE_LEQUAL"..0x00020000,
        "SAMPLER_COMPARE_EQUAL"..0x00030000,
        "SAMPLER_COMPARE_GEQUAL"..0x00040000,
        "SAMPLER_COMPARE_GREATER"..0x00050000,
        "SAMPLER_COMPARE_NOTEQUAL"..0x00060000,
        "SAMPLER_COMPARE_NEVER"..0x00070000,
        "SAMPLER_COMPARE_ALWAYS"..0x00080000,

        "SAMPLER_SAMPLE_STENCIL"..0x00100000,
        "SAMPLER_SRGB"..0x00200000
    )

    ints(
        "SAMPLER_U_SHIFT".."0",
        "SAMPLER_U_MASK"..0x00000003,

        "SAMPLER_V_SHIFT".."2",
        "SAMPLER_V_MASK"..0x0000000c,

        "SAMPLER_W_SHIFT".."4",
        "SAMPLER_W_MASK"..0x00000030,

        "SAMPLER_MIN_SHIFT".."6",
        "SAMPLER_MIN_MASK"..0x000000c0,

        "SAMPLER_MAG_SHIFT".."8",
        "SAMPLER_MAG_MASK"..0x00000300,

        "SAMPLER_MIP_SHIFT".."10",
        "SAMPLER_MIP_MASK"..0x00000400,

        "SAMPLER_COMPARE_SHIFT".."16",
        "SAMPLER_COMPARE_MASK"..0x000f0000,

        "SAMPLER_BORDER_COLOR_SHIFT".."24",
        "SAMPLER_BORDER_COLOR_MASK"..0x0f000000,

        "SAMPLER_RESERVED_SHIFT".."28",
        "SAMPLER_RESERVED_MASK".."0xF0000000",

        "SAMPLER_SAMPLER_BITS_MASK".."""(0
        | BGFX_SAMPLER_U_MASK
        | BGFX_SAMPLER_V_MASK
        | BGFX_SAMPLER_W_MASK
        | BGFX_SAMPLER_MIN_MASK
        | BGFX_SAMPLER_MAG_MASK
        | BGFX_SAMPLER_MIP_MASK
        | BGFX_SAMPLER_COMPARE_MASK)
        """
    )

    ints(
        "RESET_NONE"..0x00000000,
        "RESET_FULLSCREEN"..0x00000001,
        "RESET_FULLSCREEN_SHIFT".."0",
        "RESET_FULLSCREEN_MASK"..0x00000001,
        "RESET_MSAA_X2"..0x00000010,
        "RESET_MSAA_X4"..0x00000020,
        "RESET_MSAA_X8"..0x00000030,
        "RESET_MSAA_X16"..0x00000040,
        "RESET_MSAA_SHIFT".."4",
        "RESET_MSAA_MASK"..0x00000070,
        "RESET_VSYNC"..0x00000080,
        "RESET_MAXANISOTROPY"..0x00000100,
        "RESET_CAPTURE"..0x00000200,
        "RESET_LOW_LATENCY_ON"..0x00000400,
        "RESET_LOW_LATENCY_BOOST"..0x00000800,
        "RESET_LOW_LATENCY_SHIFT".."10",
        "RESET_LOW_LATENCY_MASK"..0x00000c00,
        "RESET_FLUSH_AFTER_RENDER"..0x00002000,
        "RESET_FLIP_AFTER_RENDER"..0x00004000,
        "RESET_SRGB_BACKBUFFER"..0x00008000,
        "RESET_HDR10"..0x00010000,
        "RESET_HIDPI"..0x00020000,
        "RESET_SUSPEND"..0x00080000,
        "RESET_TRANSPARENT_BACKBUFFER"..0x00100000
    )

    ints(
        "RESET_RESERVED_SHIFT".."31",
        "RESET_RESERVED_MASK".."0x80000000"
    )

    ints(
        "SWAP_CHAIN_NONE"..0x00000000,
        "SWAP_CHAIN_FULLSCREEN"..0x00000001,
        "SWAP_CHAIN_FULLSCREEN_SHIFT".."0",
        "SWAP_CHAIN_FULLSCREEN_MASK"..0x00000001,
        "SWAP_CHAIN_MSAA_X2"..0x00000010,
        "SWAP_CHAIN_MSAA_X4"..0x00000020,
        "SWAP_CHAIN_MSAA_X8"..0x00000030,
        "SWAP_CHAIN_MSAA_X16"..0x00000040,
        "SWAP_CHAIN_MSAA_SHIFT".."4",
        "SWAP_CHAIN_MSAA_MASK"..0x00000070,
        "SWAP_CHAIN_SRGB_BACKBUFFER"..0x00008000,
        "SWAP_CHAIN_HDR10"..0x00010000,
        "SWAP_CHAIN_HIDPI"..0x00020000,
        "SWAP_CHAIN_TRANSPARENT_BACKBUFFER"..0x00100000
    )

    longs(
        "CAPS_BLEND_INDEPENDENT"..0x0000000000000001L,
        "CAPS_COMPUTE"..0x0000000000000002L,
        "CAPS_CONSERVATIVE_RASTER"..0x0000000000000004L,
        "CAPS_DRAW_INDIRECT"..0x0000000000000008L,
        "CAPS_DRAW_INDIRECT_COUNT"..0x0000000000000010L,
        "CAPS_FRAGMENT_ORDERING"..0x0000000000000020L,
        "CAPS_GRAPHICS_DEBUGGER"..0x0000000000000040L,
        "CAPS_HDR10"..0x0000000000000080L,
        "CAPS_IMAGE_RW"..0x0000000000000100L,
        "CAPS_INDEX32"..0x0000000000000200L,
        "CAPS_LOW_LATENCY"..0x0000000000000400L,
        "CAPS_PRIMITIVE_ID"..0x0000000000000800L,
        "CAPS_RENDERER_MULTITHREADED"..0x0000000000001000L,
        "CAPS_SHADER_F16"..0x0000000000002000L,
        "CAPS_SWAP_CHAIN"..0x0000000000004000L,
        "CAPS_TEXTURE_ALIASING"..0x0000000000008000L,
        "CAPS_TEXTURE_CUBE_ARRAY"..0x0000000000010000L,
        "CAPS_TEXTURE_DIRECT_ACCESS"..0x0000000000020000L,
        "CAPS_TEXTURE_EXTERNAL"..0x0000000000040000L,
        "CAPS_TEXTURE_EXTERNAL_SHARED"..0x0000000000080000L,
        "CAPS_TRANSPARENT_BACKBUFFER"..0x0000000000100000L,
        "CAPS_VARIABLE_RATE_SHADING"..0x0000000000200000L,
        "CAPS_VERTEX_ATTRIB_UINT10"..0x0000000000400000L,
        "CAPS_VIDEO_DECODE"..0x0000000000800000L,
        "CAPS_VIEWPORT_LAYER_ARRAY"..0x0000000001000000L
    )

    ints(
        "CAPS_FORMAT_TEXTURE_NONE"..0x00000000,
        "CAPS_FORMAT_TEXTURE_2D"..0x00000001,
        "CAPS_FORMAT_TEXTURE_2D_SRGB"..0x00000002,
        "CAPS_FORMAT_TEXTURE_2D_EMULATED"..0x00000004,
        "CAPS_FORMAT_TEXTURE_3D"..0x00000008,
        "CAPS_FORMAT_TEXTURE_3D_SRGB"..0x00000010,
        "CAPS_FORMAT_TEXTURE_3D_EMULATED"..0x00000020,
        "CAPS_FORMAT_TEXTURE_CUBE"..0x00000040,
        "CAPS_FORMAT_TEXTURE_CUBE_SRGB"..0x00000080,
        "CAPS_FORMAT_TEXTURE_CUBE_EMULATED"..0x00000100,
        "CAPS_FORMAT_TEXTURE_VERTEX"..0x00000200,
        "CAPS_FORMAT_TEXTURE_IMAGE_READ"..0x00000400,
        "CAPS_FORMAT_TEXTURE_IMAGE_WRITE"..0x00000800,
        "CAPS_FORMAT_TEXTURE_FRAMEBUFFER"..0x00001000,
        "CAPS_FORMAT_TEXTURE_MSAA"..0x00002000,
        "CAPS_FORMAT_TEXTURE_MIP_AUTOGEN"..0x00004000,
        "CAPS_FORMAT_TEXTURE_BACKBUFFER"..0x00008000,
        "CAPS_FORMAT_TEXTURE_VIDEO_DECODE_DST"..0x00010000,
        "CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA_X2"..0x00020000,
        "CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA_X4"..0x00040000,
        "CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA_X8"..0x00080000,
        "CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA_X16"..0x00100000,

        "CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA".."""(0
        | BGFX_CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA_X2
        | BGFX_CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA_X4
        | BGFX_CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA_X8
        | BGFX_CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA_X16)
        """
    )

    ints(
        "CAPS_VIDEO_CODEC_NONE"..0x00000000,
        "CAPS_VIDEO_CODEC_BIT_8"..0x00000001,
        "CAPS_VIDEO_CODEC_BIT_10"..0x00000002,
        "CAPS_VIDEO_CODEC_BIT_12"..0x00000004,
        "CAPS_VIDEO_CODEC_CHROMA_420"..0x00000008,
        "CAPS_VIDEO_CODEC_CHROMA_422"..0x00000010,
        "CAPS_VIDEO_CODEC_CHROMA_444"..0x00000020
    )

    bytes(
        "VIDEO_DECODER_INIT_NONE"..0x00.b,
        "VIDEO_DECODER_INIT_RETAIN"..0x01.b
    )

    bytes(
        "VIDEO_DECODE_FRAME_NONE"..0x00.b,
        "VIDEO_DECODE_FRAME_SET"..0x01.b,
        "VIDEO_DECODE_FRAME_NO_BLIT"..0x02.b,
        "VIDEO_DECODE_FRAME_FINAL"..0x04.b,
        "VIDEO_DECODE_FRAME_LOOP"..0x08.b
    )

    bytes(
        "ATTACHMENT_NONE"..0x00.b,
        "ATTACHMENT_AUTO_GEN_MIPS"..0x01.b,
        "ATTACHMENT_READ_ONLY_DEPTH"..0x02.b,
        "ATTACHMENT_READ_ONLY_STENCIL"..0x04.b,
        "ATTACHMENT_SRGB"..0x08.b
    )

    shorts(
        "PCI_ID_NONE"..0x0000.s,
        "PCI_ID_SOFTWARE_RASTERIZER"..0x0001.s,
        "PCI_ID_AMD"..0x1002.s,
        "PCI_ID_APPLE"..0x106b.s,
        "PCI_ID_ARM"..0x13b5.s,
        "PCI_ID_GOOGLE"..0x1ae0.s,
        "PCI_ID_IMAGINATION"..0x1010.s,
        "PCI_ID_INTEL".."(short)0x8086",
        "PCI_ID_MICROSOFT"..0x1414.s,
        "PCI_ID_NVIDIA"..0x10de.s,
        "PCI_ID_QUALCOMM"..0x5143.s
    )

    bytes(
        "CUBE_MAP_POSITIVE_X"..0x00.b,
        "CUBE_MAP_NEGATIVE_X"..0x01.b,
        "CUBE_MAP_POSITIVE_Y"..0x02.b,
        "CUBE_MAP_NEGATIVE_Y"..0x03.b,
        "CUBE_MAP_POSITIVE_Z"..0x04.b,
        "CUBE_MAP_NEGATIVE_Z"..0x05.b
    )

    bytes(
        "FRAME_NONE"..0x00.b,
        "FRAME_DEBUG_CAPTURE"..0x01.b,
        "FRAME_DISCARD"..0x02.b,
        "FRAME_FLUSH"..0x04.b
    )

    bgfx_fatal_t.values(
        "FATAL_DEBUG_CHECK",
        "FATAL_INVALID_SHADER",
        "FATAL_UNABLE_TO_INITIALIZE",
        "FATAL_UNABLE_TO_CREATE_TEXTURE",
        "FATAL_DEVICE_LOST",

        "FATAL_COUNT"
    )

    bgfx_renderer_type_t.values(
        "RENDERER_TYPE_NOOP",
        "RENDERER_TYPE_AGC",
        "RENDERER_TYPE_DIRECT3D11",
        "RENDERER_TYPE_DIRECT3D12",
        "RENDERER_TYPE_GNM",
        "RENDERER_TYPE_METAL",
        "RENDERER_TYPE_NVN",
        "RENDERER_TYPE_OPENGLES",
        "RENDERER_TYPE_OPENGL",
        "RENDERER_TYPE_VULKAN",
        "RENDERER_TYPE_WEBGPU",

        "RENDERER_TYPE_COUNT"
    )

    bgfx_access_t.values(
        "ACCESS_READ",
        "ACCESS_WRITE",
        "ACCESS_READWRITE",

        "ACCESS_COUNT"
    )

    bgfx_attrib_t.values(
        "ATTRIB_POSITION",
        "ATTRIB_NORMAL",
        "ATTRIB_TANGENT",
        "ATTRIB_BITANGENT",
        "ATTRIB_COLOR0",
        "ATTRIB_COLOR1",
        "ATTRIB_COLOR2",
        "ATTRIB_COLOR3",
        "ATTRIB_INDICES",
        "ATTRIB_WEIGHT",
        "ATTRIB_TEXCOORD0",
        "ATTRIB_TEXCOORD1",
        "ATTRIB_TEXCOORD2",
        "ATTRIB_TEXCOORD3",
        "ATTRIB_TEXCOORD4",
        "ATTRIB_TEXCOORD5",
        "ATTRIB_TEXCOORD6",
        "ATTRIB_TEXCOORD7",
        "ATTRIB_TEXCOORD8",
        "ATTRIB_TEXCOORD9",
        "ATTRIB_TEXCOORD10",
        "ATTRIB_TEXCOORD11",
        "ATTRIB_TEXCOORD12",
        "ATTRIB_TEXCOORD13",
        "ATTRIB_TEXCOORD14",
        "ATTRIB_TEXCOORD15",

        "ATTRIB_COUNT"
    )

    bgfx_attrib_type_t.values(
        "ATTRIB_TYPE_INT8",
        "ATTRIB_TYPE_UINT8",
        "ATTRIB_TYPE_UINT10",
        "ATTRIB_TYPE_INT16",
        "ATTRIB_TYPE_UINT16",
        "ATTRIB_TYPE_HALF",
        "ATTRIB_TYPE_FLOAT",
        "ATTRIB_TYPE_INT32",
        "ATTRIB_TYPE_UINT32",

        "ATTRIB_TYPE_COUNT"
    )

    bgfx_texture_format_t.values(
        "TEXTURE_FORMAT_BC1",
        "TEXTURE_FORMAT_BC2",
        "TEXTURE_FORMAT_BC3",
        "TEXTURE_FORMAT_BC4",
        "TEXTURE_FORMAT_BC4S",
        "TEXTURE_FORMAT_BC5",
        "TEXTURE_FORMAT_BC5S",
        "TEXTURE_FORMAT_BC6H",
        "TEXTURE_FORMAT_BC6HU",
        "TEXTURE_FORMAT_BC7",
        "TEXTURE_FORMAT_ETC1",
        "TEXTURE_FORMAT_ETC2",
        "TEXTURE_FORMAT_ETC2A",
        "TEXTURE_FORMAT_ETC2A1",
        "TEXTURE_FORMAT_EACR11",
        "TEXTURE_FORMAT_EACR11S",
        "TEXTURE_FORMAT_EACRG11",
        "TEXTURE_FORMAT_EACRG11S",
        "TEXTURE_FORMAT_PTC12",
        "TEXTURE_FORMAT_PTC14",
        "TEXTURE_FORMAT_PTC12A",
        "TEXTURE_FORMAT_PTC14A",
        "TEXTURE_FORMAT_PTC22",
        "TEXTURE_FORMAT_PTC24",
        "TEXTURE_FORMAT_ATC",
        "TEXTURE_FORMAT_ATCE",
        "TEXTURE_FORMAT_ATCI",
        "TEXTURE_FORMAT_ASTC4x4",
        "TEXTURE_FORMAT_ASTC5X4",
        "TEXTURE_FORMAT_ASTC5x5",
        "TEXTURE_FORMAT_ASTC6X5",
        "TEXTURE_FORMAT_ASTC6x6",
        "TEXTURE_FORMAT_ASTC8x5",
        "TEXTURE_FORMAT_ASTC8x6",
        "TEXTURE_FORMAT_ASTC8X8",
        "TEXTURE_FORMAT_ASTC10x5",
        "TEXTURE_FORMAT_ASTC10X6",
        "TEXTURE_FORMAT_ASTC10X8",
        "TEXTURE_FORMAT_ASTC10X10",
        "TEXTURE_FORMAT_ASTC12X10",
        "TEXTURE_FORMAT_ASTC12X12",

        "TEXTURE_FORMAT_UNKNOWN",

        "TEXTURE_FORMAT_R1",
        "TEXTURE_FORMAT_A8",
        "TEXTURE_FORMAT_R8",
        "TEXTURE_FORMAT_R8I",
        "TEXTURE_FORMAT_R8U",
        "TEXTURE_FORMAT_R8S",
        "TEXTURE_FORMAT_R16",
        "TEXTURE_FORMAT_R16I",
        "TEXTURE_FORMAT_R16U",
        "TEXTURE_FORMAT_R16F",
        "TEXTURE_FORMAT_R16S",
        "TEXTURE_FORMAT_R32I",
        "TEXTURE_FORMAT_R32U",
        "TEXTURE_FORMAT_R32F",
        "TEXTURE_FORMAT_RG8",
        "TEXTURE_FORMAT_RG8I",
        "TEXTURE_FORMAT_RG8U",
        "TEXTURE_FORMAT_RG8S",
        "TEXTURE_FORMAT_RG16",
        "TEXTURE_FORMAT_RG16I",
        "TEXTURE_FORMAT_RG16U",
        "TEXTURE_FORMAT_RG16F",
        "TEXTURE_FORMAT_RG16S",
        "TEXTURE_FORMAT_RG32I",
        "TEXTURE_FORMAT_RG32U",
        "TEXTURE_FORMAT_RG32F",
        "TEXTURE_FORMAT_RGB8",
        "TEXTURE_FORMAT_RGB8I",
        "TEXTURE_FORMAT_RGB8U",
        "TEXTURE_FORMAT_RGB8S",
        "TEXTURE_FORMAT_RGB9E5F",
        "TEXTURE_FORMAT_BGRA8",
        "TEXTURE_FORMAT_RGBA8",
        "TEXTURE_FORMAT_RGBA8I",
        "TEXTURE_FORMAT_RGBA8U",
        "TEXTURE_FORMAT_RGBA8S",
        "TEXTURE_FORMAT_RGBA16",
        "TEXTURE_FORMAT_RGBA16I",
        "TEXTURE_FORMAT_RGBA16U",
        "TEXTURE_FORMAT_RGBA16F",
        "TEXTURE_FORMAT_RGBA16S",
        "TEXTURE_FORMAT_RGBA32I",
        "TEXTURE_FORMAT_RGBA32U",
        "TEXTURE_FORMAT_RGBA32F",
        "TEXTURE_FORMAT_B5G6R5",
        "TEXTURE_FORMAT_R5G6B5",
        "TEXTURE_FORMAT_BGRA4",
        "TEXTURE_FORMAT_RGBA4",
        "TEXTURE_FORMAT_BGR5A1",
        "TEXTURE_FORMAT_RGB5A1",
        "TEXTURE_FORMAT_RGB10A2",
        "TEXTURE_FORMAT_RGB10A2U",
        "TEXTURE_FORMAT_RG11B10F",

        "TEXTURE_FORMAT_UNKNOWN_DEPTH",

        "TEXTURE_FORMAT_D16",
        "TEXTURE_FORMAT_D24",
        "TEXTURE_FORMAT_D24S8",
        "TEXTURE_FORMAT_D32",
        "TEXTURE_FORMAT_D16F",
        "TEXTURE_FORMAT_D24F",
        "TEXTURE_FORMAT_D32F",
        "TEXTURE_FORMAT_D32FS8",
        "TEXTURE_FORMAT_D0S8",

        "TEXTURE_FORMAT_COUNT"
    )

    bgfx_uniform_type_t.values(
        "UNIFORM_TYPE_SAMPLER",
        "UNIFORM_TYPE_END",

        "UNIFORM_TYPE_VEC4",
        "UNIFORM_TYPE_MAT3",
        "UNIFORM_TYPE_MAT4",

        "UNIFORM_TYPE_COUNT"
    )

    bgfx_uniform_freq_t.values(
        "UNIFORM_FREQ_DRAW",
        "UNIFORM_FREQ_VIEW",
        "UNIFORM_FREQ_FRAME",

        "UNIFORM_FREQ_COUNT"
    )

    bgfx_color_space_t.values(
        "COLOR_SPACE_SRGB",
        "COLOR_SPACE_DISPLAYP3",
        "COLOR_SPACE_SCRGB",
        "COLOR_SPACE_BT2100PQ",
        "COLOR_SPACE_BT2100HLG",

        "COLOR_SPACE_COUNT"
    )

    bgfx_backbuffer_ratio_t.values(
        "BACKBUFFER_RATIO_EQUAL",
        "BACKBUFFER_RATIO_HALF",
        "BACKBUFFER_RATIO_QUARTER",
        "BACKBUFFER_RATIO_EIGHTH",
        "BACKBUFFER_RATIO_SIXTEENTH",
        "BACKBUFFER_RATIO_DOUBLE",

        "BACKBUFFER_RATIO_COUNT"
    )

    bgfx_occlusion_query_result_t.values(
        "OCCLUSION_QUERY_RESULT_INVISIBLE",
        "OCCLUSION_QUERY_RESULT_VISIBLE",
        "OCCLUSION_QUERY_RESULT_NORESULT",

        "OCCLUSION_QUERY_RESULT_COUNT"
    )

    bgfx_video_codec_t.values(
        "VIDEO_CODEC_H264",
        "VIDEO_CODEC_H265",
        "VIDEO_CODEC_AV1",
        "VIDEO_CODEC_VP9",

        "VIDEO_CODEC_COUNT"
    )

    "bgfx_topology_t".enum(
        "TOPOLOGY_TRI_LIST",
        "TOPOLOGY_TRI_STRIP",
        "TOPOLOGY_LINE_LIST",
        "TOPOLOGY_LINE_STRIP",
        "TOPOLOGY_POINT_LIST",

        "TOPOLOGY_COUNT"
    )

    bgfx_topology_convert_t.values(
        "TOPOLOGY_CONVERT_TRI_LIST_FLIP_WINDING",
        "TOPOLOGY_CONVERT_TRI_STRIP_FLIP_WINDING",
        "TOPOLOGY_CONVERT_TRI_LIST_TO_LINE_LIST",
        "TOPOLOGY_CONVERT_TRI_STRIP_TO_TRI_LIST",
        "TOPOLOGY_CONVERT_LINE_STRIP_TO_LINE_LIST",

        "TOPOLOGY_CONVERT_COUNT"
    )

    bgfx_topology_sort_t.values(
        "TOPOLOGY_SORT_DIRECTION_FRONT_TO_BACK_MIN",
        "TOPOLOGY_SORT_DIRECTION_FRONT_TO_BACK_AVG",
        "TOPOLOGY_SORT_DIRECTION_FRONT_TO_BACK_MAX",
        "TOPOLOGY_SORT_DIRECTION_BACK_TO_FRONT_MIN",
        "TOPOLOGY_SORT_DIRECTION_BACK_TO_FRONT_AVG",
        "TOPOLOGY_SORT_DIRECTION_BACK_TO_FRONT_MAX",
        "TOPOLOGY_SORT_DISTANCE_FRONT_TO_BACK_MIN",
        "TOPOLOGY_SORT_DISTANCE_FRONT_TO_BACK_AVG",
        "TOPOLOGY_SORT_DISTANCE_FRONT_TO_BACK_MAX",
        "TOPOLOGY_SORT_DISTANCE_BACK_TO_FRONT_MIN",
        "TOPOLOGY_SORT_DISTANCE_BACK_TO_FRONT_AVG",
        "TOPOLOGY_SORT_DISTANCE_BACK_TO_FRONT_MAX",

        "TOPOLOGY_SORT_COUNT"
    )

    bgfx_view_mode_t.values(
        "VIEW_MODE_DEFAULT",
        "VIEW_MODE_SEQUENTIAL",
        "VIEW_MODE_DEPTH_ASCENDING",
        "VIEW_MODE_DEPTH_DESCENDING",

        "VIEW_MODE_COUNT"
    )

    bgfx_view_stats_type_t.values(
        "VIEW_STATS_TYPE_BLIT",
        "VIEW_STATS_TYPE_COMPUTE",
        "VIEW_STATS_TYPE_DRAW",

        "VIEW_STATS_TYPE_COUNT"
    )

    "bgfx_memory_type_t".enum(
        "MEMORY_TYPE_TEXTURE",
        "MEMORY_TYPE_RENDERTARGET",
        "MEMORY_TYPE_BUFFER",
        "MEMORY_TYPE_UNIFORMBUFFER",
        "MEMORY_TYPE_STAGING",
        "MEMORY_TYPE_SWAPCHAIN",
        "MEMORY_TYPE_INTERNAL",

        "MEMORY_TYPE_COUNT"
    )

    bgfx_shading_rate_t.values(
        "SHADING_RATE_RATE_1X_1".."0",
        "SHADING_RATE_RATE_1X_2",
        "SHADING_RATE_RATE_2X_1",
        "SHADING_RATE_RATE_2X_2",
        "SHADING_RATE_RATE_2X_4",
        "SHADING_RATE_RATE_4X_2",
        "SHADING_RATE_RATE_4X_4",

        "SHADING_RATE_COUNT"
    )

    bgfx_native_window_handle_type_t.values(
        "NATIVE_WINDOW_HANDLE_TYPE_DEFAULT",
        "NATIVE_WINDOW_HANDLE_TYPE_WAYLAND",

        "NATIVE_WINDOW_HANDLE_TYPE_COUNT"
    )

    bgfx_buffer_handle_type_t.values(
        "BUFFER_HANDLE_TYPE_DYNAMIC_INDEX_BUFFER",
        "BUFFER_HANDLE_TYPE_DYNAMIC_VERTEX_BUFFER",
        "BUFFER_HANDLE_TYPE_INDEX_BUFFER",
        "BUFFER_HANDLE_TYPE_INDIRECT_BUFFER",
        "BUFFER_HANDLE_TYPE_VERTEX_BUFFER",

        "BUFFER_HANDLE_TYPE_COUNT"
    )

    // Invoke the native job passed to BGFXParallelForCallback.
    void(
        "job_fn",

        uint32_t("_begin"),
        uint32_t("_end"),
        nullable..opaque_p("_userData"),
        EXPLICIT_FUNCTION_ADDRESS
    )

    void(
        "texture_region_init",

        bgfx_texture_region_t.p("_this"),
        bgfx_texture_handle_t("_handle"),
        MapToInt..uint16_t("_x"),
        MapToInt..uint16_t("_y"),
        MapToInt..uint16_t("_width"),
        MapToInt..uint16_t("_height")
    )

    void(
        "buffer_region_init_texture",

        bgfx_buffer_region_t.p("_this"),
        bgfx_texture_region_t.const.p("_texture")
    )

    void(
        "buffer_region_init_buffer",

        bgfx_buffer_region_t.p("_this"),
        bgfx_buffer_handle_t("_handle"),
        uint32_t("_offset"),
        uint32_t("_size")
    )

    void(
        "attachment_init",

        bgfx_attachment_t.p("_this"),
        bgfx_texture_handle_t("_handle"),
        bgfx_access_t("_access"),
        MapToInt..uint16_t("_layer"),
        MapToInt..uint16_t("_numLayers"),
        MapToInt..uint16_t("_mip"),
        MapToInt..uint8_t("_flags")
    )

    bgfx_vertex_layout_t.p(
        "vertex_layout_begin",

        bgfx_vertex_layout_t.p("_this"),
        bgfx_renderer_type_t("_renderer")
    )

    bgfx_vertex_layout_t.p(
        "vertex_layout_add",

        bgfx_vertex_layout_t.p("_this"),
        bgfx_attrib_t("_attrib"),
        MapToInt..uint8_t("_num"),
        bgfx_attrib_type_t("_type"),
        bool("_normalized"),
        bool("_asInt")
    )

    void(
        "vertex_layout_decode",

        bgfx_vertex_layout_t.const.p("_this"),
        bgfx_attrib_t("_attrib"),
        Check(1)..uint8_t.p("_num"),
        Check(1)..bgfx_attrib_type_t.p("_type"),
        Check(1)..bool.p("_normalized"),
        Check(1)..bool.p("_asInt")
    )

    bool(
        "vertex_layout_has",

        bgfx_vertex_layout_t.const.p("_this"),
        bgfx_attrib_t("_attr")
    )

    bgfx_vertex_layout_t.p(
        "vertex_layout_skip",

        bgfx_vertex_layout_t.p("_this"),
        MapToInt..uint8_t("_num")
    )

    void(
        "vertex_layout_end",

        bgfx_vertex_layout_t.p("_this")
    )

    uint16_t(
        "vertex_layout_get_offset",

        bgfx_vertex_layout_t.const.p("_this"),
        bgfx_attrib_t("_attrib")
    )

    uint16_t(
        "vertex_layout_get_stride",

        bgfx_vertex_layout_t.const.p("_this")
    )

    uint32_t(
        "vertex_layout_get_size",

        bgfx_vertex_layout_t.const.p("_this"),
        uint32_t("_num")
    )

    void(
        "vertex_pack",

        Check(4)..float.const.p("_input"),
        bool("_inputNormalized"),
        bgfx_attrib_t("_attr"),
        bgfx_vertex_layout_t.const.p("_layout"),
        Unsafe..void.p("_data"),
        uint32_t("_index")
    )

    void(
        "vertex_unpack",

        Check(4)..float.p("_output"),
        bgfx_attrib_t("_attr"),
        bgfx_vertex_layout_t.const.p("_layout"),
        Unsafe..void.const.p("_data"),
        uint32_t("_index")
    )

    void(
        "vertex_convert",

        bgfx_vertex_layout_t.const.p("_dstLayout"),
        Unsafe..void.p("_dstData"),
        bgfx_vertex_layout_t.const.p("_srcLayout"),
        Unsafe..void.const.p("_srcData"),
        uint32_t("_num")
    )

    uint32_t(
        "topology_convert",

        bgfx_topology_convert_t("_conversion"),
        MultiType(
            PointerMapping.DATA_SHORT,
            PointerMapping.DATA_INT
        )..nullable..void.p("_dst"),
        AutoSize("_dst")..uint32_t("_dstSize"),
        MultiType(
            PointerMapping.DATA_SHORT,
            PointerMapping.DATA_INT
        )..void.const.p("_indices"),
        AutoSizeShr("_index32 ? 2 : 1", "_indices")..uint32_t("_numIndices"),
        bool("_index32")
    )

    void(
        "topology_sort_tri_list",

        bgfx_topology_sort_t("_sort"),
        MultiType(
            PointerMapping.DATA_SHORT,
            PointerMapping.DATA_INT
        )..void.p("_dst"),
        AutoSize("_dst")..uint32_t("_dstSize"),
        Check(3)..float.const.p("_dir"),
        Check(3)..float.const.p("_pos"),
        Unsafe..void.const.p("_vertices"),
        uint32_t("_stride"),
        MultiType(
            PointerMapping.DATA_SHORT,
            PointerMapping.DATA_INT
        )..void.const.p("_indices"),
        AutoSizeShr("_index32 ? 2 : 1", "_indices")..uint32_t("_numIndices"),
        bool("_index32")
    )

    uint8_t(
        "get_supported_renderers",

        AutoSize("_enum")..MapToInt..uint8_t("_max"),
        bgfx_renderer_type_t.p("_enum")
    )

    charASCII.const.p(
        "get_renderer_name",

        bgfx_renderer_type_t("_type")
    )

    void(
        "init_ctor",

        bgfx_init_t.p("_init")
    )

    bool(
        "init",

        bgfx_init_t.const.p("_init")
    )

    void("shutdown", void())

    void(
        "reset",

        uint32_t("_flags"),
        nullable..bgfx_swap_chain_t.const.p("_swapChain")
    )

    uint32_t(
        "frame",

        MapToInt..uint8_t("_flags")
    )

    bgfx_renderer_type_t(
        "get_renderer_type",
        void()
    )

    bgfx_caps_t.const.p(
        "get_caps",
        void()
    )

    bgfx_stats_t.const.p(
        "get_stats",
        void()
    )

    bgfx_memory_t.const.p(
        "alloc",

        uint32_t("_size")
    )

    bgfx_memory_t.const.p(
        "copy",

        MultiTypeAll..void.const.p("_data"),
        AutoSize("_data")..uint32_t("_size")
    )

    bgfx_memory_t.const.p(
        "make_ref",

        MultiTypeAll..void.const.p("_data"),
        AutoSize("_data")..uint32_t("_size")
    )

    bgfx_memory_t.const.p(
        "make_ref_release",

        MultiTypeAll..void.const.p("_data"),
        AutoSize("_data")..uint32_t("_size"),
        bgfx_release_fn_t("_releaseFn"),
        nullable..opaque_p("_userData")
    )

    void(
        "set_debug",

        uint32_t("_debug"),
        bgfx_frame_buffer_handle_t("_handle"),
        MapToInt..uint8_t("_scale")
    )

    void(
        "dbg_text_clear",

        MapToInt..uint8_t("_attr"),
        bool("_small")
    )

    UnboundVariadic..void(
        "dbg_text_printf",

        MapToInt..uint16_t("_x"),
        MapToInt..uint16_t("_y"),
        MapToInt..uint8_t("_attr"),
        charASCII.const.p("_format")
    )

    void(
        "dbg_text_image",

        MapToInt..uint16_t("_x"),
        MapToInt..uint16_t("_y"),
        MapToInt..uint16_t("_width"),
        MapToInt..uint16_t("_height"),
        Check("_height * _pitch")..void.const.p("_data"),
        MapToInt..uint16_t("_pitch")
    )

    bgfx_index_buffer_handle_t(
        "create_index_buffer",

        bgfx_memory_t.const.p("_mem"),
        MapToInt..uint16_t("_flags")
    )

    uint32_t(
        "read_buffer",

        bgfx_buffer_region_t.const.p("_src"),
        MultiTypeAll..Unsafe..void.p("_data")
    )

    void(
        "set_index_buffer_name",

        bgfx_index_buffer_handle_t("_handle"),
        charASCII.const.p("_name"),
        AutoSize("_name")..int32_t("_len")
    )

    void(
        "destroy_index_buffer",

        bgfx_index_buffer_handle_t("_handle")
    )

    bgfx_vertex_layout_handle_t(
        "create_vertex_layout",

        bgfx_vertex_layout_t.const.p("_layout")
    )

    void(
        "destroy_vertex_layout",

        bgfx_vertex_layout_handle_t("_handle")
    )

    bgfx_vertex_buffer_handle_t(
        "create_vertex_buffer",

        bgfx_memory_t.const.p("_mem"),
        bgfx_vertex_layout_t.const.p("_layout"),
        MapToInt..uint16_t("_flags")
    )

    void(
        "set_vertex_buffer_name",

        bgfx_vertex_buffer_handle_t("_handle"),
        charASCII.const.p("_name"),
        AutoSize("_name")..int32_t("_len")
    )

    void(
        "destroy_vertex_buffer",

        bgfx_vertex_buffer_handle_t("_handle")
    )

    bgfx_dynamic_index_buffer_handle_t(
        "create_dynamic_index_buffer",

        uint32_t("_num"),
        MapToInt..uint16_t("_flags")
    )

    bgfx_dynamic_index_buffer_handle_t(
        "create_dynamic_index_buffer_mem",

        bgfx_memory_t.const.p("_mem"),
        MapToInt..uint16_t("_flags")
    )

    void(
        "update_dynamic_index_buffer",

        bgfx_dynamic_index_buffer_handle_t("_handle"),
        uint32_t("_startIndex"),
        bgfx_memory_t.const.p("_mem")
    )

    void(
        "destroy_dynamic_index_buffer",

        bgfx_dynamic_index_buffer_handle_t("_handle")
    )

    bgfx_dynamic_vertex_buffer_handle_t(
        "create_dynamic_vertex_buffer",

        uint32_t("_num"),
        bgfx_vertex_layout_t.const.p("_layout"),
        MapToInt..uint16_t("_flags")
    )

    bgfx_dynamic_vertex_buffer_handle_t(
        "create_dynamic_vertex_buffer_mem",

        bgfx_memory_t.const.p("_mem"),
        bgfx_vertex_layout_t.const.p("_layout"),
        MapToInt..uint16_t("_flags")
    )

    void(
        "update_dynamic_vertex_buffer",

        bgfx_dynamic_vertex_buffer_handle_t("_handle"),
        uint32_t("_startVertex"),
        bgfx_memory_t.const.p("_mem")
    )

    void(
        "destroy_dynamic_vertex_buffer",

        bgfx_dynamic_vertex_buffer_handle_t("_handle")
    )

    uint32_t(
        "get_avail_transient_index_buffer",

        uint32_t("_num"),
        bool("_index32")
    )

    uint32_t(
        "get_avail_transient_vertex_buffer",

        uint32_t("_num"),
        bgfx_vertex_layout_t.const.p("_layout")
    )

    uint32_t(
        "get_avail_instance_data_buffer",

        uint32_t("_num"),
        MapToInt..uint16_t("_stride")
    )

    void(
        "alloc_transient_index_buffer",

        bgfx_transient_index_buffer_t.p("_tib"),
        uint32_t("_num"),
        bool("_index32")
    )

    void(
        "alloc_transient_vertex_buffer",

        bgfx_transient_vertex_buffer_t.p("_tvb"),
        uint32_t("_num"),
        bgfx_vertex_layout_t.const.p("_layout")
    )

    bool(
        "alloc_transient_buffers",

        bgfx_transient_vertex_buffer_t.p("_tvb"),
        bgfx_vertex_layout_t.const.p("_layout"),
        uint32_t("_numVertices"),
        bgfx_transient_index_buffer_t.p("_tib"),
        uint32_t("_numIndices"),
        bool("_index32")
    )

    void(
        "alloc_instance_data_buffer",

        bgfx_instance_data_buffer_t.p("_idb"),
        uint32_t("_num"),
        MapToInt..uint16_t("_stride")
    )

    bgfx_indirect_buffer_handle_t(
        "create_indirect_buffer",

        uint32_t("_num")
    )

    void(
        "destroy_indirect_buffer",

        bgfx_indirect_buffer_handle_t("_handle")
    )

    bgfx_shader_handle_t(
        "create_shader",

        bgfx_memory_t.const.p("_mem")
    )

    uint16_t(
        "get_shader_uniforms",

        bgfx_shader_handle_t("_handle"),
        bgfx_uniform_handle_t.p("_uniforms"),
        AutoSize("_uniforms")..uint16_t("_max")
    )

    void(
        "set_shader_name",

        bgfx_shader_handle_t("_handle"),
        charUTF8.const.p("_name"),
        AutoSize("_name")..int32_t("_len")
    )

    void(
        "destroy_shader",

        bgfx_shader_handle_t("_handle")
    )

    bgfx_program_handle_t(
        "create_program",

        bgfx_shader_handle_t("_vsh"),
        bgfx_shader_handle_t("_fsh"),
        bool("_destroyShaders")
    )

    bgfx_program_handle_t(
        "create_compute_program",

        bgfx_shader_handle_t("_csh"),
        bool("_destroyShaders")
    )

    void(
        "destroy_program",

        bgfx_program_handle_t("_handle")
    )

    bool(
        "is_texture_valid",

        MapToInt..uint16_t("_depth"),
        bool("_cubeMap"),
        MapToInt..uint16_t("_numLayers"),
        bgfx_texture_format_t("_format"),
        uint64_t("_flags")
    )

    bool(
        "is_video_codec_valid",

        bgfx_video_codec_t("_codec"),
        MapToInt..uint8_t("_chroma"),
        MapToInt..uint8_t("_bitDepth"),
        MapToInt..uint16_t("_codedWidth"),
        MapToInt..uint16_t("_codedHeight"),
        MapToInt..uint8_t("_maxDpbSlots"),
        MapToInt..uint8_t("_maxActiveReferences")
    )

    bool(
        "is_frame_buffer_valid",

        AutoSize("_attachment")..uint8_t("_num"),
        bgfx_attachment_t.const.p("_attachment")
    )

    void(
        "calc_texture_size",

        bgfx_texture_info_t.p("_info"),
        MapToInt..uint16_t("_width"),
        MapToInt..uint16_t("_height"),
        MapToInt..uint16_t("_depth"),
        bool("_cubeMap"),
        bool("_hasMips"),
        MapToInt..uint16_t("_numLayers"),
        bgfx_texture_format_t("_format")
    )

    bgfx_texture_handle_t(
        "create_texture",

        bgfx_memory_t.const.p("_mem"),
        uint64_t("_flags"),
        MapToInt..uint8_t("_skip"),
        nullable..bgfx_texture_info_t.p("_info")
    )

    bgfx_texture_handle_t(
        "create_texture_2d",

        MapToInt..uint16_t("_width"),
        MapToInt..uint16_t("_height"),
        bool("_hasMips"),
        MapToInt..uint16_t("_numLayers"),
        bgfx_texture_format_t("_format"),
        uint64_t("_flags"),
        nullable..bgfx_memory_t.const.p("_mem"),
        uint64_t("_external")
    )

    bgfx_texture_handle_t(
        "create_texture_2d_scaled",

        bgfx_backbuffer_ratio_t("_ratio"),
        bool("_hasMips"),
        MapToInt..uint16_t("_numLayers"),
        bgfx_texture_format_t("_format"),
        uint64_t("_flags")
    )

    bgfx_texture_handle_t(
        "create_texture_3d",

        MapToInt..uint16_t("_width"),
        MapToInt..uint16_t("_height"),
        MapToInt..uint16_t("_depth"),
        bool("_hasMips"),
        bgfx_texture_format_t("_format"),
        uint64_t("_flags"),
        nullable..bgfx_memory_t.const.p("_mem"),
        uint64_t("_external")
    )

    bgfx_texture_handle_t(
        "create_texture_cube",

        MapToInt..uint16_t("_size"),
        bool("_hasMips"),
        MapToInt..uint16_t("_numLayers"),
        bgfx_texture_format_t("_format"),
        uint64_t("_flags"),
        nullable..bgfx_memory_t.const.p("_mem"),
        uint64_t("_external")
    )

    bgfx_texture_handle_t(
        "alloc_transient_texture_2d",

        MapToInt..uint16_t("_width"),
        MapToInt..uint16_t("_height"),
        bool("_hasMips"),
        MapToInt..uint16_t("_numLayers"),
        bgfx_texture_format_t("_format"),
        uint64_t("_flags")
    )

    bgfx_texture_handle_t(
        "alloc_transient_texture_3d",

        MapToInt..uint16_t("_width"),
        MapToInt..uint16_t("_height"),
        MapToInt..uint16_t("_depth"),
        bool("_hasMips"),
        bgfx_texture_format_t("_format"),
        uint64_t("_flags")
    )

    bgfx_texture_handle_t(
        "alloc_transient_texture_cube",

        MapToInt..uint16_t("_size"),
        bool("_hasMips"),
        MapToInt..uint16_t("_numLayers"),
        bgfx_texture_format_t("_format"),
        uint64_t("_flags")
    )

    void(
        "update_texture_2d",

        bgfx_texture_handle_t("_handle"),
        MapToInt..uint16_t("_layer"),
        MapToInt..uint8_t("_mip"),
        MapToInt..uint16_t("_x"),
        MapToInt..uint16_t("_y"),
        MapToInt..uint16_t("_width"),
        MapToInt..uint16_t("_height"),
        bgfx_memory_t.const.p("_mem"),
        MapToInt..uint16_t("_pitch")
    )

    void(
        "update_texture_3d",

        bgfx_texture_handle_t("_handle"),
        MapToInt..uint8_t("_mip"),
        MapToInt..uint16_t("_x"),
        MapToInt..uint16_t("_y"),
        MapToInt..uint16_t("_z"),
        MapToInt..uint16_t("_width"),
        MapToInt..uint16_t("_height"),
        MapToInt..uint16_t("_depth"),
        bgfx_memory_t.const.p("_mem")
    )

    void(
        "update_texture_cube",

        bgfx_texture_handle_t("_handle"),
        MapToInt..uint16_t("_layer"),
        uint8_t("_side"),
        MapToInt..uint8_t("_mip"),
        MapToInt..uint16_t("_x"),
        MapToInt..uint16_t("_y"),
        MapToInt..uint16_t("_width"),
        MapToInt..uint16_t("_height"),
        bgfx_memory_t.const.p("_mem"),
        MapToInt..uint16_t("_pitch")
    )

    void(
        "clear_texture",

        bgfx_texture_handle_t("_handle"),
        MapToInt..uint8_t("_mip"),
        MapToInt..uint8_t("_numMips"),
        MapToInt..uint16_t("_layer"),
        MapToInt..uint16_t("_numLayers")
    )

    uint32_t(
        "read_texture",

        bgfx_texture_region_t.const.p("_src"),
        MultiType(
            PointerMapping.DATA_SHORT,
            PointerMapping.DATA_INT,
            PointerMapping.DATA_FLOAT
        )..Unsafe..void.p("_data")
    )

    void(
        "set_texture_name",

        bgfx_texture_handle_t("_handle"),
        charUTF8.const.p("_name"),
        AutoSize("_name")..int32_t("_len")
    )

    opaque_p(
        "get_direct_access_ptr",

        bgfx_texture_handle_t("_handle")
    )

    void(
        "destroy_texture",

        bgfx_texture_handle_t("_handle")
    )

    bgfx_frame_buffer_handle_t(
        "create_frame_buffer",

        MapToInt..uint16_t("_width"),
        MapToInt..uint16_t("_height"),
        bgfx_texture_format_t("_format"),
        uint64_t("_textureFlags")
    )

    bgfx_frame_buffer_handle_t(
        "create_frame_buffer_scaled",

        bgfx_backbuffer_ratio_t("_ratio"),
        bgfx_texture_format_t("_format"),
        uint64_t("_textureFlags")
    )

    bgfx_frame_buffer_handle_t(
        "create_frame_buffer_from_handles",

        AutoSize("_handles")..uint8_t("_num"),
        bgfx_texture_handle_t.const.p("_handles"),
        bool("_destroyTextures")
    )

    bgfx_frame_buffer_handle_t(
        "create_frame_buffer_from_attachment",

        AutoSize("_attachment")..uint8_t("_num"),
        bgfx_attachment_t.const.p("_attachment"),
        bool("_destroyTextures")
    )

    bgfx_frame_buffer_handle_t(
        "alloc_transient_frame_buffer_from_handles",

        AutoSize("_handles")..uint8_t("_num"),
        bgfx_texture_handle_t.const.p("_handles")
    )

    bgfx_frame_buffer_handle_t(
        "alloc_transient_frame_buffer_from_attachment",

        AutoSize("_attachment")..uint8_t("_num"),
        bgfx_attachment_t.const.p("_attachment")
    )

    bgfx_frame_buffer_handle_t(
        "create_frame_buffer_from_swap_chain",

        bgfx_swap_chain_t.const.p("_desc")
    )

    void(
        "update_swap_chain",

        bgfx_frame_buffer_handle_t("_handle"),
        bgfx_swap_chain_t.const.p("_desc")
    )

    void(
        "set_frame_buffer_name",

        bgfx_frame_buffer_handle_t("_handle"),
        charASCII.const.p("_name"),
        AutoSize("_name")..int32_t("_len")
    )

    bgfx_texture_handle_t(
        "get_texture",

        bgfx_frame_buffer_handle_t("_handle"),
        MapToInt..uint8_t("_attachment")
    )

    void(
        "destroy_frame_buffer",

        bgfx_frame_buffer_handle_t("_handle")
    )

    bgfx_uniform_handle_t(
        "create_uniform",

        charASCII.const.p("_name"),
        bgfx_uniform_type_t("_type"),
        MapToInt..uint16_t("_num")
    )

    bgfx_uniform_handle_t(
        "create_uniform_with_freq",

        charASCII.const.p("_name"),
        bgfx_uniform_freq_t("_freq"),
        bgfx_uniform_type_t("_type"),
        MapToInt..uint16_t("_num")
    )

    void(
        "get_uniform_info",

        bgfx_uniform_handle_t("_handle"),
        bgfx_uniform_info_t.p("_info")
    )

    void(
        "destroy_uniform",

        bgfx_uniform_handle_t("_handle")
    )

    bgfx_occlusion_query_handle_t(
        "create_occlusion_query",

        void()
    )

    bgfx_occlusion_query_result_t(
        "get_result",

        bgfx_occlusion_query_handle_t("_handle"),
        Check(1)..nullable..int32_t.p("_result")
    )

    void(
        "destroy_occlusion_query",

        bgfx_occlusion_query_handle_t("_handle")
    )

    void(
        "set_palette_color",

        MapToInt..uint8_t("_index"),
        Check(4)..float.const.p("_rgba")
    )

    void(
        "set_palette_color_rgba32f",

        MapToInt..uint8_t("_index"),
        float("_r"),
        float("_g"),
        float("_b"),
        float("_a")
    )

    void(
        "set_palette_color_rgba8",

        MapToInt..uint8_t("_index"),
        uint32_t("_rgba")
    )

    void(
        "set_view_name",

        MapToInt..bgfx_view_id_t("_id"),
        charASCII.const.p("_name"),
        AutoSize("_name")..int32_t("_len")
    )

    void(
        "set_view_rect",

        MapToInt..bgfx_view_id_t("_id"),
        MapToInt..int16_t("_x"),
        MapToInt..int16_t("_y"),
        MapToInt..uint16_t("_width"),
        MapToInt..uint16_t("_height"),
        float("_minDepth"),
        float("_maxDepth")
    )

    void(
        "set_view_rect_ratio",

        MapToInt..bgfx_view_id_t("_id"),
        MapToInt..int16_t("_x"),
        MapToInt..int16_t("_y"),
        bgfx_backbuffer_ratio_t("_ratio")
    )

    void(
        "set_view_scissor",

        MapToInt..bgfx_view_id_t("_id"),
        MapToInt..uint16_t("_x"),
        MapToInt..uint16_t("_y"),
        MapToInt..uint16_t("_width"),
        MapToInt..uint16_t("_height")
    )

    void(
        "set_view_depth_bias",

        MapToInt..bgfx_view_id_t("_id"),
        int32_t("_constant"),
        float("_slopeScale"),
        float("_clamp")
    )

    void(
        "set_view_sample_mask",

        MapToInt..bgfx_view_id_t("_id"),
        uint32_t("_mask")
    )

    void(
        "set_view_clear",

        MapToInt..bgfx_view_id_t("_id"),
        MapToInt..uint16_t("_flags"),
        uint32_t("_rgba"),
        float("_depth"),
        MapToInt..uint8_t("_stencil")
    )

    void(
        "set_view_clear_mrt",

        MapToInt..bgfx_view_id_t("_id"),
        MapToInt..uint16_t("_flags"),
        float("_depth"),
        MapToInt..uint8_t("_stencil"),
        uint8_t("_0"),
        uint8_t("_1"),
        uint8_t("_2"),
        uint8_t("_3"),
        uint8_t("_4"),
        uint8_t("_5"),
        uint8_t("_6"),
        uint8_t("_7")
    )

    void(
        "set_view_mode",

        MapToInt..bgfx_view_id_t("_id"),
        bgfx_view_mode_t("_mode")
    )

    void(
        "set_view_frame_buffer",

        MapToInt..bgfx_view_id_t("_id"),
        bgfx_frame_buffer_handle_t("_handle")
    )

    void(
        "set_view_transform",

        MapToInt..bgfx_view_id_t("_id"),
        MultiType(
            PointerMapping.DATA_FLOAT
        )..Check(4 x 4 x 4)..nullable..void.const.p("_view"),
        MultiType(
            PointerMapping.DATA_FLOAT
        )..Check(4 x 4 x 4)..nullable..void.const.p("_proj")
    )

    void(
        "set_view_order",

        MapToInt..bgfx_view_id_t("_id"),
        MapToInt..uint16_t("_num"),
        Check("_num")..nullable..bgfx_view_id_t.const.p("_order")
    )

    void(
        "set_view_shading_rate",

        MapToInt..bgfx_view_id_t("_id"),
        bgfx_shading_rate_t("_shadingRate")
    )

    void(
        "reset_view",

        MapToInt..bgfx_view_id_t("_id")
    )

    bgfx_encoder_t.p(
        "encoder_begin",

        bool("_forceNewEncoder")
    )

    void(
        "encoder_end",

        bgfx_encoder_t.p("_encoder")
    )

    void(
        "encoder_set_marker",

        bgfx_encoder_t.p("_this"),
        charASCII.const.p("_name"),
        AutoSize("_name")..int32_t("_len")
    )

    void(
        "encoder_set_state",

        bgfx_encoder_t.p("_this"),
        uint64_t("_state"),
        uint32_t("_rgba")
    )

    void(
        "encoder_set_condition",

        bgfx_encoder_t.p("_this"),
        bgfx_occlusion_query_handle_t("_handle"),
        bool("_visible")
    )

    void(
        "encoder_set_stencil",

        bgfx_encoder_t.p("_this"),
        uint32_t("_fstencil"),
        uint32_t("_bstencil")
    )

    void(
        "encoder_set_sample_mask",

        bgfx_encoder_t.p("_this"),
        uint32_t("_mask")
    )

    uint16_t(
        "encoder_set_scissor",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint16_t("_x"),
        MapToInt..uint16_t("_y"),
        MapToInt..uint16_t("_width"),
        MapToInt..uint16_t("_height")
    )

    void(
        "encoder_set_scissor_cached",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint16_t("_cache")
    )

    uint16_t(
        "encoder_set_depth_control",

        bgfx_encoder_t.p("_this"),
        int32_t("_constant"),
        float("_slopeScale"),
        float("_clamp"),
        bool("_depthClamp")
    )

    void(
        "encoder_set_depth_control_cached",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint16_t("_cache")
    )

    uint32_t(
        "encoder_set_transform",

        bgfx_encoder_t.p("_this"),
        MultiType(
            PointerMapping.DATA_FLOAT
        )..void.const.p("_mtx"),
        AutoSize(4 x 4 x 4, "_mtx")..uint16_t("_num")
    )

    void(
        "encoder_set_transform_cached",

        bgfx_encoder_t.p("_this"),
        uint32_t("_cache"),
        MapToInt..uint16_t("_num")
    )

    uint32_t(
        "encoder_alloc_transform",

        bgfx_encoder_t.p("_this"),
        bgfx_transform_t.p("_transform"),
        MapToInt..uint16_t("_num")
    )

    void(
        "encoder_set_uniform",

        bgfx_encoder_t.p("_this"),
        bgfx_uniform_handle_t("_handle"),
        MultiType(
            PointerMapping.DATA_SHORT,
            PointerMapping.DATA_INT,
            PointerMapping.DATA_LONG,
            PointerMapping.DATA_FLOAT,
            PointerMapping.DATA_DOUBLE
        )..Unsafe..void.const.p("_value"),
        MapToInt..uint16_t("_num")
    )

    void(
        "encoder_set_uniform_ref",

        bgfx_encoder_t.p("_this"),
        bgfx_uniform_handle_t("_handle"),
        MultiType(
            PointerMapping.DATA_SHORT,
            PointerMapping.DATA_INT,
            PointerMapping.DATA_LONG,
            PointerMapping.DATA_FLOAT,
            PointerMapping.DATA_DOUBLE
        )..Unsafe..void.const.p("_value"),
        MapToInt..uint16_t("_num")
    )

    void(
        "set_view_uniform",

        MapToInt..bgfx_view_id_t("_id"),
        bgfx_uniform_handle_t("_handle"),
        MultiType(
            PointerMapping.DATA_SHORT,
            PointerMapping.DATA_INT,
            PointerMapping.DATA_LONG,
            PointerMapping.DATA_FLOAT,
            PointerMapping.DATA_DOUBLE
        )..Unsafe..void.const.p("_value"),
        MapToInt..uint16_t("_num")
    )

    void(
        "set_frame_uniform",

        bgfx_uniform_handle_t("_handle"),
        MultiType(
            PointerMapping.DATA_SHORT,
            PointerMapping.DATA_INT,
            PointerMapping.DATA_LONG,
            PointerMapping.DATA_FLOAT,
            PointerMapping.DATA_DOUBLE
        )..Unsafe..void.const.p("_value"),
        MapToInt..uint16_t("_num")
    )

    void(
        "encoder_set_index_buffer",

        bgfx_encoder_t.p("_this"),
        bgfx_index_buffer_handle_t("_handle"),
        uint32_t("_firstIndex"),
        uint32_t("_numIndices")
    )

    void(
        "encoder_set_dynamic_index_buffer",

        bgfx_encoder_t.p("_this"),
        bgfx_dynamic_index_buffer_handle_t("_handle"),
        uint32_t("_firstIndex"),
        uint32_t("_numIndices")
    )

    void(
        "encoder_set_transient_index_buffer",

        bgfx_encoder_t.p("_this"),
        bgfx_transient_index_buffer_t.const.p("_tib"),
        uint32_t("_firstIndex"),
        uint32_t("_numIndices")
    )

    void(
        "encoder_set_vertex_buffer",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint8_t("_stream"),
        bgfx_vertex_buffer_handle_t("_handle"),
        uint32_t("_startVertex"),
        uint32_t("_numVertices")
    )

    void(
        "encoder_set_vertex_buffer_with_layout",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint8_t("_stream"),
        bgfx_vertex_buffer_handle_t("_handle"),
        uint32_t("_startVertex"),
        uint32_t("_numVertices"),
        bgfx_vertex_layout_handle_t("_layoutHandle")
    )

    void(
        "encoder_set_dynamic_vertex_buffer",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint8_t("_stream"),
        bgfx_dynamic_vertex_buffer_handle_t("_handle"),
        uint32_t("_startVertex"),
        uint32_t("_numVertices")
    )

    void(
        "encoder_set_dynamic_vertex_buffer_with_layout",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint8_t("_stream"),
        bgfx_dynamic_vertex_buffer_handle_t("_handle"),
        uint32_t("_startVertex"),
        uint32_t("_numVertices"),
        bgfx_vertex_layout_handle_t("_layoutHandle")
    )

    void(
        "encoder_set_transient_vertex_buffer",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint8_t("_stream"),
        bgfx_transient_vertex_buffer_t.const.p("_tvb"),
        uint32_t("_startVertex"),
        uint32_t("_numVertices")
    )

    void(
        "encoder_set_transient_vertex_buffer_with_layout",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint8_t("_stream"),
        bgfx_transient_vertex_buffer_t.const.p("_tvb"),
        uint32_t("_startVertex"),
        uint32_t("_numVertices"),
        bgfx_vertex_layout_handle_t("_layoutHandle")
    )

    void(
        "encoder_set_vertex_count",

        bgfx_encoder_t.p("_this"),
        uint32_t("_numVertices")
    )

    void(
        "encoder_set_instance_data_buffer",

        bgfx_encoder_t.p("_this"),
        bgfx_instance_data_buffer_t.const.p("_idb"),
        uint32_t("_start"),
        uint32_t("_num")
    )

    void(
        "encoder_set_instance_data_from_vertex_buffer",

        bgfx_encoder_t.p("_this"),
        bgfx_vertex_buffer_handle_t("_handle"),
        uint32_t("_start"),
        uint32_t("_num")
    )

    void(
        "encoder_set_instance_data_from_dynamic_vertex_buffer",

        bgfx_encoder_t.p("_this"),
        bgfx_dynamic_vertex_buffer_handle_t("_handle"),
        uint32_t("_start"),
        uint32_t("_num")
    )

    void(
        "encoder_set_instance_count",

        bgfx_encoder_t.p("_this"),
        uint32_t("_numInstances")
    )

    void(
        "encoder_set_texture",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint8_t("_stage"),
        bgfx_uniform_handle_t("_sampler"),
        bgfx_texture_handle_t("_handle"),
        uint32_t("_flags")
    )

    void(
        "encoder_set_texture_view",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint8_t("_stage"),
        bgfx_uniform_handle_t("_sampler"),
        bgfx_texture_handle_t("_handle"),
        MapToInt..uint16_t("_firstLayer"),
        MapToInt..uint16_t("_numLayers"),
        MapToInt..uint8_t("_firstMip"),
        MapToInt..uint8_t("_numMips"),
        uint32_t("_flags"),
        MapToInt..uint8_t("_lodMin"),
        MapToInt..uint8_t("_lodMax")
    )

    void(
        "encoder_touch",

        bgfx_encoder_t.p("_this"),
        MapToInt..bgfx_view_id_t("_id")
    )

    void(
        "encoder_submit",

        bgfx_encoder_t.p("_this"),
        MapToInt..bgfx_view_id_t("_id"),
        bgfx_program_handle_t("_handle"),
        uint32_t("_depth"),
        MapToInt..uint8_t("_flags")
    )

    void(
        "encoder_submit_occlusion_query",

        bgfx_encoder_t.p("_this"),
        MapToInt..bgfx_view_id_t("_id"),
        bgfx_program_handle_t("_program"),
        bgfx_occlusion_query_handle_t("_occlusionQuery"),
        uint32_t("_depth"),
        MapToInt..uint8_t("_flags")
    )

    void(
        "encoder_submit_indirect",

        bgfx_encoder_t.p("_this"),
        MapToInt..bgfx_view_id_t("_id"),
        bgfx_program_handle_t("_handle"),
        bgfx_indirect_buffer_handle_t("_indirectHandle"),
        uint32_t("_start"),
        uint32_t("_num"),
        uint32_t("_depth"),
        MapToInt..uint8_t("_flags")
    )

    void(
        "encoder_submit_indirect_count",

        bgfx_encoder_t.p("_this"),
        MapToInt..bgfx_view_id_t("_id"),
        bgfx_program_handle_t("_program"),
        bgfx_indirect_buffer_handle_t("_indirectHandle"),
        uint32_t("_start"),
        bgfx_index_buffer_handle_t("_numHandle"),
        uint32_t("_numIndex"),
        uint32_t("_numMax"),
        uint32_t("_depth"),
        MapToInt..uint8_t("_flags")
    )

    void(
        "encoder_set_compute_index_buffer",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint8_t("_stage"),
        bgfx_index_buffer_handle_t("_handle"),
        bgfx_access_t("_access"),
        uint32_t("_offset"),
        uint32_t("_size")
    )

    void(
        "encoder_set_compute_vertex_buffer",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint8_t("_stage"),
        bgfx_vertex_buffer_handle_t("_handle"),
        bgfx_access_t("_access"),
        uint32_t("_offset"),
        uint32_t("_size")
    )

    void(
        "encoder_set_compute_dynamic_index_buffer",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint8_t("_stage"),
        bgfx_dynamic_index_buffer_handle_t("_handle"),
        bgfx_access_t("_access"),
        uint32_t("_offset"),
        uint32_t("_size")
    )

    void(
        "encoder_set_compute_dynamic_vertex_buffer",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint8_t("_stage"),
        bgfx_dynamic_vertex_buffer_handle_t("_handle"),
        bgfx_access_t("_access"),
        uint32_t("_offset"),
        uint32_t("_size")
    )

    void(
        "encoder_set_compute_indirect_buffer",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint8_t("_stage"),
        bgfx_indirect_buffer_handle_t("_handle"),
        bgfx_access_t("_access")
    )

    void(
        "encoder_set_image",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint8_t("_stage"),
        bgfx_texture_handle_t("_handle"),
        MapToInt..uint8_t("_mip"),
        bgfx_access_t("_access"),
        bgfx_texture_format_t("_format")
    )

    void(
        "encoder_set_image_view",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint8_t("_stage"),
        bgfx_texture_handle_t("_handle"),
        MapToInt..uint16_t("_firstLayer"),
        MapToInt..uint16_t("_numLayers"),
        MapToInt..uint8_t("_mip"),
        bgfx_access_t("_access"),
        bgfx_texture_format_t("_format")
    )

    void(
        "encoder_dispatch",

        bgfx_encoder_t.p("_this"),
        MapToInt..bgfx_view_id_t("_id"),
        bgfx_program_handle_t("_handle"),
        uint32_t("_numX"),
        uint32_t("_numY"),
        uint32_t("_numZ"),
        MapToInt..uint8_t("_flags")
    )

    void(
        "encoder_dispatch_indirect",

        bgfx_encoder_t.p("_this"),
        MapToInt..bgfx_view_id_t("_id"),
        bgfx_program_handle_t("_handle"),
        bgfx_indirect_buffer_handle_t("_indirectHandle"),
        uint32_t("_start"),
        uint32_t("_num"),
        MapToInt..uint8_t("_flags")
    )

    void(
        "encoder_discard",

        bgfx_encoder_t.p("_this"),
        MapToInt..uint8_t("_flags")
    )

    void(
        "encoder_blit",

        bgfx_encoder_t.p("_this"),
        MapToInt..bgfx_view_id_t("_id"),
        bgfx_texture_region_t.const.p("_dst"),
        bgfx_texture_region_t.const.p("_src")
    )

    void(
        "encoder_blit_buffer",

        bgfx_encoder_t.p("_this"),
        MapToInt..bgfx_view_id_t("_id"),
        bgfx_buffer_region_t.const.p("_dst"),
        bgfx_buffer_region_t.const.p("_src")
    )

    void(
        "encoder_blit_to_buffer",

        bgfx_encoder_t.p("_this"),
        MapToInt..bgfx_view_id_t("_id"),
        bgfx_buffer_region_t.const.p("_dst"),
        bgfx_texture_region_t.const.p("_src")
    )

    void(
        "encoder_blit_from_buffer",

        bgfx_encoder_t.p("_this"),
        MapToInt..bgfx_view_id_t("_id"),
        bgfx_texture_region_t.const.p("_dst"),
        bgfx_buffer_region_t.const.p("_src")
    )

    void(
        "request_screen_shot",

        bgfx_frame_buffer_handle_t("_handle"),
        charASCII.const.p("_filePath")
    )

    void(
        "set_marker",

        charASCII.const.p("_name"),
        AutoSize("_name")..int32_t("_len")
    )

    void(
        "set_state",

        uint64_t("_state"),
        uint32_t("_rgba")
    )

    void(
        "set_condition",

        bgfx_occlusion_query_handle_t("_handle"),
        bool("_visible")
    )

    void(
        "set_stencil",

        uint32_t("_fstencil"),
        uint32_t("_bstencil")
    )

    void(
        "set_sample_mask",

        uint32_t("_mask")
    )

    uint16_t(
        "set_scissor",

        MapToInt..uint16_t("_x"),
        MapToInt..uint16_t("_y"),
        MapToInt..uint16_t("_width"),
        MapToInt..uint16_t("_height")
    )

    void(
        "set_scissor_cached",

        MapToInt..uint16_t("_cache")
    )

    uint16_t(
        "set_depth_control",

        int32_t("_constant"),
        float("_slopeScale"),
        float("_clamp"),
        bool("_depthClamp")
    )

    void(
        "set_depth_control_cached",

        MapToInt..uint16_t("_cache")
    )

    uint32_t(
        "set_transform",

        MultiType(
            PointerMapping.DATA_FLOAT
        )..void.const.p("_mtx"),
        AutoSize(4 x 4 x 4, "_mtx")..uint16_t("_num")
    )

    void(
        "set_transform_cached",

        uint32_t("_cache"),
        MapToInt..uint16_t("_num")
    )

    uint32_t(
        "alloc_transform",

        bgfx_transform_t.p("_transform"),
        MapToInt..uint16_t("_num")
    )

    void(
        "set_uniform",

        bgfx_uniform_handle_t("_handle"),
        MultiType(
            PointerMapping.DATA_SHORT,
            PointerMapping.DATA_INT,
            PointerMapping.DATA_LONG,
            PointerMapping.DATA_FLOAT,
            PointerMapping.DATA_DOUBLE
        )..Unsafe..void.const.p("_value"),
        MapToInt..uint16_t("_num")
    )

    void(
        "set_uniform_ref",

        bgfx_uniform_handle_t("_handle"),
        MultiType(
            PointerMapping.DATA_SHORT,
            PointerMapping.DATA_INT,
            PointerMapping.DATA_LONG,
            PointerMapping.DATA_FLOAT,
            PointerMapping.DATA_DOUBLE
        )..Unsafe..void.const.p("_value"),
        MapToInt..uint16_t("_num")
    )

    void(
        "set_index_buffer",

        bgfx_index_buffer_handle_t("_handle"),
        uint32_t("_firstIndex"),
        uint32_t("_numIndices")
    )

    void(
        "set_dynamic_index_buffer",

        bgfx_dynamic_index_buffer_handle_t("_handle"),
        uint32_t("_firstIndex"),
        uint32_t("_numIndices")
    )

    void(
        "set_transient_index_buffer",

        bgfx_transient_index_buffer_t.const.p("_tib"),
        uint32_t("_firstIndex"),
        uint32_t("_numIndices")
    )

    void(
        "set_vertex_buffer",

        MapToInt..uint8_t("_stream"),
        bgfx_vertex_buffer_handle_t("_handle"),
        uint32_t("_startVertex"),
        uint32_t("_numVertices")
    )

    void(
        "set_vertex_buffer_with_layout",

        MapToInt..uint8_t("_stream"),
        bgfx_vertex_buffer_handle_t("_handle"),
        uint32_t("_startVertex"),
        uint32_t("_numVertices"),
        bgfx_vertex_layout_handle_t("_layoutHandle")
    )

    void(
        "set_dynamic_vertex_buffer",

        MapToInt..uint8_t("_stream"),
        bgfx_dynamic_vertex_buffer_handle_t("_handle"),
        uint32_t("_startVertex"),
        uint32_t("_numVertices")
    )

    void(
        "set_dynamic_vertex_buffer_with_layout",

        MapToInt..uint8_t("_stream"),
        bgfx_dynamic_vertex_buffer_handle_t("_handle"),
        uint32_t("_startVertex"),
        uint32_t("_numVertices"),
        bgfx_vertex_layout_handle_t("_layoutHandle")
    )

    void(
        "set_transient_vertex_buffer",

        MapToInt..uint8_t("_stream"),
        bgfx_transient_vertex_buffer_t.const.p("_tvb"),
        uint32_t("_startVertex"),
        uint32_t("_numVertices")
    )

    void(
        "set_transient_vertex_buffer_with_layout",

        MapToInt..uint8_t("_stream"),
        bgfx_transient_vertex_buffer_t.const.p("_tvb"),
        uint32_t("_startVertex"),
        uint32_t("_numVertices"),
        bgfx_vertex_layout_handle_t("_layoutHandle")
    )

    void(
        "set_vertex_count",

        uint32_t("_numVertices")
    )

    void(
        "set_instance_data_buffer",

        bgfx_instance_data_buffer_t.const.p("_idb"),
        uint32_t("_start"),
        uint32_t("_num")
    )

    void(
        "set_instance_data_from_vertex_buffer",

        bgfx_vertex_buffer_handle_t("_handle"),
        uint32_t("_start"),
        uint32_t("_num")
    )

    void(
        "set_instance_data_from_dynamic_vertex_buffer",

        bgfx_dynamic_vertex_buffer_handle_t("_handle"),
        uint32_t("_start"),
        uint32_t("_num")
    )

    void(
        "set_instance_count",

        uint32_t("_numInstances")
    )

    void(
        "set_texture",

        MapToInt..uint8_t("_stage"),
        bgfx_uniform_handle_t("_sampler"),
        bgfx_texture_handle_t("_handle"),
        uint32_t("_flags")
    )

    void(
        "set_texture_view",

        MapToInt..uint8_t("_stage"),
        bgfx_uniform_handle_t("_sampler"),
        bgfx_texture_handle_t("_handle"),
        MapToInt..uint16_t("_firstLayer"),
        MapToInt..uint16_t("_numLayers"),
        MapToInt..uint8_t("_firstMip"),
        MapToInt..uint8_t("_numMips"),
        uint32_t("_flags"),
        MapToInt..uint8_t("_lodMin"),
        MapToInt..uint8_t("_lodMax")
    )

    void(
        "touch",

        MapToInt..bgfx_view_id_t("_id")
    )

    void(
        "submit",

        MapToInt..bgfx_view_id_t("_id"),
        bgfx_program_handle_t("_program"),
        uint32_t("_depth"),
        MapToInt..uint8_t("_flags")
    )

    void(
        "submit_occlusion_query",

        MapToInt..bgfx_view_id_t("_id"),
        bgfx_program_handle_t("_program"),
        bgfx_occlusion_query_handle_t("_occlusionQuery"),
        uint32_t("_depth"),
        MapToInt..uint8_t("_flags")
    )

    void(
        "submit_indirect",

        MapToInt..bgfx_view_id_t("_id"),
        bgfx_program_handle_t("_program"),
        bgfx_indirect_buffer_handle_t("_indirectHandle"),
        uint32_t("_start"),
        uint32_t("_num"),
        uint32_t("_depth"),
        MapToInt..uint8_t("_flags")
    )

    void(
        "submit_indirect_count",

        MapToInt..bgfx_view_id_t("_id"),
        bgfx_program_handle_t("_program"),
        bgfx_indirect_buffer_handle_t("_indirectHandle"),
        uint32_t("_start"),
        bgfx_index_buffer_handle_t("_numHandle"),
        uint32_t("_numIndex"),
        uint32_t("_numMax"),
        uint32_t("_depth"),
        MapToInt..uint8_t("_flags")
    )

    void(
        "set_compute_index_buffer",

        MapToInt..uint8_t("_stage"),
        bgfx_index_buffer_handle_t("_handle"),
        bgfx_access_t("_access"),
        uint32_t("_offset"),
        uint32_t("_size")
    )

    void(
        "set_compute_vertex_buffer",

        MapToInt..uint8_t("_stage"),
        bgfx_vertex_buffer_handle_t("_handle"),
        bgfx_access_t("_access"),
        uint32_t("_offset"),
        uint32_t("_size")
    )

    void(
        "set_compute_dynamic_index_buffer",

        MapToInt..uint8_t("_stage"),
        bgfx_dynamic_index_buffer_handle_t("_handle"),
        bgfx_access_t("_access"),
        uint32_t("_offset"),
        uint32_t("_size")
    )

    void(
        "set_compute_dynamic_vertex_buffer",

        MapToInt..uint8_t("_stage"),
        bgfx_dynamic_vertex_buffer_handle_t("_handle"),
        bgfx_access_t("_access"),
        uint32_t("_offset"),
        uint32_t("_size")
    )

    void(
        "set_compute_indirect_buffer",

        MapToInt..uint8_t("_stage"),
        bgfx_indirect_buffer_handle_t("_handle"),
        bgfx_access_t("_access")
    )

    void(
        "set_image",

        MapToInt..uint8_t("_stage"),
        bgfx_texture_handle_t("_handle"),
        MapToInt..uint8_t("_mip"),
        bgfx_access_t("_access"),
        bgfx_texture_format_t("_format")
    )

    void(
        "set_image_view",

        MapToInt..uint8_t("_stage"),
        bgfx_texture_handle_t("_handle"),
        MapToInt..uint16_t("_firstLayer"),
        MapToInt..uint16_t("_numLayers"),
        MapToInt..uint8_t("_mip"),
        bgfx_access_t("_access"),
        bgfx_texture_format_t("_format")
    )

    void(
        "dispatch",

        MapToInt..bgfx_view_id_t("_id"),
        bgfx_program_handle_t("_program"),
        uint32_t("_numX"),
        uint32_t("_numY"),
        uint32_t("_numZ"),
        MapToInt..uint8_t("_flags")
    )

    void(
        "dispatch_indirect",

        MapToInt..bgfx_view_id_t("_id"),
        bgfx_program_handle_t("_program"),
        bgfx_indirect_buffer_handle_t("_indirectHandle"),
        uint32_t("_start"),
        uint32_t("_num"),
        MapToInt..uint8_t("_flags")
    )

    void(
        "discard",

        MapToInt..uint8_t("_flags")
    )

    void(
        "blit",

        MapToInt..bgfx_view_id_t("_id"),
        bgfx_texture_region_t.const.p("_dst"),
        bgfx_texture_region_t.const.p("_src")
    )

    void(
        "blit_buffer",

        MapToInt..bgfx_view_id_t("_id"),
        bgfx_buffer_region_t.const.p("_dst"),
        bgfx_buffer_region_t.const.p("_src")
    )

    void(
        "blit_to_buffer",

        MapToInt..bgfx_view_id_t("_id"),
        bgfx_buffer_region_t.const.p("_dst"),
        bgfx_texture_region_t.const.p("_src")
    )

    void(
        "blit_from_buffer",

        MapToInt..bgfx_view_id_t("_id"),
        bgfx_texture_region_t.const.p("_dst"),
        bgfx_buffer_region_t.const.p("_src")
    )

    macro(expression = "(_ref << BGFX_STATE_ALPHA_REF_SHIFT) & BGFX_STATE_ALPHA_REF_MASK")..uint64_t(
        "BGFX_STATE_ALPHA_REF",
        uint64_t("_ref"),
        noPrefix = true
    )

    macro(expression = "(_size << BGFX_STATE_POINT_SIZE_SHIFT) & BGFX_STATE_POINT_SIZE_MASK")..uint64_t(
        "BGFX_STATE_POINT_SIZE",
        uint64_t("_size"),
        noPrefix = true
    )

    macro(expression = "((_srcRGB | (_dstRGB << 4))) | ((_srcA | (_dstA << 4)) << 8)")..uint64_t(
        "BGFX_STATE_BLEND_FUNC_SEPARATE",
        uint64_t("_srcRGB"),
        uint64_t("_dstRGB"),
        uint64_t("_srcA"),
        uint64_t("_dstA"),
        noPrefix = true
    )

    macro(expression = "_rgb | (_a << 3)")..uint64_t(
        "BGFX_STATE_BLEND_EQUATION_SEPARATE",
        uint64_t("_rgb"),
        uint64_t("_a"),
        noPrefix = true
    )

    macro(expression = "BGFX_STATE_BLEND_FUNC_SEPARATE(_src, _dst, _src, _dst)")..uint64_t(
        "BGFX_STATE_BLEND_FUNC",
        uint64_t("_src"),
        uint64_t("_dst"),
        noPrefix = true
    )

    macro(expression = "BGFX_STATE_BLEND_EQUATION_SEPARATE(_equation, _equation)")..uint64_t(
        "BGFX_STATE_BLEND_EQUATION",
        uint64_t("_equation"),
        noPrefix = true
    )

    longs(
        "STATE_BLEND_ADD".."BGFX_STATE_BLEND_FUNC(BGFX_STATE_BLEND_ONE, BGFX_STATE_BLEND_ONE)",
        "STATE_BLEND_ALPHA".."BGFX_STATE_BLEND_FUNC(BGFX_STATE_BLEND_SRC_ALPHA, BGFX_STATE_BLEND_INV_SRC_ALPHA)",
        "STATE_BLEND_DARKEN".."BGFX_STATE_BLEND_FUNC(BGFX_STATE_BLEND_ONE, BGFX_STATE_BLEND_ONE) | BGFX_STATE_BLEND_EQUATION(BGFX_STATE_BLEND_EQUATION_MIN)",
        "STATE_BLEND_LIGHTEN".."BGFX_STATE_BLEND_FUNC(BGFX_STATE_BLEND_ONE, BGFX_STATE_BLEND_ONE) | BGFX_STATE_BLEND_EQUATION(BGFX_STATE_BLEND_EQUATION_MAX)",
        "STATE_BLEND_MULTIPLY".."BGFX_STATE_BLEND_FUNC(BGFX_STATE_BLEND_DST_COLOR, BGFX_STATE_BLEND_ZERO)",
        "STATE_BLEND_NORMAL".."BGFX_STATE_BLEND_FUNC(BGFX_STATE_BLEND_ONE, BGFX_STATE_BLEND_INV_SRC_ALPHA)",
        "STATE_BLEND_SCREEN".."BGFX_STATE_BLEND_FUNC(BGFX_STATE_BLEND_ONE, BGFX_STATE_BLEND_INV_SRC_COLOR)",
        "STATE_BLEND_LINEAR_BURN".."BGFX_STATE_BLEND_FUNC(BGFX_STATE_BLEND_DST_COLOR, BGFX_STATE_BLEND_INV_DST_COLOR) | BGFX_STATE_BLEND_EQUATION(BGFX_STATE_BLEND_EQUATION_SUB)"
    )

    macro(expression = "(_src >> BGFX_STATE_BLEND_SHIFT) | ((_dst >> BGFX_STATE_BLEND_SHIFT) << 4)")..uint64_t(
        "BGFX_STATE_BLEND_FUNC_RT_x",
        uint64_t("_src"),
        uint64_t("_dst"),
        noPrefix = true
    )

    macro(expression = "BGFX_STATE_BLEND_FUNC_RT_x(_src, _dst) | ((_equation >> BGFX_STATE_BLEND_EQUATION_SHIFT) << 8)")..uint64_t(
        "BGFX_STATE_BLEND_FUNC_RT_xE",
        uint64_t("_src"),
        uint64_t("_dst"),
        uint64_t("_equation"),
        noPrefix = true
    )

    macro(expression = "BGFX_STATE_BLEND_FUNC_RT_x(_src, _dst) << 0")..uint64_t(
        "BGFX_STATE_BLEND_FUNC_RT_1",
        uint64_t("_src"),
        uint64_t("_dst"),
        noPrefix = true
    )

    macro(expression = "BGFX_STATE_BLEND_FUNC_RT_x(_src, _dst) << 11")..uint64_t(
        "BGFX_STATE_BLEND_FUNC_RT_2",
        uint64_t("_src"),
        uint64_t("_dst"),
        noPrefix = true
    )

    macro(expression = "BGFX_STATE_BLEND_FUNC_RT_x(_src, _dst) << 22")..uint64_t(
        "BGFX_STATE_BLEND_FUNC_RT_3",
        uint64_t("_src"),
        uint64_t("_dst"),
        noPrefix = true
    )

    macro(expression = "BGFX_STATE_BLEND_FUNC_RT_xE(_src, _dst, _equation) << 0")..uint64_t(
        "BGFX_STATE_BLEND_FUNC_RT_1E",
        uint64_t("_src"),
        uint64_t("_dst"),
        uint64_t("_equation"),
        noPrefix = true
    )

    macro(expression = "BGFX_STATE_BLEND_FUNC_RT_xE(_src, _dst, _equation) << 11")..uint64_t(
        "BGFX_STATE_BLEND_FUNC_RT_2E",
        uint64_t("_src"),
        uint64_t("_dst"),
        uint64_t("_equation"),
        noPrefix = true
    )

    macro(expression = "BGFX_STATE_BLEND_FUNC_RT_xE(_src, _dst, _equation) << 22")..uint64_t(
        "BGFX_STATE_BLEND_FUNC_RT_3E",
        uint64_t("_src"),
        uint64_t("_dst"),
        uint64_t("_equation"),
        noPrefix = true
    )

    macro(expression = "(_ref << BGFX_STENCIL_FUNC_REF_SHIFT) & BGFX_STENCIL_FUNC_REF_MASK")..uint32_t(
        "BGFX_STENCIL_FUNC_REF",
        uint32_t("_ref"),
        noPrefix = true
    )

    macro(expression = "(_mask << BGFX_STENCIL_FUNC_RMASK_SHIFT) & BGFX_STENCIL_FUNC_RMASK_MASK")..uint32_t(
        "BGFX_STENCIL_FUNC_RMASK",
        uint32_t("_mask"),
        noPrefix = true
    )

    macro(expression = "((long)_count << BGFX_TEXTURE_MIP_COUNT_SHIFT) & BGFX_TEXTURE_MIP_COUNT_MASK")..uint64_t(
        "BGFX_TEXTURE_MIP_COUNT",
        uint32_t("_count"),
        noPrefix = true
    )

    macro(expression = "(_index << BGFX_SAMPLER_BORDER_COLOR_SHIFT) & BGFX_SAMPLER_BORDER_COLOR_MASK")..uint32_t(
        "BGFX_SAMPLER_BORDER_COLOR",
        uint32_t("_index"),
        noPrefix = true
    )

    macro(expression = "Short.toUnsignedInt(h) != 0xFFFF")..bool(
        "BGFX_HANDLE_IS_VALID",
        uint16_t("h"),
        noPrefix = true
    )
}