/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.nuklear;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct nk_context {
 *     {@link NkInput struct nk_input} input;
 *     {@link NkStyle struct nk_style} style;
 *     {@link NkBuffer struct nk_buffer} memory;
 *     {@link NkClipboard struct nk_clipboard} clip;
 *     nk_flags last_widget_state;
 *     enum nk_button_behavior button_behavior;
 *     {@link NkConfigurationStacks struct nk_configuration_stacks} stacks;
 *     float delta_time_seconds;
 *     {@link NkDrawList struct nk_draw_list} draw_list;
 *     {@link NkHandle nk_handle} userdata;
 *     {@link NkTextEdit struct nk_text_edit} text_edit;
 *     {@link NkCommandBuffer struct nk_command_buffer} overlay;
 *     int build;
 *     int use_pool;
 *     {@link NkPool struct nk_pool} pool;
 *     nk_window * begin;
 *     nk_window * end;
 *     nk_window * active;
 *     nk_window * current;
 *     struct nk_page_element * freelist;
 *     unsigned int count;
 *     unsigned int seq;
 * }</code></pre>
 */
@NativeType("struct nk_context")
public class NkContext extends Struct<NkContext> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        INPUT,
        STYLE,
        MEMORY,
        CLIP,
        LAST_WIDGET_STATE,
        BUTTON_BEHAVIOR,
        STACKS,
        DELTA_TIME_SECONDS,
        DRAW_LIST,
        USERDATA,
        TEXT_EDIT,
        OVERLAY,
        BUILD,
        USE_POOL,
        POOL,
        BEGIN,
        END,
        ACTIVE,
        CURRENT,
        FREELIST,
        COUNT,
        SEQ;

    static {
        NkInput.createSafe(NULL);
        NkStyle.createSafe(NULL);
        NkBuffer.createSafe(NULL);
        NkClipboard.createSafe(NULL);
        NkConfigurationStacks.createSafe(NULL);
        NkDrawList.createSafe(NULL);
        NkHandle.createSafe(NULL);
        NkTextEdit.createSafe(NULL);
        NkCommandBuffer.createSafe(NULL);
        NkPool.createSafe(NULL);

        var layout = __struct(
            __member(NkInput.SIZEOF, NkInput.ALIGNOF),
            __member(NkStyle.SIZEOF, NkStyle.ALIGNOF),
            __member(NkBuffer.SIZEOF, NkBuffer.ALIGNOF),
            __member(NkClipboard.SIZEOF, NkClipboard.ALIGNOF),
            __member(4),
            __member(4),
            __member(NkConfigurationStacks.SIZEOF, NkConfigurationStacks.ALIGNOF),
            __member(4),
            __member(NkDrawList.SIZEOF, NkDrawList.ALIGNOF),
            __member(NkHandle.SIZEOF, NkHandle.ALIGNOF),
            __member(NkTextEdit.SIZEOF, NkTextEdit.ALIGNOF),
            __member(NkCommandBuffer.SIZEOF, NkCommandBuffer.ALIGNOF),
            __member(4),
            __member(4),
            __member(NkPool.SIZEOF, NkPool.ALIGNOF),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        INPUT = layout.offsetof(0);
        STYLE = layout.offsetof(1);
        MEMORY = layout.offsetof(2);
        CLIP = layout.offsetof(3);
        LAST_WIDGET_STATE = layout.offsetof(4);
        BUTTON_BEHAVIOR = layout.offsetof(5);
        STACKS = layout.offsetof(6);
        DELTA_TIME_SECONDS = layout.offsetof(7);
        DRAW_LIST = layout.offsetof(8);
        USERDATA = layout.offsetof(9);
        TEXT_EDIT = layout.offsetof(10);
        OVERLAY = layout.offsetof(11);
        BUILD = layout.offsetof(12);
        USE_POOL = layout.offsetof(13);
        POOL = layout.offsetof(14);
        BEGIN = layout.offsetof(15);
        END = layout.offsetof(16);
        ACTIVE = layout.offsetof(17);
        CURRENT = layout.offsetof(18);
        FREELIST = layout.offsetof(19);
        COUNT = layout.offsetof(20);
        SEQ = layout.offsetof(21);
    }

    protected NkContext(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected NkContext create(long address, @Nullable ByteBuffer container) {
        return new NkContext(address, container);
    }

    /**
     * Creates a {@code NkContext} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public NkContext(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link NkInput} view of the {@code input} field. */
    public @NativeType("struct nk_input") NkInput input() { return ninput(address()); }
    /** @return a {@link NkStyle} view of the {@code style} field. */
    public @NativeType("struct nk_style") NkStyle style() { return nstyle(address()); }
    /** @return a {@link NkBuffer} view of the {@code memory} field. */
    public @NativeType("struct nk_buffer") NkBuffer memory() { return nmemory(address()); }
    /** @return a {@link NkClipboard} view of the {@code clip} field. */
    public @NativeType("struct nk_clipboard") NkClipboard clip() { return nclip(address()); }
    /** @return the value of the {@code last_widget_state} field. */
    public @NativeType("nk_flags") int last_widget_state() { return nlast_widget_state(address()); }
    /** @return the value of the {@code button_behavior} field. */
    public @NativeType("enum nk_button_behavior") int button_behavior() { return nbutton_behavior(address()); }
    /** @return a {@link NkConfigurationStacks} view of the {@code stacks} field. */
    public @NativeType("struct nk_configuration_stacks") NkConfigurationStacks stacks() { return nstacks(address()); }
    /** @return the value of the {@code delta_time_seconds} field. */
    public float delta_time_seconds() { return ndelta_time_seconds(address()); }

    /** Sets the specified value to the {@code delta_time_seconds} field. */
    public NkContext delta_time_seconds(float value) { ndelta_time_seconds(address(), value); return this; }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public NkContext set(NkContext src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code NkContext} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static NkContext malloc() {
        return new NkContext(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code NkContext} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static NkContext calloc() {
        return new NkContext(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code NkContext} instance allocated with {@link BufferUtils}. */
    public static NkContext create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new NkContext(memAddress(container), container);
    }

    /** Returns a new {@code NkContext} instance for the specified memory address. */
    public static NkContext create(long address) {
        return new NkContext(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable NkContext createSafe(long address) {
        return address == NULL ? null : new NkContext(address, null);
    }

    /**
     * Returns a new {@code NkContext} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static NkContext malloc(MemoryStack stack) {
        return new NkContext(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code NkContext} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static NkContext calloc(MemoryStack stack) {
        return new NkContext(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    // -----------------------------------

    /** Unsafe version of {@link #input() input}. */
    public static NkInput ninput(long struct) { return NkInput.create(struct + NkContext.INPUT); }
    /** Unsafe version of {@link #style() style}. */
    public static NkStyle nstyle(long struct) { return NkStyle.create(struct + NkContext.STYLE); }
    /** Unsafe version of {@link #memory() memory}. */
    public static NkBuffer nmemory(long struct) { return NkBuffer.create(struct + NkContext.MEMORY); }
    /** Unsafe version of {@link #clip() clip}. */
    public static NkClipboard nclip(long struct) { return NkClipboard.create(struct + NkContext.CLIP); }
    /** Unsafe version of {@link #last_widget_state() last_widget_state}. */
    public static int nlast_widget_state(long struct) { return memGetInt(struct + NkContext.LAST_WIDGET_STATE); }
    /** Unsafe version of {@link #button_behavior() button_behavior}. */
    public static int nbutton_behavior(long struct) { return memGetInt(struct + NkContext.BUTTON_BEHAVIOR); }
    /** Unsafe version of {@link #stacks() stacks}. */
    public static NkConfigurationStacks nstacks(long struct) { return NkConfigurationStacks.create(struct + NkContext.STACKS); }
    /** Unsafe version of {@link #delta_time_seconds() delta_time_seconds}. */
    public static float ndelta_time_seconds(long struct) { return memGetFloat(struct + NkContext.DELTA_TIME_SECONDS); }
    static NkDrawList ndraw_list(long struct) { return NkDrawList.create(struct + NkContext.DRAW_LIST); }
    static NkHandle nuserdata(long struct) { return NkHandle.create(struct + NkContext.USERDATA); }
    static NkTextEdit ntext_edit(long struct) { return NkTextEdit.create(struct + NkContext.TEXT_EDIT); }
    static NkCommandBuffer noverlay(long struct) { return NkCommandBuffer.create(struct + NkContext.OVERLAY); }
    static int nbuild(long struct) { return memGetInt(struct + NkContext.BUILD); }
    static int nuse_pool(long struct) { return memGetInt(struct + NkContext.USE_POOL); }
    static NkPool npool(long struct) { return NkPool.create(struct + NkContext.POOL); }
    static long nbegin(long struct) { return memGetAddress(struct + NkContext.BEGIN); }
    static long nend(long struct) { return memGetAddress(struct + NkContext.END); }
    static long nactive(long struct) { return memGetAddress(struct + NkContext.ACTIVE); }
    static long ncurrent(long struct) { return memGetAddress(struct + NkContext.CURRENT); }
    static long nfreelist(long struct) { return memGetAddress(struct + NkContext.FREELIST); }
    static int ncount(long struct) { return memGetInt(struct + NkContext.COUNT); }
    static int nseq(long struct) { return memGetInt(struct + NkContext.SEQ); }

    /** Unsafe version of {@link #delta_time_seconds(float) delta_time_seconds}. */
    public static void ndelta_time_seconds(long struct, float value) { memPutFloat(struct + NkContext.DELTA_TIME_SECONDS, value); }

}