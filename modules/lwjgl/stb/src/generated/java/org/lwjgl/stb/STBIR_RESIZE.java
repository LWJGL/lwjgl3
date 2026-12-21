/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct STBIR_RESIZE {
 *     void * user_data;
 *     void const * input_pixels;
 *     int input_w;
 *     int input_h;
 *     stbir_real input_s0;
 *     stbir_real input_t0;
 *     stbir_real input_s1;
 *     stbir_real input_t1;
 *     int input_s_n0;
 *     int input_s_n1;
 *     int input_s_d;
 *     int input_t_n0;
 *     int input_t_n1;
 *     int input_t_d;
 *     {@link STBIRInputCallback stbir_input_callback *} input_cb;
 *     void * output_pixels;
 *     int output_w;
 *     int output_h;
 *     int output_subx;
 *     int output_suby;
 *     int output_subw;
 *     int output_subh;
 *     {@link STBIROutputCallback stbir_output_callback *} output_cb;
 *     stbir_int64 input_stride_in_bytes;
 *     stbir_int64 output_stride_in_bytes;
 *     int splits;
 *     int fast_alpha;
 *     int needs_rebuild;
 *     int called_alloc;
 *     stbir_pixel_layout input_pixel_layout_public;
 *     stbir_pixel_layout output_pixel_layout_public;
 *     stbir_datatype input_data_type;
 *     stbir_datatype output_data_type;
 *     stbir_filter horizontal_filter;
 *     stbir_filter vertical_filter;
 *     stbir_edge horizontal_edge;
 *     stbir_edge vertical_edge;
 *     {@link STBIRKernelCallback stbir__kernel_callback *} horizontal_filter_kernel;
 *     {@link STBIRSupportCallback stbir__support_callback *} horizontal_filter_support;
 *     {@link STBIRKernelCallback stbir__kernel_callback *} vertical_filter_kernel;
 *     {@link STBIRSupportCallback stbir__support_callback *} vertical_filter_support;
 *     {@link STBIRKernelCallbackNew stbir__kernel_callback_new *} horizontal_filter_kernel_new;
 *     {@link STBIRSupportCallbackNew stbir__support_callback_new *} horizontal_filter_support_new;
 *     {@link STBIRRadiusCallbackNew stbir__radius_callback_new *} horizontal_filter_radius;
 *     {@link STBIRKernelCallbackNew stbir__kernel_callback_new *} vertical_filter_kernel_new;
 *     {@link STBIRSupportCallbackNew stbir__support_callback_new *} vertical_filter_support_new;
 *     {@link STBIRRadiusCallbackNew stbir__radius_callback_new *} vertical_filter_radius;
 *     stbir__info * samplers;
 * }</code></pre>
 */
