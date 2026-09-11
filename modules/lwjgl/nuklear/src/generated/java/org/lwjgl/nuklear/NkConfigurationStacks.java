/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.nuklear;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct nk_configuration_stacks {
 *     {@link NkConfigStackStyleItem struct nk_config_stack_style_item} style_items;
 *     {@link NkConfigStackFloat struct nk_config_stack_float} floats;
 *     {@link NkConfigStackVec2 struct nk_config_stack_vec2} vectors;
 *     {@link NkConfigStackFlags struct nk_config_stack_flags} flags;
 *     {@link NkConfigStackColor struct nk_config_stack_color} colors;
 *     {@link NkConfigStackUserFont struct nk_config_stack_user_font} fonts;
 *     {@link NkConfigStackButtonBehavior struct nk_config_stack_button_behavior} button_behaviors;
 * }</code></pre>
 */
@NativeType("struct nk_configuration_stacks")
public class NkConfigurationStacks extends Struct<NkConfigurationStacks> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYLE_ITEMS,
        FLOATS,
        VECTORS,
        FLAGS,
        COLORS,
        FONTS,
        BUTTON_BEHAVIORS;

    static {
        NkConfigStackStyleItem.createSafe(NULL);
        NkConfigStackFloat.createSafe(NULL);
        NkConfigStackVec2.createSafe(NULL);
        NkConfigStackFlags.createSafe(NULL);
        NkConfigStackColor.createSafe(NULL);
        NkConfigStackUserFont.createSafe(NULL);
        NkConfigStackButtonBehavior.createSafe(NULL);

        var layout = __struct(
            __member(NkConfigStackStyleItem.SIZEOF, NkConfigStackStyleItem.ALIGNOF),
            __member(NkConfigStackFloat.SIZEOF, NkConfigStackFloat.ALIGNOF),
            __member(NkConfigStackVec2.SIZEOF, NkConfigStackVec2.ALIGNOF),
            __member(NkConfigStackFlags.SIZEOF, NkConfigStackFlags.ALIGNOF),
            __member(NkConfigStackColor.SIZEOF, NkConfigStackColor.ALIGNOF),
            __member(NkConfigStackUserFont.SIZEOF, NkConfigStackUserFont.ALIGNOF),
            __member(NkConfigStackButtonBehavior.SIZEOF, NkConfigStackButtonBehavior.ALIGNOF)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        STYLE_ITEMS = layout.offsetof(0);
        FLOATS = layout.offsetof(1);
        VECTORS = layout.offsetof(2);
        FLAGS = layout.offsetof(3);
        COLORS = layout.offsetof(4);
        FONTS = layout.offsetof(5);
        BUTTON_BEHAVIORS = layout.offsetof(6);
    }

    protected NkConfigurationStacks(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected NkConfigurationStacks create(long address, @Nullable ByteBuffer container) {
        return new NkConfigurationStacks(address, container);
    }

    /**
     * Creates a {@code NkConfigurationStacks} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public NkConfigurationStacks(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link NkConfigStackStyleItem} view of the {@code style_items} field. */
    public @NativeType("struct nk_config_stack_style_item") NkConfigStackStyleItem style_items() { return nstyle_items(address()); }
    /** @return a {@link NkConfigStackFloat} view of the {@code floats} field. */
    public @NativeType("struct nk_config_stack_float") NkConfigStackFloat floats() { return nfloats(address()); }
    /** @return a {@link NkConfigStackVec2} view of the {@code vectors} field. */
    public @NativeType("struct nk_config_stack_vec2") NkConfigStackVec2 vectors() { return nvectors(address()); }
    /** @return a {@link NkConfigStackFlags} view of the {@code flags} field. */
    public @NativeType("struct nk_config_stack_flags") NkConfigStackFlags flags() { return nflags(address()); }
    /** @return a {@link NkConfigStackColor} view of the {@code colors} field. */
    public @NativeType("struct nk_config_stack_color") NkConfigStackColor colors() { return ncolors(address()); }
    /** @return a {@link NkConfigStackUserFont} view of the {@code fonts} field. */
    public @NativeType("struct nk_config_stack_user_font") NkConfigStackUserFont fonts() { return nfonts(address()); }
    /** @return a {@link NkConfigStackButtonBehavior} view of the {@code button_behaviors} field. */
    public @NativeType("struct nk_config_stack_button_behavior") NkConfigStackButtonBehavior button_behaviors() { return nbutton_behaviors(address()); }

    // -----------------------------------

    /** Returns a new {@code NkConfigurationStacks} instance for the specified memory address. */
    public static NkConfigurationStacks create(long address) {
        return new NkConfigurationStacks(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable NkConfigurationStacks createSafe(long address) {
        return address == NULL ? null : new NkConfigurationStacks(address, null);
    }

    // -----------------------------------

    /** Unsafe version of {@link #style_items() style_items}. */
    public static NkConfigStackStyleItem nstyle_items(long struct) { return NkConfigStackStyleItem.create(struct + NkConfigurationStacks.STYLE_ITEMS); }
    /** Unsafe version of {@link #floats() floats}. */
    public static NkConfigStackFloat nfloats(long struct) { return NkConfigStackFloat.create(struct + NkConfigurationStacks.FLOATS); }
    /** Unsafe version of {@link #vectors() vectors}. */
    public static NkConfigStackVec2 nvectors(long struct) { return NkConfigStackVec2.create(struct + NkConfigurationStacks.VECTORS); }
    /** Unsafe version of {@link #flags() flags}. */
    public static NkConfigStackFlags nflags(long struct) { return NkConfigStackFlags.create(struct + NkConfigurationStacks.FLAGS); }
    /** Unsafe version of {@link #colors() colors}. */
    public static NkConfigStackColor ncolors(long struct) { return NkConfigStackColor.create(struct + NkConfigurationStacks.COLORS); }
    /** Unsafe version of {@link #fonts() fonts}. */
    public static NkConfigStackUserFont nfonts(long struct) { return NkConfigStackUserFont.create(struct + NkConfigurationStacks.FONTS); }
    /** Unsafe version of {@link #button_behaviors() button_behaviors}. */
    public static NkConfigStackButtonBehavior nbutton_behaviors(long struct) { return NkConfigStackButtonBehavior.create(struct + NkConfigurationStacks.BUTTON_BEHAVIORS); }

}