/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class STBRectPack {

    public static final Binding $ = ffmGenerate(Binding.class, STB.LIBRARY_CONFIG);

    @FFMPrefix("stbrp_")
    public interface Binding {
        int pack_rects(@FFMPointer long context, @FFMPointer long rects, int num_rects);
        void init_target(@FFMPointer long context, int width, int height, @FFMPointer long nodes, int num_nodes);
        void setup_allow_out_of_mem(@FFMPointer long context, @FFMBooleanInt boolean allow_out_of_mem);
        void setup_heuristic(@FFMPointer long context, int heuristic);
    }

    public static final int STBRP__MAXVAL = 0x7FFFFFFF;

    public static final int
        STBRP_HEURISTIC_Skyline_default       = 0,
        STBRP_HEURISTIC_Skyline_BL_sortHeight = STBRP_HEURISTIC_Skyline_default,
        STBRP_HEURISTIC_Skyline_BF_sortHeight = 1;

    protected STBRectPack() {
        throw new UnsupportedOperationException();
    }

    // --- [ stbrp_pack_rects ] ---

    /** {@code int stbrp_pack_rects(stbrp_context * context, stbrp_rect * rects, int num_rects)} */
    public static int stbrp_pack_rects(@NativeType("stbrp_context *") STBRPContext context, @NativeType("stbrp_rect *") STBRPRect.Buffer rects) {
        return $.pack_rects(context.address(), rects.address(), rects.remaining());
    }

    // --- [ stbrp_init_target ] ---

    /** {@code void stbrp_init_target(stbrp_context * context, int width, int height, stbrp_node * nodes, int num_nodes)} */
    public static void stbrp_init_target(@NativeType("stbrp_context *") STBRPContext context, int width, int height, @NativeType("stbrp_node *") STBRPNode.Buffer nodes) {
        $.init_target(context.address(), width, height, nodes.address(), nodes.remaining());
    }

    // --- [ stbrp_setup_allow_out_of_mem ] ---

    /** {@code void stbrp_setup_allow_out_of_mem(stbrp_context * context, int allow_out_of_mem)} */
    public static void stbrp_setup_allow_out_of_mem(@NativeType("stbrp_context *") STBRPContext context, @NativeType("int") boolean allow_out_of_mem) {
        $.setup_allow_out_of_mem(context.address(), allow_out_of_mem);
    }

    // --- [ stbrp_setup_heuristic ] ---

    /** {@code void stbrp_setup_heuristic(stbrp_context * context, int heuristic)} */
    public static void stbrp_setup_heuristic(@NativeType("stbrp_context *") STBRPContext context, int heuristic) {
        $.setup_heuristic(context.address(), heuristic);
    }

}