public class STBIR_RESIZE extends Struct<STBIR_RESIZE> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        USER_DATA,
        INPUT_PIXELS,
        INPUT_W,
        INPUT_H,
        INPUT_S0,
        INPUT_T0,
        INPUT_S1,
        INPUT_T1,
        INPUT_S_N0,
        INPUT_S_N1,
        INPUT_S_D,
        INPUT_T_N0,
        INPUT_T_N1,
        INPUT_T_D,
        INPUT_CB,
        OUTPUT_PIXELS,
        OUTPUT_W,
        OUTPUT_H,
        OUTPUT_SUBX,
        OUTPUT_SUBY,
        OUTPUT_SUBW,
        OUTPUT_SUBH,
        OUTPUT_CB,
        INPUT_STRIDE_IN_BYTES,
        OUTPUT_STRIDE_IN_BYTES,
        SPLITS,
        FAST_ALPHA,
        NEEDS_REBUILD,
        CALLED_ALLOC,
        INPUT_PIXEL_LAYOUT_PUBLIC,
        OUTPUT_PIXEL_LAYOUT_PUBLIC,
        INPUT_DATA_TYPE,
        OUTPUT_DATA_TYPE,
        HORIZONTAL_FILTER,
        VERTICAL_FILTER,
        HORIZONTAL_EDGE,
        VERTICAL_EDGE,
        HORIZONTAL_FILTER_KERNEL,
        HORIZONTAL_FILTER_SUPPORT,
        VERTICAL_FILTER_KERNEL,
        VERTICAL_FILTER_SUPPORT,
        HORIZONTAL_FILTER_KERNEL_NEW,
        HORIZONTAL_FILTER_SUPPORT_NEW,
        HORIZONTAL_FILTER_RADIUS,
        VERTICAL_FILTER_KERNEL_NEW,
        VERTICAL_FILTER_SUPPORT_NEW,
        VERTICAL_FILTER_RADIUS,
        SAMPLERS;

    static {
        java.util.Objects.requireNonNull(STBIRInputCallback.$);
        java.util.Objects.requireNonNull(STBIROutputCallback.$);
        java.util.Objects.requireNonNull(STBIRKernelCallback.$);
        java.util.Objects.requireNonNull(STBIRSupportCallback.$);
        java.util.Objects.requireNonNull(STBIRKernelCallbackNew.$);
        java.util.Objects.requireNonNull(STBIRSupportCallbackNew.$);
        java.util.Objects.requireNonNull(STBIRRadiusCallbackNew.$);

        var layout = __struct(
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(8),
            __member(8),
            __member(8),
            __member(8),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(POINTER_SIZE),
            __member(8),
            __member(8),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        USER_DATA = layout.offsetof(0);
        INPUT_PIXELS = layout.offsetof(1);
        INPUT_W = layout.offsetof(2);
        INPUT_H = layout.offsetof(3);
        INPUT_S0 = layout.offsetof(4);
        INPUT_T0 = layout.offsetof(5);
        INPUT_S1 = layout.offsetof(6);
        INPUT_T1 = layout.offsetof(7);
        INPUT_S_N0 = layout.offsetof(8);
        INPUT_S_N1 = layout.offsetof(9);
        INPUT_S_D = layout.offsetof(10);
        INPUT_T_N0 = layout.offsetof(11);
        INPUT_T_N1 = layout.offsetof(12);
        INPUT_T_D = layout.offsetof(13);
        INPUT_CB = layout.offsetof(14);
        OUTPUT_PIXELS = layout.offsetof(15);
        OUTPUT_W = layout.offsetof(16);
        OUTPUT_H = layout.offsetof(17);
        OUTPUT_SUBX = layout.offsetof(18);
        OUTPUT_SUBY = layout.offsetof(19);
        OUTPUT_SUBW = layout.offsetof(20);
        OUTPUT_SUBH = layout.offsetof(21);
        OUTPUT_CB = layout.offsetof(22);
        INPUT_STRIDE_IN_BYTES = layout.offsetof(23);
        OUTPUT_STRIDE_IN_BYTES = layout.offsetof(24);
        SPLITS = layout.offsetof(25);
        FAST_ALPHA = layout.offsetof(26);
        NEEDS_REBUILD = layout.offsetof(27);
        CALLED_ALLOC = layout.offsetof(28);
        INPUT_PIXEL_LAYOUT_PUBLIC = layout.offsetof(29);
        OUTPUT_PIXEL_LAYOUT_PUBLIC = layout.offsetof(30);
        INPUT_DATA_TYPE = layout.offsetof(31);
        OUTPUT_DATA_TYPE = layout.offsetof(32);
        HORIZONTAL_FILTER = layout.offsetof(33);
        VERTICAL_FILTER = layout.offsetof(34);
        HORIZONTAL_EDGE = layout.offsetof(35);
        VERTICAL_EDGE = layout.offsetof(36);
        HORIZONTAL_FILTER_KERNEL = layout.offsetof(37);
        HORIZONTAL_FILTER_SUPPORT = layout.offsetof(38);
        VERTICAL_FILTER_KERNEL = layout.offsetof(39);
        VERTICAL_FILTER_SUPPORT = layout.offsetof(40);
        HORIZONTAL_FILTER_KERNEL_NEW = layout.offsetof(41);
        HORIZONTAL_FILTER_SUPPORT_NEW = layout.offsetof(42);
        HORIZONTAL_FILTER_RADIUS = layout.offsetof(43);
        VERTICAL_FILTER_KERNEL_NEW = layout.offsetof(44);
        VERTICAL_FILTER_SUPPORT_NEW = layout.offsetof(45);
        VERTICAL_FILTER_RADIUS = layout.offsetof(46);
        SAMPLERS = layout.offsetof(47);
    }

    protected STBIR_RESIZE(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected STBIR_RESIZE create(long address, @Nullable ByteBuffer container) {
        return new STBIR_RESIZE(address, container);
    }

    /**
     * Creates a {@code STBIR_RESIZE} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public STBIR_RESIZE(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code user_data} field. */
    public @NativeType("void *") long user_data() { return nuser_data(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code input_pixels} field. */
    public @NativeType("void const *") ByteBuffer input_pixels(int capacity) { return ninput_pixels(address(), capacity); }
    /** @return the value of the {@code input_w} field. */
    public int input_w() { return ninput_w(address()); }
    /** @return the value of the {@code input_h} field. */
    public int input_h() { return ninput_h(address()); }
    /** @return the value of the {@code input_s0} field. */
    public @NativeType("stbir_real") double input_s0() { return ninput_s0(address()); }
    /** @return the value of the {@code input_t0} field. */
    public @NativeType("stbir_real") double input_t0() { return ninput_t0(address()); }
    /** @return the value of the {@code input_s1} field. */
    public @NativeType("stbir_real") double input_s1() { return ninput_s1(address()); }
    /** @return the value of the {@code input_t1} field. */
    public @NativeType("stbir_real") double input_t1() { return ninput_t1(address()); }
    /** @return the value of the {@code input_s_n0} field. */
    public int input_s_n0() { return ninput_s_n0(address()); }
    /** @return the value of the {@code input_s_n1} field. */
    public int input_s_n1() { return ninput_s_n1(address()); }
    /** @return the value of the {@code input_s_d} field. */
    public int input_s_d() { return ninput_s_d(address()); }
    /** @return the value of the {@code input_t_n0} field. */
    public int input_t_n0() { return ninput_t_n0(address()); }
    /** @return the value of the {@code input_t_n1} field. */
    public int input_t_n1() { return ninput_t_n1(address()); }
    /** @return the value of the {@code input_t_d} field. */
    public int input_t_d() { return ninput_t_d(address()); }
    /** @return the value of the {@code input_cb} field. */
    public @Nullable @NativeType("stbir_input_callback *") STBIRInputCallback input_cb() { return ninput_cb(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code output_pixels} field. */
    public @Nullable @NativeType("void *") ByteBuffer output_pixels(int capacity) { return noutput_pixels(address(), capacity); }
    /** @return the value of the {@code output_w} field. */
    public int output_w() { return noutput_w(address()); }
    /** @return the value of the {@code output_h} field. */
    public int output_h() { return noutput_h(address()); }
    /** @return the value of the {@code output_subx} field. */
    public int output_subx() { return noutput_subx(address()); }
    /** @return the value of the {@code output_suby} field. */
    public int output_suby() { return noutput_suby(address()); }
    /** @return the value of the {@code output_subw} field. */
    public int output_subw() { return noutput_subw(address()); }
    /** @return the value of the {@code output_subh} field. */
    public int output_subh() { return noutput_subh(address()); }
    /** @return the value of the {@code output_cb} field. */
    public @Nullable @NativeType("stbir_output_callback *") STBIROutputCallback output_cb() { return noutput_cb(address()); }
    /** @return the value of the {@code input_stride_in_bytes} field. */
    public @NativeType("stbir_int64") long input_stride_in_bytes() { return ninput_stride_in_bytes(address()); }
    /** @return the value of the {@code output_stride_in_bytes} field. */
    public @NativeType("stbir_int64") long output_stride_in_bytes() { return noutput_stride_in_bytes(address()); }
    /** @return the value of the {@code splits} field. */
    public int splits() { return nsplits(address()); }
    /** @return the value of the {@code fast_alpha} field. */
    public @NativeType("int") boolean fast_alpha() { return nfast_alpha(address()) != 0; }
    /** @return the value of the {@code needs_rebuild} field. */
    public @NativeType("int") boolean needs_rebuild() { return nneeds_rebuild(address()) != 0; }
    /** @return the value of the {@code called_alloc} field. */
    public @NativeType("int") boolean called_alloc() { return ncalled_alloc(address()) != 0; }
    /** @return the value of the {@code input_pixel_layout_public} field. */
    public @NativeType("stbir_pixel_layout") int input_pixel_layout_public() { return ninput_pixel_layout_public(address()); }
    /** @return the value of the {@code output_pixel_layout_public} field. */
    public @NativeType("stbir_pixel_layout") int output_pixel_layout_public() { return noutput_pixel_layout_public(address()); }
    /** @return the value of the {@code input_data_type} field. */
    public @NativeType("stbir_datatype") int input_data_type() { return ninput_data_type(address()); }
    /** @return the value of the {@code output_data_type} field. */
    public @NativeType("stbir_datatype") int output_data_type() { return noutput_data_type(address()); }
    /** @return the value of the {@code horizontal_filter} field. */
    public @NativeType("stbir_filter") int horizontal_filter() { return nhorizontal_filter(address()); }
    /** @return the value of the {@code vertical_filter} field. */
    public @NativeType("stbir_filter") int vertical_filter() { return nvertical_filter(address()); }
    /** @return the value of the {@code horizontal_edge} field. */
    public @NativeType("stbir_edge") int horizontal_edge() { return nhorizontal_edge(address()); }
    /** @return the value of the {@code vertical_edge} field. */
    public @NativeType("stbir_edge") int vertical_edge() { return nvertical_edge(address()); }
    /** @return the value of the {@code horizontal_filter_kernel} field. */
    public @Nullable @NativeType("stbir__kernel_callback *") STBIRKernelCallback horizontal_filter_kernel() { return nhorizontal_filter_kernel(address()); }
    /** @return the value of the {@code horizontal_filter_support} field. */
    public @Nullable @NativeType("stbir__support_callback *") STBIRSupportCallback horizontal_filter_support() { return nhorizontal_filter_support(address()); }
    /** @return the value of the {@code vertical_filter_kernel} field. */
    public @Nullable @NativeType("stbir__kernel_callback *") STBIRKernelCallback vertical_filter_kernel() { return nvertical_filter_kernel(address()); }
    /** @return the value of the {@code vertical_filter_support} field. */
    public @Nullable @NativeType("stbir__support_callback *") STBIRSupportCallback vertical_filter_support() { return nvertical_filter_support(address()); }
    /** @return the value of the {@code horizontal_filter_kernel_new} field. */
    public @Nullable @NativeType("stbir__kernel_callback_new *") STBIRKernelCallbackNew horizontal_filter_kernel_new() { return nhorizontal_filter_kernel_new(address()); }
    /** @return the value of the {@code horizontal_filter_support_new} field. */
    public @Nullable @NativeType("stbir__support_callback_new *") STBIRSupportCallbackNew horizontal_filter_support_new() { return nhorizontal_filter_support_new(address()); }
    /** @return the value of the {@code horizontal_filter_radius} field. */
    public @Nullable @NativeType("stbir__radius_callback_new *") STBIRRadiusCallbackNew horizontal_filter_radius() { return nhorizontal_filter_radius(address()); }
    /** @return the value of the {@code vertical_filter_kernel_new} field. */
    public @Nullable @NativeType("stbir__kernel_callback_new *") STBIRKernelCallbackNew vertical_filter_kernel_new() { return nvertical_filter_kernel_new(address()); }
    /** @return the value of the {@code vertical_filter_support_new} field. */
    public @Nullable @NativeType("stbir__support_callback_new *") STBIRSupportCallbackNew vertical_filter_support_new() { return nvertical_filter_support_new(address()); }
    /** @return the value of the {@code vertical_filter_radius} field. */
    public @Nullable @NativeType("stbir__radius_callback_new *") STBIRRadiusCallbackNew vertical_filter_radius() { return nvertical_filter_radius(address()); }
    /** @return the value of the {@code samplers} field. */
    public @NativeType("stbir__info *") long samplers() { return nsamplers(address()); }

    /** Sets the specified value to the {@code user_data} field. */
    public STBIR_RESIZE user_data(@NativeType("void *") long value) { nuser_data(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code input_pixels} field. */
    public STBIR_RESIZE input_pixels(@NativeType("void const *") ByteBuffer value) { ninput_pixels(address(), value); return this; }
    /** Sets the specified value to the {@code input_w} field. */
    public STBIR_RESIZE input_w(int value) { ninput_w(address(), value); return this; }
    /** Sets the specified value to the {@code input_h} field. */
    public STBIR_RESIZE input_h(int value) { ninput_h(address(), value); return this; }
    /** Sets the specified value to the {@code input_s0} field. */
    public STBIR_RESIZE input_s0(@NativeType("stbir_real") double value) { ninput_s0(address(), value); return this; }
    /** Sets the specified value to the {@code input_t0} field. */
    public STBIR_RESIZE input_t0(@NativeType("stbir_real") double value) { ninput_t0(address(), value); return this; }
    /** Sets the specified value to the {@code input_s1} field. */
    public STBIR_RESIZE input_s1(@NativeType("stbir_real") double value) { ninput_s1(address(), value); return this; }
    /** Sets the specified value to the {@code input_t1} field. */
    public STBIR_RESIZE input_t1(@NativeType("stbir_real") double value) { ninput_t1(address(), value); return this; }
    /** Sets the specified value to the {@code input_s_n0} field. */
    public STBIR_RESIZE input_s_n0(int value) { ninput_s_n0(address(), value); return this; }
    /** Sets the specified value to the {@code input_s_n1} field. */
    public STBIR_RESIZE input_s_n1(int value) { ninput_s_n1(address(), value); return this; }
    /** Sets the specified value to the {@code input_s_d} field. */
    public STBIR_RESIZE input_s_d(int value) { ninput_s_d(address(), value); return this; }
    /** Sets the specified value to the {@code input_t_n0} field. */
    public STBIR_RESIZE input_t_n0(int value) { ninput_t_n0(address(), value); return this; }
    /** Sets the specified value to the {@code input_t_n1} field. */
    public STBIR_RESIZE input_t_n1(int value) { ninput_t_n1(address(), value); return this; }
    /** Sets the specified value to the {@code input_t_d} field. */
    public STBIR_RESIZE input_t_d(int value) { ninput_t_d(address(), value); return this; }
    /** Sets the specified value to the {@code input_cb} field. */
    public STBIR_RESIZE input_cb(@Nullable @NativeType("stbir_input_callback *") STBIRInputCallback value) { ninput_cb(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code output_pixels} field. */
    public STBIR_RESIZE output_pixels(@Nullable @NativeType("void *") ByteBuffer value) { noutput_pixels(address(), value); return this; }
    /** Sets the specified value to the {@code output_w} field. */
    public STBIR_RESIZE output_w(int value) { noutput_w(address(), value); return this; }
    /** Sets the specified value to the {@code output_h} field. */
    public STBIR_RESIZE output_h(int value) { noutput_h(address(), value); return this; }
    /** Sets the specified value to the {@code output_subx} field. */
    public STBIR_RESIZE output_subx(int value) { noutput_subx(address(), value); return this; }
    /** Sets the specified value to the {@code output_suby} field. */
    public STBIR_RESIZE output_suby(int value) { noutput_suby(address(), value); return this; }
    /** Sets the specified value to the {@code output_subw} field. */
    public STBIR_RESIZE output_subw(int value) { noutput_subw(address(), value); return this; }
    /** Sets the specified value to the {@code output_subh} field. */
    public STBIR_RESIZE output_subh(int value) { noutput_subh(address(), value); return this; }
    /** Sets the specified value to the {@code output_cb} field. */
    public STBIR_RESIZE output_cb(@Nullable @NativeType("stbir_output_callback *") STBIROutputCallback value) { noutput_cb(address(), value); return this; }
    /** Sets the specified value to the {@code input_stride_in_bytes} field. */
    public STBIR_RESIZE input_stride_in_bytes(@NativeType("stbir_int64") long value) { ninput_stride_in_bytes(address(), value); return this; }
    /** Sets the specified value to the {@code output_stride_in_bytes} field. */
    public STBIR_RESIZE output_stride_in_bytes(@NativeType("stbir_int64") long value) { noutput_stride_in_bytes(address(), value); return this; }
    /** Sets the specified value to the {@code splits} field. */
    public STBIR_RESIZE splits(int value) { nsplits(address(), value); return this; }
    /** Sets the specified value to the {@code fast_alpha} field. */
    public STBIR_RESIZE fast_alpha(@NativeType("int") boolean value) { nfast_alpha(address(), value ? 1 : 0); return this; }
    /** Sets the specified value to the {@code needs_rebuild} field. */
    public STBIR_RESIZE needs_rebuild(@NativeType("int") boolean value) { nneeds_rebuild(address(), value ? 1 : 0); return this; }
    /** Sets the specified value to the {@code called_alloc} field. */
    public STBIR_RESIZE called_alloc(@NativeType("int") boolean value) { ncalled_alloc(address(), value ? 1 : 0); return this; }
    /** Sets the specified value to the {@code input_pixel_layout_public} field. */
    public STBIR_RESIZE input_pixel_layout_public(@NativeType("stbir_pixel_layout") int value) { ninput_pixel_layout_public(address(), value); return this; }
    /** Sets the specified value to the {@code output_pixel_layout_public} field. */
    public STBIR_RESIZE output_pixel_layout_public(@NativeType("stbir_pixel_layout") int value) { noutput_pixel_layout_public(address(), value); return this; }
    /** Sets the specified value to the {@code input_data_type} field. */
    public STBIR_RESIZE input_data_type(@NativeType("stbir_datatype") int value) { ninput_data_type(address(), value); return this; }
    /** Sets the specified value to the {@code output_data_type} field. */
    public STBIR_RESIZE output_data_type(@NativeType("stbir_datatype") int value) { noutput_data_type(address(), value); return this; }
    /** Sets the specified value to the {@code horizontal_filter} field. */
    public STBIR_RESIZE horizontal_filter(@NativeType("stbir_filter") int value) { nhorizontal_filter(address(), value); return this; }
    /** Sets the specified value to the {@code vertical_filter} field. */
    public STBIR_RESIZE vertical_filter(@NativeType("stbir_filter") int value) { nvertical_filter(address(), value); return this; }
    /** Sets the specified value to the {@code horizontal_edge} field. */
    public STBIR_RESIZE horizontal_edge(@NativeType("stbir_edge") int value) { nhorizontal_edge(address(), value); return this; }
    /** Sets the specified value to the {@code vertical_edge} field. */
    public STBIR_RESIZE vertical_edge(@NativeType("stbir_edge") int value) { nvertical_edge(address(), value); return this; }
    /** Sets the specified value to the {@code horizontal_filter_kernel} field. */
    public STBIR_RESIZE horizontal_filter_kernel(@Nullable @NativeType("stbir__kernel_callback *") STBIRKernelCallback value) { nhorizontal_filter_kernel(address(), value); return this; }
    /** Sets the specified value to the {@code horizontal_filter_support} field. */
    public STBIR_RESIZE horizontal_filter_support(@Nullable @NativeType("stbir__support_callback *") STBIRSupportCallback value) { nhorizontal_filter_support(address(), value); return this; }
    /** Sets the specified value to the {@code vertical_filter_kernel} field. */
    public STBIR_RESIZE vertical_filter_kernel(@Nullable @NativeType("stbir__kernel_callback *") STBIRKernelCallback value) { nvertical_filter_kernel(address(), value); return this; }
    /** Sets the specified value to the {@code vertical_filter_support} field. */
    public STBIR_RESIZE vertical_filter_support(@Nullable @NativeType("stbir__support_callback *") STBIRSupportCallback value) { nvertical_filter_support(address(), value); return this; }
    /** Sets the specified value to the {@code horizontal_filter_kernel_new} field. */
    public STBIR_RESIZE horizontal_filter_kernel_new(@Nullable @NativeType("stbir__kernel_callback_new *") STBIRKernelCallbackNew value) { nhorizontal_filter_kernel_new(address(), value); return this; }
    /** Sets the specified value to the {@code horizontal_filter_support_new} field. */
    public STBIR_RESIZE horizontal_filter_support_new(@Nullable @NativeType("stbir__support_callback_new *") STBIRSupportCallbackNew value) { nhorizontal_filter_support_new(address(), value); return this; }
    /** Sets the specified value to the {@code horizontal_filter_radius} field. */
    public STBIR_RESIZE horizontal_filter_radius(@Nullable @NativeType("stbir__radius_callback_new *") STBIRRadiusCallbackNew value) { nhorizontal_filter_radius(address(), value); return this; }
    /** Sets the specified value to the {@code vertical_filter_kernel_new} field. */
    public STBIR_RESIZE vertical_filter_kernel_new(@Nullable @NativeType("stbir__kernel_callback_new *") STBIRKernelCallbackNew value) { nvertical_filter_kernel_new(address(), value); return this; }
    /** Sets the specified value to the {@code vertical_filter_support_new} field. */
    public STBIR_RESIZE vertical_filter_support_new(@Nullable @NativeType("stbir__support_callback_new *") STBIRSupportCallbackNew value) { nvertical_filter_support_new(address(), value); return this; }
    /** Sets the specified value to the {@code vertical_filter_radius} field. */
    public STBIR_RESIZE vertical_filter_radius(@Nullable @NativeType("stbir__radius_callback_new *") STBIRRadiusCallbackNew value) { nvertical_filter_radius(address(), value); return this; }
    /** Sets the specified value to the {@code samplers} field. */
    public STBIR_RESIZE samplers(@NativeType("stbir__info *") long value) { nsamplers(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public STBIR_RESIZE set(
        long user_data,
        ByteBuffer input_pixels,
        int input_w,
        int input_h,
        double input_s0,
        double input_t0,
        double input_s1,
        double input_t1,
        int input_s_n0,
        int input_s_n1,
        int input_s_d,
        int input_t_n0,
        int input_t_n1,
        int input_t_d,
        @Nullable STBIRInputCallback input_cb,
        @Nullable ByteBuffer output_pixels,
        int output_w,
        int output_h,
        int output_subx,
        int output_suby,
        int output_subw,
        int output_subh,
        @Nullable STBIROutputCallback output_cb,
        long input_stride_in_bytes,
        long output_stride_in_bytes,
        int splits,
        boolean fast_alpha,
        boolean needs_rebuild,
        boolean called_alloc,
        int input_pixel_layout_public,
        int output_pixel_layout_public,
        int input_data_type,
        int output_data_type,
        int horizontal_filter,
        int vertical_filter,
        int horizontal_edge,
        int vertical_edge,
        @Nullable STBIRKernelCallback horizontal_filter_kernel,
        @Nullable STBIRSupportCallback horizontal_filter_support,
        @Nullable STBIRKernelCallback vertical_filter_kernel,
        @Nullable STBIRSupportCallback vertical_filter_support,
        @Nullable STBIRKernelCallbackNew horizontal_filter_kernel_new,
        @Nullable STBIRSupportCallbackNew horizontal_filter_support_new,
        @Nullable STBIRRadiusCallbackNew horizontal_filter_radius,
        @Nullable STBIRKernelCallbackNew vertical_filter_kernel_new,
        @Nullable STBIRSupportCallbackNew vertical_filter_support_new,
        @Nullable STBIRRadiusCallbackNew vertical_filter_radius,
        long samplers
    ) {
        user_data(user_data);
        input_pixels(input_pixels);
        input_w(input_w);
        input_h(input_h);
        input_s0(input_s0);
        input_t0(input_t0);
        input_s1(input_s1);
        input_t1(input_t1);
        input_s_n0(input_s_n0);
        input_s_n1(input_s_n1);
        input_s_d(input_s_d);
        input_t_n0(input_t_n0);
        input_t_n1(input_t_n1);
        input_t_d(input_t_d);
        input_cb(input_cb);
        output_pixels(output_pixels);
        output_w(output_w);
        output_h(output_h);
        output_subx(output_subx);
        output_suby(output_suby);
        output_subw(output_subw);
        output_subh(output_subh);
        output_cb(output_cb);
        input_stride_in_bytes(input_stride_in_bytes);
        output_stride_in_bytes(output_stride_in_bytes);
        splits(splits);
        fast_alpha(fast_alpha);
        needs_rebuild(needs_rebuild);
        called_alloc(called_alloc);
        input_pixel_layout_public(input_pixel_layout_public);
        output_pixel_layout_public(output_pixel_layout_public);
        input_data_type(input_data_type);
        output_data_type(output_data_type);
        horizontal_filter(horizontal_filter);
        vertical_filter(vertical_filter);
        horizontal_edge(horizontal_edge);
        vertical_edge(vertical_edge);
        horizontal_filter_kernel(horizontal_filter_kernel);
        horizontal_filter_support(horizontal_filter_support);
        vertical_filter_kernel(vertical_filter_kernel);
        vertical_filter_support(vertical_filter_support);
        horizontal_filter_kernel_new(horizontal_filter_kernel_new);
        horizontal_filter_support_new(horizontal_filter_support_new);
        horizontal_filter_radius(horizontal_filter_radius);
        vertical_filter_kernel_new(vertical_filter_kernel_new);
        vertical_filter_support_new(vertical_filter_support_new);
        vertical_filter_radius(vertical_filter_radius);
        samplers(samplers);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public STBIR_RESIZE set(STBIR_RESIZE src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code STBIR_RESIZE} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static STBIR_RESIZE malloc() {
        return new STBIR_RESIZE(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code STBIR_RESIZE} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static STBIR_RESIZE calloc() {
        return new STBIR_RESIZE(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code STBIR_RESIZE} instance allocated with {@link BufferUtils}. */
    public static STBIR_RESIZE create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new STBIR_RESIZE(memAddress(container), container);
    }

    /** Returns a new {@code STBIR_RESIZE} instance for the specified memory address. */
    public static STBIR_RESIZE create(long address) {
        return new STBIR_RESIZE(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable STBIR_RESIZE createSafe(long address) {
        return address == NULL ? null : new STBIR_RESIZE(address, null);
    }

    /**
     * Returns a new {@link STBIR_RESIZE.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static STBIR_RESIZE.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link STBIR_RESIZE.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static STBIR_RESIZE.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link STBIR_RESIZE.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static STBIR_RESIZE.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link STBIR_RESIZE.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static STBIR_RESIZE.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static STBIR_RESIZE.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code STBIR_RESIZE} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static STBIR_RESIZE malloc(MemoryStack stack) {
        return new STBIR_RESIZE(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code STBIR_RESIZE} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static STBIR_RESIZE calloc(MemoryStack stack) {
        return new STBIR_RESIZE(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link STBIR_RESIZE.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static STBIR_RESIZE.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link STBIR_RESIZE.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static STBIR_RESIZE.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #user_data() user_data}. */
    public static long nuser_data(long struct) { return memGetAddress(struct + STBIR_RESIZE.USER_DATA); }
    /** Unsafe version of {@link #input_pixels(int) input_pixels}. */
    public static ByteBuffer ninput_pixels(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + STBIR_RESIZE.INPUT_PIXELS), capacity); }
    /** Unsafe version of {@link #input_w() input_w}. */
    public static int ninput_w(long struct) { return memGetInt(struct + STBIR_RESIZE.INPUT_W); }
    /** Unsafe version of {@link #input_h() input_h}. */
    public static int ninput_h(long struct) { return memGetInt(struct + STBIR_RESIZE.INPUT_H); }
    /** Unsafe version of {@link #input_s0() input_s0}. */
    public static double ninput_s0(long struct) { return memGetDouble(struct + STBIR_RESIZE.INPUT_S0); }
    /** Unsafe version of {@link #input_t0() input_t0}. */
    public static double ninput_t0(long struct) { return memGetDouble(struct + STBIR_RESIZE.INPUT_T0); }
    /** Unsafe version of {@link #input_s1() input_s1}. */
    public static double ninput_s1(long struct) { return memGetDouble(struct + STBIR_RESIZE.INPUT_S1); }
    /** Unsafe version of {@link #input_t1() input_t1}. */
    public static double ninput_t1(long struct) { return memGetDouble(struct + STBIR_RESIZE.INPUT_T1); }
    /** Unsafe version of {@link #input_s_n0() input_s_n0}. */
    public static int ninput_s_n0(long struct) { return memGetInt(struct + STBIR_RESIZE.INPUT_S_N0); }
    /** Unsafe version of {@link #input_s_n1() input_s_n1}. */
    public static int ninput_s_n1(long struct) { return memGetInt(struct + STBIR_RESIZE.INPUT_S_N1); }
    /** Unsafe version of {@link #input_s_d() input_s_d}. */
    public static int ninput_s_d(long struct) { return memGetInt(struct + STBIR_RESIZE.INPUT_S_D); }
    /** Unsafe version of {@link #input_t_n0() input_t_n0}. */
    public static int ninput_t_n0(long struct) { return memGetInt(struct + STBIR_RESIZE.INPUT_T_N0); }
    /** Unsafe version of {@link #input_t_n1() input_t_n1}. */
    public static int ninput_t_n1(long struct) { return memGetInt(struct + STBIR_RESIZE.INPUT_T_N1); }
    /** Unsafe version of {@link #input_t_d() input_t_d}. */
    public static int ninput_t_d(long struct) { return memGetInt(struct + STBIR_RESIZE.INPUT_T_D); }
    /** Unsafe version of {@link #input_cb() input_cb}. */
    public static @Nullable STBIRInputCallback ninput_cb(long struct) { return STBIRInputCallback.createSafe(memGetAddress(struct + STBIR_RESIZE.INPUT_CB)); }
    /** Unsafe version of {@link #output_pixels(int) output_pixels}. */
    public static @Nullable ByteBuffer noutput_pixels(long struct, int capacity) { return memByteBufferSafe(memGetAddress(struct + STBIR_RESIZE.OUTPUT_PIXELS), capacity); }
    /** Unsafe version of {@link #output_w() output_w}. */
    public static int noutput_w(long struct) { return memGetInt(struct + STBIR_RESIZE.OUTPUT_W); }
    /** Unsafe version of {@link #output_h() output_h}. */
    public static int noutput_h(long struct) { return memGetInt(struct + STBIR_RESIZE.OUTPUT_H); }
    /** Unsafe version of {@link #output_subx() output_subx}. */
    public static int noutput_subx(long struct) { return memGetInt(struct + STBIR_RESIZE.OUTPUT_SUBX); }
    /** Unsafe version of {@link #output_suby() output_suby}. */
    public static int noutput_suby(long struct) { return memGetInt(struct + STBIR_RESIZE.OUTPUT_SUBY); }
    /** Unsafe version of {@link #output_subw() output_subw}. */
    public static int noutput_subw(long struct) { return memGetInt(struct + STBIR_RESIZE.OUTPUT_SUBW); }
    /** Unsafe version of {@link #output_subh() output_subh}. */
    public static int noutput_subh(long struct) { return memGetInt(struct + STBIR_RESIZE.OUTPUT_SUBH); }
    /** Unsafe version of {@link #output_cb() output_cb}. */
    public static @Nullable STBIROutputCallback noutput_cb(long struct) { return STBIROutputCallback.createSafe(memGetAddress(struct + STBIR_RESIZE.OUTPUT_CB)); }
    /** Unsafe version of {@link #input_stride_in_bytes() input_stride_in_bytes}. */
    public static long ninput_stride_in_bytes(long struct) { return memGetLong(struct + STBIR_RESIZE.INPUT_STRIDE_IN_BYTES); }
    /** Unsafe version of {@link #output_stride_in_bytes() output_stride_in_bytes}. */
    public static long noutput_stride_in_bytes(long struct) { return memGetLong(struct + STBIR_RESIZE.OUTPUT_STRIDE_IN_BYTES); }
    /** Unsafe version of {@link #splits() splits}. */
    public static int nsplits(long struct) { return memGetInt(struct + STBIR_RESIZE.SPLITS); }
    /** Unsafe version of {@link #fast_alpha() fast_alpha}. */
    public static int nfast_alpha(long struct) { return memGetInt(struct + STBIR_RESIZE.FAST_ALPHA); }
    /** Unsafe version of {@link #needs_rebuild() needs_rebuild}. */
    public static int nneeds_rebuild(long struct) { return memGetInt(struct + STBIR_RESIZE.NEEDS_REBUILD); }
    /** Unsafe version of {@link #called_alloc() called_alloc}. */
    public static int ncalled_alloc(long struct) { return memGetInt(struct + STBIR_RESIZE.CALLED_ALLOC); }
    /** Unsafe version of {@link #input_pixel_layout_public() input_pixel_layout_public}. */
    public static int ninput_pixel_layout_public(long struct) { return memGetInt(struct + STBIR_RESIZE.INPUT_PIXEL_LAYOUT_PUBLIC); }
    /** Unsafe version of {@link #output_pixel_layout_public() output_pixel_layout_public}. */
    public static int noutput_pixel_layout_public(long struct) { return memGetInt(struct + STBIR_RESIZE.OUTPUT_PIXEL_LAYOUT_PUBLIC); }
    /** Unsafe version of {@link #input_data_type() input_data_type}. */
    public static int ninput_data_type(long struct) { return memGetInt(struct + STBIR_RESIZE.INPUT_DATA_TYPE); }
    /** Unsafe version of {@link #output_data_type() output_data_type}. */
    public static int noutput_data_type(long struct) { return memGetInt(struct + STBIR_RESIZE.OUTPUT_DATA_TYPE); }
    /** Unsafe version of {@link #horizontal_filter() horizontal_filter}. */
    public static int nhorizontal_filter(long struct) { return memGetInt(struct + STBIR_RESIZE.HORIZONTAL_FILTER); }
    /** Unsafe version of {@link #vertical_filter() vertical_filter}. */
    public static int nvertical_filter(long struct) { return memGetInt(struct + STBIR_RESIZE.VERTICAL_FILTER); }
    /** Unsafe version of {@link #horizontal_edge() horizontal_edge}. */
    public static int nhorizontal_edge(long struct) { return memGetInt(struct + STBIR_RESIZE.HORIZONTAL_EDGE); }
    /** Unsafe version of {@link #vertical_edge() vertical_edge}. */
    public static int nvertical_edge(long struct) { return memGetInt(struct + STBIR_RESIZE.VERTICAL_EDGE); }
    /** Unsafe version of {@link #horizontal_filter_kernel() horizontal_filter_kernel}. */
    public static @Nullable STBIRKernelCallback nhorizontal_filter_kernel(long struct) { return STBIRKernelCallback.createSafe(memGetAddress(struct + STBIR_RESIZE.HORIZONTAL_FILTER_KERNEL)); }
    /** Unsafe version of {@link #horizontal_filter_support() horizontal_filter_support}. */
    public static @Nullable STBIRSupportCallback nhorizontal_filter_support(long struct) { return STBIRSupportCallback.createSafe(memGetAddress(struct + STBIR_RESIZE.HORIZONTAL_FILTER_SUPPORT)); }
    /** Unsafe version of {@link #vertical_filter_kernel() vertical_filter_kernel}. */
    public static @Nullable STBIRKernelCallback nvertical_filter_kernel(long struct) { return STBIRKernelCallback.createSafe(memGetAddress(struct + STBIR_RESIZE.VERTICAL_FILTER_KERNEL)); }
    /** Unsafe version of {@link #vertical_filter_support() vertical_filter_support}. */
    public static @Nullable STBIRSupportCallback nvertical_filter_support(long struct) { return STBIRSupportCallback.createSafe(memGetAddress(struct + STBIR_RESIZE.VERTICAL_FILTER_SUPPORT)); }
    /** Unsafe version of {@link #horizontal_filter_kernel_new() horizontal_filter_kernel_new}. */
    public static @Nullable STBIRKernelCallbackNew nhorizontal_filter_kernel_new(long struct) { return STBIRKernelCallbackNew.createSafe(memGetAddress(struct + STBIR_RESIZE.HORIZONTAL_FILTER_KERNEL_NEW)); }
    /** Unsafe version of {@link #horizontal_filter_support_new() horizontal_filter_support_new}. */
    public static @Nullable STBIRSupportCallbackNew nhorizontal_filter_support_new(long struct) { return STBIRSupportCallbackNew.createSafe(memGetAddress(struct + STBIR_RESIZE.HORIZONTAL_FILTER_SUPPORT_NEW)); }
    /** Unsafe version of {@link #horizontal_filter_radius() horizontal_filter_radius}. */
    public static @Nullable STBIRRadiusCallbackNew nhorizontal_filter_radius(long struct) { return STBIRRadiusCallbackNew.createSafe(memGetAddress(struct + STBIR_RESIZE.HORIZONTAL_FILTER_RADIUS)); }
    /** Unsafe version of {@link #vertical_filter_kernel_new() vertical_filter_kernel_new}. */
    public static @Nullable STBIRKernelCallbackNew nvertical_filter_kernel_new(long struct) { return STBIRKernelCallbackNew.createSafe(memGetAddress(struct + STBIR_RESIZE.VERTICAL_FILTER_KERNEL_NEW)); }
    /** Unsafe version of {@link #vertical_filter_support_new() vertical_filter_support_new}. */
    public static @Nullable STBIRSupportCallbackNew nvertical_filter_support_new(long struct) { return STBIRSupportCallbackNew.createSafe(memGetAddress(struct + STBIR_RESIZE.VERTICAL_FILTER_SUPPORT_NEW)); }
    /** Unsafe version of {@link #vertical_filter_radius() vertical_filter_radius}. */
    public static @Nullable STBIRRadiusCallbackNew nvertical_filter_radius(long struct) { return STBIRRadiusCallbackNew.createSafe(memGetAddress(struct + STBIR_RESIZE.VERTICAL_FILTER_RADIUS)); }
    /** Unsafe version of {@link #samplers() samplers}. */
    public static long nsamplers(long struct) { return memGetAddress(struct + STBIR_RESIZE.SAMPLERS); }

    /** Unsafe version of {@link #user_data(long) user_data}. */
    public static void nuser_data(long struct, long value) { memPutAddress(struct + STBIR_RESIZE.USER_DATA, value); }
    /** Unsafe version of {@link #input_pixels(ByteBuffer) input_pixels}. */
    public static void ninput_pixels(long struct, ByteBuffer value) { memPutAddress(struct + STBIR_RESIZE.INPUT_PIXELS, memAddress(value)); }
    /** Unsafe version of {@link #input_w(int) input_w}. */
    public static void ninput_w(long struct, int value) { memPutInt(struct + STBIR_RESIZE.INPUT_W, value); }
    /** Unsafe version of {@link #input_h(int) input_h}. */
    public static void ninput_h(long struct, int value) { memPutInt(struct + STBIR_RESIZE.INPUT_H, value); }
    /** Unsafe version of {@link #input_s0(double) input_s0}. */
    public static void ninput_s0(long struct, double value) { memPutDouble(struct + STBIR_RESIZE.INPUT_S0, value); }
    /** Unsafe version of {@link #input_t0(double) input_t0}. */
    public static void ninput_t0(long struct, double value) { memPutDouble(struct + STBIR_RESIZE.INPUT_T0, value); }
    /** Unsafe version of {@link #input_s1(double) input_s1}. */
    public static void ninput_s1(long struct, double value) { memPutDouble(struct + STBIR_RESIZE.INPUT_S1, value); }
    /** Unsafe version of {@link #input_t1(double) input_t1}. */
    public static void ninput_t1(long struct, double value) { memPutDouble(struct + STBIR_RESIZE.INPUT_T1, value); }
    /** Unsafe version of {@link #input_s_n0(int) input_s_n0}. */
    public static void ninput_s_n0(long struct, int value) { memPutInt(struct + STBIR_RESIZE.INPUT_S_N0, value); }
    /** Unsafe version of {@link #input_s_n1(int) input_s_n1}. */
    public static void ninput_s_n1(long struct, int value) { memPutInt(struct + STBIR_RESIZE.INPUT_S_N1, value); }
    /** Unsafe version of {@link #input_s_d(int) input_s_d}. */
    public static void ninput_s_d(long struct, int value) { memPutInt(struct + STBIR_RESIZE.INPUT_S_D, value); }
    /** Unsafe version of {@link #input_t_n0(int) input_t_n0}. */
    public static void ninput_t_n0(long struct, int value) { memPutInt(struct + STBIR_RESIZE.INPUT_T_N0, value); }
    /** Unsafe version of {@link #input_t_n1(int) input_t_n1}. */
    public static void ninput_t_n1(long struct, int value) { memPutInt(struct + STBIR_RESIZE.INPUT_T_N1, value); }
    /** Unsafe version of {@link #input_t_d(int) input_t_d}. */
    public static void ninput_t_d(long struct, int value) { memPutInt(struct + STBIR_RESIZE.INPUT_T_D, value); }
    /** Unsafe version of {@link #input_cb(STBIRInputCallback) input_cb}. */
    public static void ninput_cb(long struct, @Nullable STBIRInputCallback value) { memPutAddress(struct + STBIR_RESIZE.INPUT_CB, memAddressSafe(value)); }
    /** Unsafe version of {@link #output_pixels(ByteBuffer) output_pixels}. */
    public static void noutput_pixels(long struct, @Nullable ByteBuffer value) { memPutAddress(struct + STBIR_RESIZE.OUTPUT_PIXELS, memAddressSafe(value)); }
    /** Unsafe version of {@link #output_w(int) output_w}. */
    public static void noutput_w(long struct, int value) { memPutInt(struct + STBIR_RESIZE.OUTPUT_W, value); }
    /** Unsafe version of {@link #output_h(int) output_h}. */
    public static void noutput_h(long struct, int value) { memPutInt(struct + STBIR_RESIZE.OUTPUT_H, value); }
    /** Unsafe version of {@link #output_subx(int) output_subx}. */
    public static void noutput_subx(long struct, int value) { memPutInt(struct + STBIR_RESIZE.OUTPUT_SUBX, value); }
    /** Unsafe version of {@link #output_suby(int) output_suby}. */
    public static void noutput_suby(long struct, int value) { memPutInt(struct + STBIR_RESIZE.OUTPUT_SUBY, value); }
    /** Unsafe version of {@link #output_subw(int) output_subw}. */
    public static void noutput_subw(long struct, int value) { memPutInt(struct + STBIR_RESIZE.OUTPUT_SUBW, value); }
    /** Unsafe version of {@link #output_subh(int) output_subh}. */
    public static void noutput_subh(long struct, int value) { memPutInt(struct + STBIR_RESIZE.OUTPUT_SUBH, value); }
    /** Unsafe version of {@link #output_cb(STBIROutputCallback) output_cb}. */
    public static void noutput_cb(long struct, @Nullable STBIROutputCallback value) { memPutAddress(struct + STBIR_RESIZE.OUTPUT_CB, memAddressSafe(value)); }
    /** Unsafe version of {@link #input_stride_in_bytes(long) input_stride_in_bytes}. */
    public static void ninput_stride_in_bytes(long struct, long value) { memPutLong(struct + STBIR_RESIZE.INPUT_STRIDE_IN_BYTES, value); }
    /** Unsafe version of {@link #output_stride_in_bytes(long) output_stride_in_bytes}. */
    public static void noutput_stride_in_bytes(long struct, long value) { memPutLong(struct + STBIR_RESIZE.OUTPUT_STRIDE_IN_BYTES, value); }
    /** Unsafe version of {@link #splits(int) splits}. */
    public static void nsplits(long struct, int value) { memPutInt(struct + STBIR_RESIZE.SPLITS, value); }
    /** Unsafe version of {@link #fast_alpha(boolean) fast_alpha}. */
    public static void nfast_alpha(long struct, int value) { memPutInt(struct + STBIR_RESIZE.FAST_ALPHA, value); }
    /** Unsafe version of {@link #needs_rebuild(boolean) needs_rebuild}. */
    public static void nneeds_rebuild(long struct, int value) { memPutInt(struct + STBIR_RESIZE.NEEDS_REBUILD, value); }
    /** Unsafe version of {@link #called_alloc(boolean) called_alloc}. */
    public static void ncalled_alloc(long struct, int value) { memPutInt(struct + STBIR_RESIZE.CALLED_ALLOC, value); }
    /** Unsafe version of {@link #input_pixel_layout_public(int) input_pixel_layout_public}. */
    public static void ninput_pixel_layout_public(long struct, int value) { memPutInt(struct + STBIR_RESIZE.INPUT_PIXEL_LAYOUT_PUBLIC, value); }
    /** Unsafe version of {@link #output_pixel_layout_public(int) output_pixel_layout_public}. */
    public static void noutput_pixel_layout_public(long struct, int value) { memPutInt(struct + STBIR_RESIZE.OUTPUT_PIXEL_LAYOUT_PUBLIC, value); }
    /** Unsafe version of {@link #input_data_type(int) input_data_type}. */
    public static void ninput_data_type(long struct, int value) { memPutInt(struct + STBIR_RESIZE.INPUT_DATA_TYPE, value); }
    /** Unsafe version of {@link #output_data_type(int) output_data_type}. */
    public static void noutput_data_type(long struct, int value) { memPutInt(struct + STBIR_RESIZE.OUTPUT_DATA_TYPE, value); }
    /** Unsafe version of {@link #horizontal_filter(int) horizontal_filter}. */
    public static void nhorizontal_filter(long struct, int value) { memPutInt(struct + STBIR_RESIZE.HORIZONTAL_FILTER, value); }
    /** Unsafe version of {@link #vertical_filter(int) vertical_filter}. */
    public static void nvertical_filter(long struct, int value) { memPutInt(struct + STBIR_RESIZE.VERTICAL_FILTER, value); }
    /** Unsafe version of {@link #horizontal_edge(int) horizontal_edge}. */
    public static void nhorizontal_edge(long struct, int value) { memPutInt(struct + STBIR_RESIZE.HORIZONTAL_EDGE, value); }
    /** Unsafe version of {@link #vertical_edge(int) vertical_edge}. */
    public static void nvertical_edge(long struct, int value) { memPutInt(struct + STBIR_RESIZE.VERTICAL_EDGE, value); }
    /** Unsafe version of {@link #horizontal_filter_kernel(STBIRKernelCallback) horizontal_filter_kernel}. */
    public static void nhorizontal_filter_kernel(long struct, @Nullable STBIRKernelCallback value) { memPutAddress(struct + STBIR_RESIZE.HORIZONTAL_FILTER_KERNEL, memAddressSafe(value)); }
    /** Unsafe version of {@link #horizontal_filter_support(STBIRSupportCallback) horizontal_filter_support}. */
    public static void nhorizontal_filter_support(long struct, @Nullable STBIRSupportCallback value) { memPutAddress(struct + STBIR_RESIZE.HORIZONTAL_FILTER_SUPPORT, memAddressSafe(value)); }
    /** Unsafe version of {@link #vertical_filter_kernel(STBIRKernelCallback) vertical_filter_kernel}. */
    public static void nvertical_filter_kernel(long struct, @Nullable STBIRKernelCallback value) { memPutAddress(struct + STBIR_RESIZE.VERTICAL_FILTER_KERNEL, memAddressSafe(value)); }
    /** Unsafe version of {@link #vertical_filter_support(STBIRSupportCallback) vertical_filter_support}. */
    public static void nvertical_filter_support(long struct, @Nullable STBIRSupportCallback value) { memPutAddress(struct + STBIR_RESIZE.VERTICAL_FILTER_SUPPORT, memAddressSafe(value)); }
    /** Unsafe version of {@link #horizontal_filter_kernel_new(STBIRKernelCallbackNew) horizontal_filter_kernel_new}. */
    public static void nhorizontal_filter_kernel_new(long struct, @Nullable STBIRKernelCallbackNew value) { memPutAddress(struct + STBIR_RESIZE.HORIZONTAL_FILTER_KERNEL_NEW, memAddressSafe(value)); }
    /** Unsafe version of {@link #horizontal_filter_support_new(STBIRSupportCallbackNew) horizontal_filter_support_new}. */
    public static void nhorizontal_filter_support_new(long struct, @Nullable STBIRSupportCallbackNew value) { memPutAddress(struct + STBIR_RESIZE.HORIZONTAL_FILTER_SUPPORT_NEW, memAddressSafe(value)); }
    /** Unsafe version of {@link #horizontal_filter_radius(STBIRRadiusCallbackNew) horizontal_filter_radius}. */
    public static void nhorizontal_filter_radius(long struct, @Nullable STBIRRadiusCallbackNew value) { memPutAddress(struct + STBIR_RESIZE.HORIZONTAL_FILTER_RADIUS, memAddressSafe(value)); }
    /** Unsafe version of {@link #vertical_filter_kernel_new(STBIRKernelCallbackNew) vertical_filter_kernel_new}. */
    public static void nvertical_filter_kernel_new(long struct, @Nullable STBIRKernelCallbackNew value) { memPutAddress(struct + STBIR_RESIZE.VERTICAL_FILTER_KERNEL_NEW, memAddressSafe(value)); }
    /** Unsafe version of {@link #vertical_filter_support_new(STBIRSupportCallbackNew) vertical_filter_support_new}. */
    public static void nvertical_filter_support_new(long struct, @Nullable STBIRSupportCallbackNew value) { memPutAddress(struct + STBIR_RESIZE.VERTICAL_FILTER_SUPPORT_NEW, memAddressSafe(value)); }
    /** Unsafe version of {@link #vertical_filter_radius(STBIRRadiusCallbackNew) vertical_filter_radius}. */
    public static void nvertical_filter_radius(long struct, @Nullable STBIRRadiusCallbackNew value) { memPutAddress(struct + STBIR_RESIZE.VERTICAL_FILTER_RADIUS, memAddressSafe(value)); }
    /** Unsafe version of {@link #samplers(long) samplers}. */
    public static void nsamplers(long struct, long value) { memPutAddress(struct + STBIR_RESIZE.SAMPLERS, value); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + STBIR_RESIZE.INPUT_PIXELS));
    }

    // -----------------------------------

    /** An array of {@link STBIR_RESIZE} structs. */
    public static class Buffer extends StructBuffer<STBIR_RESIZE, Buffer> implements NativeResource {

        private static final STBIR_RESIZE ELEMENT_FACTORY = STBIR_RESIZE.create(-1L);

        /**
         * Creates a new {@code STBIR_RESIZE.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link STBIR_RESIZE#SIZEOF}, and its mark will be undefined.</p>
         *
         * <p>The created buffer instance holds a strong reference to the container object.</p>
         */
        public Buffer(ByteBuffer container) {
            super(container, container.remaining() / SIZEOF);
        }

        public Buffer(long address, int cap) {
            super(address, null, -1, 0, cap, cap);
        }

        Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
            super(address, container, mark, pos, lim, cap);
        }

        @Override
        protected Buffer self() {
            return this;
        }

        @Override
        protected Buffer create(long address, @Nullable ByteBuffer container, int mark, int position, int limit, int capacity) {
            return new Buffer(address, container, mark, position, limit, capacity);
        }

        @Override
        protected STBIR_RESIZE getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code user_data} field. */
        public @NativeType("void *") long user_data() { return STBIR_RESIZE.nuser_data(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code input_pixels} field. */
        public @NativeType("void const *") ByteBuffer input_pixels(int capacity) { return STBIR_RESIZE.ninput_pixels(address(), capacity); }
        /** @return the value of the {@code input_w} field. */
        public int input_w() { return STBIR_RESIZE.ninput_w(address()); }
        /** @return the value of the {@code input_h} field. */
        public int input_h() { return STBIR_RESIZE.ninput_h(address()); }
        /** @return the value of the {@code input_s0} field. */
        public @NativeType("stbir_real") double input_s0() { return STBIR_RESIZE.ninput_s0(address()); }
        /** @return the value of the {@code input_t0} field. */
        public @NativeType("stbir_real") double input_t0() { return STBIR_RESIZE.ninput_t0(address()); }
        /** @return the value of the {@code input_s1} field. */
        public @NativeType("stbir_real") double input_s1() { return STBIR_RESIZE.ninput_s1(address()); }
        /** @return the value of the {@code input_t1} field. */
        public @NativeType("stbir_real") double input_t1() { return STBIR_RESIZE.ninput_t1(address()); }
        /** @return the value of the {@code input_s_n0} field. */
        public int input_s_n0() { return STBIR_RESIZE.ninput_s_n0(address()); }
        /** @return the value of the {@code input_s_n1} field. */
        public int input_s_n1() { return STBIR_RESIZE.ninput_s_n1(address()); }
        /** @return the value of the {@code input_s_d} field. */
        public int input_s_d() { return STBIR_RESIZE.ninput_s_d(address()); }
        /** @return the value of the {@code input_t_n0} field. */
        public int input_t_n0() { return STBIR_RESIZE.ninput_t_n0(address()); }
        /** @return the value of the {@code input_t_n1} field. */
        public int input_t_n1() { return STBIR_RESIZE.ninput_t_n1(address()); }
        /** @return the value of the {@code input_t_d} field. */
        public int input_t_d() { return STBIR_RESIZE.ninput_t_d(address()); }
        /** @return the value of the {@code input_cb} field. */
        public @Nullable @NativeType("stbir_input_callback *") STBIRInputCallback input_cb() { return STBIR_RESIZE.ninput_cb(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code output_pixels} field. */
        public @Nullable @NativeType("void *") ByteBuffer output_pixels(int capacity) { return STBIR_RESIZE.noutput_pixels(address(), capacity); }
        /** @return the value of the {@code output_w} field. */
        public int output_w() { return STBIR_RESIZE.noutput_w(address()); }
        /** @return the value of the {@code output_h} field. */
        public int output_h() { return STBIR_RESIZE.noutput_h(address()); }
        /** @return the value of the {@code output_subx} field. */
        public int output_subx() { return STBIR_RESIZE.noutput_subx(address()); }
        /** @return the value of the {@code output_suby} field. */
        public int output_suby() { return STBIR_RESIZE.noutput_suby(address()); }
        /** @return the value of the {@code output_subw} field. */
        public int output_subw() { return STBIR_RESIZE.noutput_subw(address()); }
        /** @return the value of the {@code output_subh} field. */
        public int output_subh() { return STBIR_RESIZE.noutput_subh(address()); }
        /** @return the value of the {@code output_cb} field. */
        public @Nullable @NativeType("stbir_output_callback *") STBIROutputCallback output_cb() { return STBIR_RESIZE.noutput_cb(address()); }
        /** @return the value of the {@code input_stride_in_bytes} field. */
        public @NativeType("stbir_int64") long input_stride_in_bytes() { return STBIR_RESIZE.ninput_stride_in_bytes(address()); }
        /** @return the value of the {@code output_stride_in_bytes} field. */
        public @NativeType("stbir_int64") long output_stride_in_bytes() { return STBIR_RESIZE.noutput_stride_in_bytes(address()); }
        /** @return the value of the {@code splits} field. */
        public int splits() { return STBIR_RESIZE.nsplits(address()); }
        /** @return the value of the {@code fast_alpha} field. */
        public @NativeType("int") boolean fast_alpha() { return STBIR_RESIZE.nfast_alpha(address()) != 0; }
        /** @return the value of the {@code needs_rebuild} field. */
        public @NativeType("int") boolean needs_rebuild() { return STBIR_RESIZE.nneeds_rebuild(address()) != 0; }
        /** @return the value of the {@code called_alloc} field. */
        public @NativeType("int") boolean called_alloc() { return STBIR_RESIZE.ncalled_alloc(address()) != 0; }
        /** @return the value of the {@code input_pixel_layout_public} field. */
        public @NativeType("stbir_pixel_layout") int input_pixel_layout_public() { return STBIR_RESIZE.ninput_pixel_layout_public(address()); }
        /** @return the value of the {@code output_pixel_layout_public} field. */
        public @NativeType("stbir_pixel_layout") int output_pixel_layout_public() { return STBIR_RESIZE.noutput_pixel_layout_public(address()); }
        /** @return the value of the {@code input_data_type} field. */
        public @NativeType("stbir_datatype") int input_data_type() { return STBIR_RESIZE.ninput_data_type(address()); }
        /** @return the value of the {@code output_data_type} field. */
        public @NativeType("stbir_datatype") int output_data_type() { return STBIR_RESIZE.noutput_data_type(address()); }
        /** @return the value of the {@code horizontal_filter} field. */
        public @NativeType("stbir_filter") int horizontal_filter() { return STBIR_RESIZE.nhorizontal_filter(address()); }
        /** @return the value of the {@code vertical_filter} field. */
        public @NativeType("stbir_filter") int vertical_filter() { return STBIR_RESIZE.nvertical_filter(address()); }
        /** @return the value of the {@code horizontal_edge} field. */
        public @NativeType("stbir_edge") int horizontal_edge() { return STBIR_RESIZE.nhorizontal_edge(address()); }
        /** @return the value of the {@code vertical_edge} field. */
        public @NativeType("stbir_edge") int vertical_edge() { return STBIR_RESIZE.nvertical_edge(address()); }
        /** @return the value of the {@code horizontal_filter_kernel} field. */
        public @Nullable @NativeType("stbir__kernel_callback *") STBIRKernelCallback horizontal_filter_kernel() { return STBIR_RESIZE.nhorizontal_filter_kernel(address()); }
        /** @return the value of the {@code horizontal_filter_support} field. */
        public @Nullable @NativeType("stbir__support_callback *") STBIRSupportCallback horizontal_filter_support() { return STBIR_RESIZE.nhorizontal_filter_support(address()); }
        /** @return the value of the {@code vertical_filter_kernel} field. */
        public @Nullable @NativeType("stbir__kernel_callback *") STBIRKernelCallback vertical_filter_kernel() { return STBIR_RESIZE.nvertical_filter_kernel(address()); }
        /** @return the value of the {@code vertical_filter_support} field. */
        public @Nullable @NativeType("stbir__support_callback *") STBIRSupportCallback vertical_filter_support() { return STBIR_RESIZE.nvertical_filter_support(address()); }
        /** @return the value of the {@code horizontal_filter_kernel_new} field. */
        public @Nullable @NativeType("stbir__kernel_callback_new *") STBIRKernelCallbackNew horizontal_filter_kernel_new() { return STBIR_RESIZE.nhorizontal_filter_kernel_new(address()); }
        /** @return the value of the {@code horizontal_filter_support_new} field. */
        public @Nullable @NativeType("stbir__support_callback_new *") STBIRSupportCallbackNew horizontal_filter_support_new() { return STBIR_RESIZE.nhorizontal_filter_support_new(address()); }
        /** @return the value of the {@code horizontal_filter_radius} field. */
        public @Nullable @NativeType("stbir__radius_callback_new *") STBIRRadiusCallbackNew horizontal_filter_radius() { return STBIR_RESIZE.nhorizontal_filter_radius(address()); }
        /** @return the value of the {@code vertical_filter_kernel_new} field. */
        public @Nullable @NativeType("stbir__kernel_callback_new *") STBIRKernelCallbackNew vertical_filter_kernel_new() { return STBIR_RESIZE.nvertical_filter_kernel_new(address()); }
        /** @return the value of the {@code vertical_filter_support_new} field. */
        public @Nullable @NativeType("stbir__support_callback_new *") STBIRSupportCallbackNew vertical_filter_support_new() { return STBIR_RESIZE.nvertical_filter_support_new(address()); }
        /** @return the value of the {@code vertical_filter_radius} field. */
        public @Nullable @NativeType("stbir__radius_callback_new *") STBIRRadiusCallbackNew vertical_filter_radius() { return STBIR_RESIZE.nvertical_filter_radius(address()); }
        /** @return the value of the {@code samplers} field. */
        public @NativeType("stbir__info *") long samplers() { return STBIR_RESIZE.nsamplers(address()); }

        /** Sets the specified value to the {@code user_data} field. */
        public STBIR_RESIZE.Buffer user_data(@NativeType("void *") long value) { STBIR_RESIZE.nuser_data(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code input_pixels} field. */
        public STBIR_RESIZE.Buffer input_pixels(@NativeType("void const *") ByteBuffer value) { STBIR_RESIZE.ninput_pixels(address(), value); return this; }
        /** Sets the specified value to the {@code input_w} field. */
        public STBIR_RESIZE.Buffer input_w(int value) { STBIR_RESIZE.ninput_w(address(), value); return this; }
        /** Sets the specified value to the {@code input_h} field. */
        public STBIR_RESIZE.Buffer input_h(int value) { STBIR_RESIZE.ninput_h(address(), value); return this; }
        /** Sets the specified value to the {@code input_s0} field. */
        public STBIR_RESIZE.Buffer input_s0(@NativeType("stbir_real") double value) { STBIR_RESIZE.ninput_s0(address(), value); return this; }
        /** Sets the specified value to the {@code input_t0} field. */
        public STBIR_RESIZE.Buffer input_t0(@NativeType("stbir_real") double value) { STBIR_RESIZE.ninput_t0(address(), value); return this; }
        /** Sets the specified value to the {@code input_s1} field. */
        public STBIR_RESIZE.Buffer input_s1(@NativeType("stbir_real") double value) { STBIR_RESIZE.ninput_s1(address(), value); return this; }
        /** Sets the specified value to the {@code input_t1} field. */
        public STBIR_RESIZE.Buffer input_t1(@NativeType("stbir_real") double value) { STBIR_RESIZE.ninput_t1(address(), value); return this; }
        /** Sets the specified value to the {@code input_s_n0} field. */
        public STBIR_RESIZE.Buffer input_s_n0(int value) { STBIR_RESIZE.ninput_s_n0(address(), value); return this; }
        /** Sets the specified value to the {@code input_s_n1} field. */
        public STBIR_RESIZE.Buffer input_s_n1(int value) { STBIR_RESIZE.ninput_s_n1(address(), value); return this; }
        /** Sets the specified value to the {@code input_s_d} field. */
        public STBIR_RESIZE.Buffer input_s_d(int value) { STBIR_RESIZE.ninput_s_d(address(), value); return this; }
        /** Sets the specified value to the {@code input_t_n0} field. */
        public STBIR_RESIZE.Buffer input_t_n0(int value) { STBIR_RESIZE.ninput_t_n0(address(), value); return this; }
        /** Sets the specified value to the {@code input_t_n1} field. */
        public STBIR_RESIZE.Buffer input_t_n1(int value) { STBIR_RESIZE.ninput_t_n1(address(), value); return this; }
        /** Sets the specified value to the {@code input_t_d} field. */
        public STBIR_RESIZE.Buffer input_t_d(int value) { STBIR_RESIZE.ninput_t_d(address(), value); return this; }
        /** Sets the specified value to the {@code input_cb} field. */
        public STBIR_RESIZE.Buffer input_cb(@Nullable @NativeType("stbir_input_callback *") STBIRInputCallback value) { STBIR_RESIZE.ninput_cb(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code output_pixels} field. */
        public STBIR_RESIZE.Buffer output_pixels(@Nullable @NativeType("void *") ByteBuffer value) { STBIR_RESIZE.noutput_pixels(address(), value); return this; }
        /** Sets the specified value to the {@code output_w} field. */
        public STBIR_RESIZE.Buffer output_w(int value) { STBIR_RESIZE.noutput_w(address(), value); return this; }
        /** Sets the specified value to the {@code output_h} field. */
        public STBIR_RESIZE.Buffer output_h(int value) { STBIR_RESIZE.noutput_h(address(), value); return this; }
        /** Sets the specified value to the {@code output_subx} field. */
        public STBIR_RESIZE.Buffer output_subx(int value) { STBIR_RESIZE.noutput_subx(address(), value); return this; }
        /** Sets the specified value to the {@code output_suby} field. */
        public STBIR_RESIZE.Buffer output_suby(int value) { STBIR_RESIZE.noutput_suby(address(), value); return this; }
        /** Sets the specified value to the {@code output_subw} field. */
        public STBIR_RESIZE.Buffer output_subw(int value) { STBIR_RESIZE.noutput_subw(address(), value); return this; }
        /** Sets the specified value to the {@code output_subh} field. */
        public STBIR_RESIZE.Buffer output_subh(int value) { STBIR_RESIZE.noutput_subh(address(), value); return this; }
        /** Sets the specified value to the {@code output_cb} field. */
        public STBIR_RESIZE.Buffer output_cb(@Nullable @NativeType("stbir_output_callback *") STBIROutputCallback value) { STBIR_RESIZE.noutput_cb(address(), value); return this; }
        /** Sets the specified value to the {@code input_stride_in_bytes} field. */
        public STBIR_RESIZE.Buffer input_stride_in_bytes(@NativeType("stbir_int64") long value) { STBIR_RESIZE.ninput_stride_in_bytes(address(), value); return this; }
        /** Sets the specified value to the {@code output_stride_in_bytes} field. */
        public STBIR_RESIZE.Buffer output_stride_in_bytes(@NativeType("stbir_int64") long value) { STBIR_RESIZE.noutput_stride_in_bytes(address(), value); return this; }
        /** Sets the specified value to the {@code splits} field. */
        public STBIR_RESIZE.Buffer splits(int value) { STBIR_RESIZE.nsplits(address(), value); return this; }
        /** Sets the specified value to the {@code fast_alpha} field. */
        public STBIR_RESIZE.Buffer fast_alpha(@NativeType("int") boolean value) { STBIR_RESIZE.nfast_alpha(address(), value ? 1 : 0); return this; }
        /** Sets the specified value to the {@code needs_rebuild} field. */
        public STBIR_RESIZE.Buffer needs_rebuild(@NativeType("int") boolean value) { STBIR_RESIZE.nneeds_rebuild(address(), value ? 1 : 0); return this; }
        /** Sets the specified value to the {@code called_alloc} field. */
        public STBIR_RESIZE.Buffer called_alloc(@NativeType("int") boolean value) { STBIR_RESIZE.ncalled_alloc(address(), value ? 1 : 0); return this; }
        /** Sets the specified value to the {@code input_pixel_layout_public} field. */
        public STBIR_RESIZE.Buffer input_pixel_layout_public(@NativeType("stbir_pixel_layout") int value) { STBIR_RESIZE.ninput_pixel_layout_public(address(), value); return this; }
        /** Sets the specified value to the {@code output_pixel_layout_public} field. */
        public STBIR_RESIZE.Buffer output_pixel_layout_public(@NativeType("stbir_pixel_layout") int value) { STBIR_RESIZE.noutput_pixel_layout_public(address(), value); return this; }
        /** Sets the specified value to the {@code input_data_type} field. */
        public STBIR_RESIZE.Buffer input_data_type(@NativeType("stbir_datatype") int value) { STBIR_RESIZE.ninput_data_type(address(), value); return this; }
        /** Sets the specified value to the {@code output_data_type} field. */
        public STBIR_RESIZE.Buffer output_data_type(@NativeType("stbir_datatype") int value) { STBIR_RESIZE.noutput_data_type(address(), value); return this; }
        /** Sets the specified value to the {@code horizontal_filter} field. */
        public STBIR_RESIZE.Buffer horizontal_filter(@NativeType("stbir_filter") int value) { STBIR_RESIZE.nhorizontal_filter(address(), value); return this; }
        /** Sets the specified value to the {@code vertical_filter} field. */
        public STBIR_RESIZE.Buffer vertical_filter(@NativeType("stbir_filter") int value) { STBIR_RESIZE.nvertical_filter(address(), value); return this; }
        /** Sets the specified value to the {@code horizontal_edge} field. */
        public STBIR_RESIZE.Buffer horizontal_edge(@NativeType("stbir_edge") int value) { STBIR_RESIZE.nhorizontal_edge(address(), value); return this; }
        /** Sets the specified value to the {@code vertical_edge} field. */
        public STBIR_RESIZE.Buffer vertical_edge(@NativeType("stbir_edge") int value) { STBIR_RESIZE.nvertical_edge(address(), value); return this; }
        /** Sets the specified value to the {@code horizontal_filter_kernel} field. */
        public STBIR_RESIZE.Buffer horizontal_filter_kernel(@Nullable @NativeType("stbir__kernel_callback *") STBIRKernelCallback value) { STBIR_RESIZE.nhorizontal_filter_kernel(address(), value); return this; }
        /** Sets the specified value to the {@code horizontal_filter_support} field. */
        public STBIR_RESIZE.Buffer horizontal_filter_support(@Nullable @NativeType("stbir__support_callback *") STBIRSupportCallback value) { STBIR_RESIZE.nhorizontal_filter_support(address(), value); return this; }
        /** Sets the specified value to the {@code vertical_filter_kernel} field. */
        public STBIR_RESIZE.Buffer vertical_filter_kernel(@Nullable @NativeType("stbir__kernel_callback *") STBIRKernelCallback value) { STBIR_RESIZE.nvertical_filter_kernel(address(), value); return this; }
        /** Sets the specified value to the {@code vertical_filter_support} field. */
        public STBIR_RESIZE.Buffer vertical_filter_support(@Nullable @NativeType("stbir__support_callback *") STBIRSupportCallback value) { STBIR_RESIZE.nvertical_filter_support(address(), value); return this; }
        /** Sets the specified value to the {@code horizontal_filter_kernel_new} field. */
        public STBIR_RESIZE.Buffer horizontal_filter_kernel_new(@Nullable @NativeType("stbir__kernel_callback_new *") STBIRKernelCallbackNew value) { STBIR_RESIZE.nhorizontal_filter_kernel_new(address(), value); return this; }
        /** Sets the specified value to the {@code horizontal_filter_support_new} field. */
        public STBIR_RESIZE.Buffer horizontal_filter_support_new(@Nullable @NativeType("stbir__support_callback_new *") STBIRSupportCallbackNew value) { STBIR_RESIZE.nhorizontal_filter_support_new(address(), value); return this; }
        /** Sets the specified value to the {@code horizontal_filter_radius} field. */
        public STBIR_RESIZE.Buffer horizontal_filter_radius(@Nullable @NativeType("stbir__radius_callback_new *") STBIRRadiusCallbackNew value) { STBIR_RESIZE.nhorizontal_filter_radius(address(), value); return this; }
        /** Sets the specified value to the {@code vertical_filter_kernel_new} field. */
        public STBIR_RESIZE.Buffer vertical_filter_kernel_new(@Nullable @NativeType("stbir__kernel_callback_new *") STBIRKernelCallbackNew value) { STBIR_RESIZE.nvertical_filter_kernel_new(address(), value); return this; }
        /** Sets the specified value to the {@code vertical_filter_support_new} field. */
        public STBIR_RESIZE.Buffer vertical_filter_support_new(@Nullable @NativeType("stbir__support_callback_new *") STBIRSupportCallbackNew value) { STBIR_RESIZE.nvertical_filter_support_new(address(), value); return this; }
        /** Sets the specified value to the {@code vertical_filter_radius} field. */
        public STBIR_RESIZE.Buffer vertical_filter_radius(@Nullable @NativeType("stbir__radius_callback_new *") STBIRRadiusCallbackNew value) { STBIR_RESIZE.nvertical_filter_radius(address(), value); return this; }
        /** Sets the specified value to the {@code samplers} field. */
        public STBIR_RESIZE.Buffer samplers(@NativeType("stbir__info *") long value) { STBIR_RESIZE.nsamplers(address(), value); return this; }

    }

}