/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.par;

import org.jspecify.annotations.*;

import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class ParShapes {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary PAR = Library.loadNative(ParShapes.class, "org.lwjgl.par", Configuration.PAR_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_par")), true);

    static { apiSetupAllocator(PAR); }

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(PAR, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("par_shapes_")
    public interface Binding {
        void free_mesh(@FFMPointer long mesh);
        @FFMPointer long create_cylinder(int slices, int stacks);
        @FFMPointer long create_cone(int slices, int stacks);
        @FFMPointer long create_parametric_disk(int slices, int stacks);
        @FFMPointer long create_torus(int slices, int stacks, float radius);
        @FFMPointer long create_parametric_sphere(int slices, int stacks);
        @FFMPointer long create_subdivided_sphere(int nsubdivisions);
        @FFMPointer long create_klein_bottle(int slices, int stacks);
        @FFMPointer long create_trefoil_knot(int slices, int stacks, float radius);
        @FFMPointer long create_hemisphere(int slices, int stacks);
        @FFMPointer long create_plane(int slices, int stacks);
        @FFMPointer long create_icosahedron();
        @FFMPointer long create_dodecahedron();
        @FFMPointer long create_octahedron();
        @FFMPointer long create_tetrahedron();
        @FFMPointer long create_cube();
        @FFMPointer long create_disk(float radius, int slices, @FFMPointer long center, @FFMPointer long normal);
        @FFMPointer long create_empty();
        @FFMPointer long create_rock(int seed, int nsubdivisions);
        @FFMPointer long create_lsystem(@FFMPointer long program, int slices, int maxdepth, @FFMNullable @FFMPointer long rand_fn, @FFMNullable @FFMPointer long context);
        void export(@FFMPointer long mesh, @FFMPointer long objfile);
        void compute_aabb(@FFMPointer long mesh, @FFMPointer long aabb);
        @FFMPointer long clone(@FFMPointer long mesh, @FFMNullable @FFMPointer long target);
        void merge(@FFMPointer long dst, @FFMPointer long src);
        void translate(@FFMPointer long mesh, float x, float y, float z);
        void rotate(@FFMPointer long mesh, float radians, @FFMPointer long axis);
        void scale(@FFMPointer long mesh, float x, float y, float z);
        void merge_and_free(@FFMPointer long dst, @FFMPointer long src);
        void invert(@FFMPointer long mesh, int startface, int nfaces);
        void remove_degenerate(@FFMPointer long mesh, float minarea);
        void unweld(@FFMPointer long mesh, boolean create_indices);
        @FFMPointer long weld(@FFMPointer long mesh, float epsilon, @FFMNullable @FFMPointer long mapping);
        void compute_normals(@FFMPointer long mesh);
        void set_epsilon_welded_normals(float epsilon);
        void set_epsilon_degenerate_sphere(float epsilon);
        void _compute_welded_normals(@FFMPointer long m);
        void _connect(@FFMPointer long scene, @FFMPointer long cylinder, int slices);
    }

    /** Returns the par {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return PAR;
    }

    protected ParShapes() {
        throw new UnsupportedOperationException();
    }

    // --- [ par_shapes_free_mesh ] ---

    /** {@code void par_shapes_free_mesh(par_shapes_mesh * mesh)} */
    public static void par_shapes_free_mesh(@NativeType("par_shapes_mesh *") ParShapesMesh mesh) {
        $.free_mesh(mesh.address());
    }

    // --- [ par_shapes_create_cylinder ] ---

    /** {@code par_shapes_mesh * par_shapes_create_cylinder(int slices, int stacks)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_cylinder(int slices, int stacks) {
        var __result = $.create_cylinder(slices, stacks);
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_cone ] ---

    /** {@code par_shapes_mesh * par_shapes_create_cone(int slices, int stacks)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_cone(int slices, int stacks) {
        var __result = $.create_cone(slices, stacks);
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_parametric_disk ] ---

    /** {@code par_shapes_mesh * par_shapes_create_parametric_disk(int slices, int stacks)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_parametric_disk(int slices, int stacks) {
        var __result = $.create_parametric_disk(slices, stacks);
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_torus ] ---

    /** {@code par_shapes_mesh * par_shapes_create_torus(int slices, int stacks, float radius)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_torus(int slices, int stacks, float radius) {
        var __result = $.create_torus(slices, stacks, radius);
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_parametric_sphere ] ---

    /** {@code par_shapes_mesh * par_shapes_create_parametric_sphere(int slices, int stacks)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_parametric_sphere(int slices, int stacks) {
        var __result = $.create_parametric_sphere(slices, stacks);
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_subdivided_sphere ] ---

    /** {@code par_shapes_mesh * par_shapes_create_subdivided_sphere(int nsubdivisions)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_subdivided_sphere(int nsubdivisions) {
        var __result = $.create_subdivided_sphere(nsubdivisions);
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_klein_bottle ] ---

    /** {@code par_shapes_mesh * par_shapes_create_klein_bottle(int slices, int stacks)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_klein_bottle(int slices, int stacks) {
        var __result = $.create_klein_bottle(slices, stacks);
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_trefoil_knot ] ---

    /** {@code par_shapes_mesh * par_shapes_create_trefoil_knot(int slices, int stacks, float radius)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_trefoil_knot(int slices, int stacks, float radius) {
        var __result = $.create_trefoil_knot(slices, stacks, radius);
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_hemisphere ] ---

    /** {@code par_shapes_mesh * par_shapes_create_hemisphere(int slices, int stacks)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_hemisphere(int slices, int stacks) {
        var __result = $.create_hemisphere(slices, stacks);
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_plane ] ---

    /** {@code par_shapes_mesh * par_shapes_create_plane(int slices, int stacks)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_plane(int slices, int stacks) {
        var __result = $.create_plane(slices, stacks);
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_icosahedron ] ---

    /** {@code par_shapes_mesh * par_shapes_create_icosahedron(void)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_icosahedron() {
        var __result = $.create_icosahedron();
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_dodecahedron ] ---

    /** {@code par_shapes_mesh * par_shapes_create_dodecahedron(void)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_dodecahedron() {
        var __result = $.create_dodecahedron();
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_octahedron ] ---

    /** {@code par_shapes_mesh * par_shapes_create_octahedron(void)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_octahedron() {
        var __result = $.create_octahedron();
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_tetrahedron ] ---

    /** {@code par_shapes_mesh * par_shapes_create_tetrahedron(void)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_tetrahedron() {
        var __result = $.create_tetrahedron();
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_cube ] ---

    /** {@code par_shapes_mesh * par_shapes_create_cube(void)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_cube() {
        var __result = $.create_cube();
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_disk ] ---

    /** {@code par_shapes_mesh * par_shapes_create_disk(float radius, int slices, float const * center, float const * normal)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_disk(float radius, int slices, @NativeType("float const *") FloatBuffer center, @NativeType("float const *") FloatBuffer normal) {
        if (CHECKS) {
            check(center, 3);
            check(normal, 3);
        }
        var __result = $.create_disk(radius, slices, memAddress(center), memAddress(normal));
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_empty ] ---

    /** {@code par_shapes_mesh * par_shapes_create_empty(void)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_empty() {
        var __result = $.create_empty();
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_rock ] ---

    /** {@code par_shapes_mesh * par_shapes_create_rock(int seed, int nsubdivisions)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_rock(int seed, int nsubdivisions) {
        var __result = $.create_rock(seed, nsubdivisions);
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_create_lsystem ] ---

    /** {@code par_shapes_mesh * par_shapes_create_lsystem(char const * program, int slices, int maxdepth, par_shapes_rand_fn rand_fn, void * context)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_lsystem(@NativeType("char const *") ByteBuffer program, int slices, int maxdepth, @Nullable @NativeType("par_shapes_rand_fn") ParShapesRandFn rand_fn, @NativeType("void *") long context) {
        if (CHECKS) {
            checkNT1(program);
        }
        var __result = $.create_lsystem(memAddress(program), slices, maxdepth, memAddressSafe(rand_fn), context);
        return ParShapesMesh.createSafe(__result);
    }

    /** {@code par_shapes_mesh * par_shapes_create_lsystem(char const * program, int slices, int maxdepth, par_shapes_rand_fn rand_fn, void * context)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_create_lsystem(@NativeType("char const *") CharSequence program, int slices, int maxdepth, @Nullable @NativeType("par_shapes_rand_fn") ParShapesRandFn rand_fn, @NativeType("void *") long context) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(program, true);
            var programEncoded = stack.getPointerAddress();
            var __result = $.create_lsystem(programEncoded, slices, maxdepth, memAddressSafe(rand_fn), context);
            return ParShapesMesh.createSafe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ par_shapes_export ] ---

    /** {@code void par_shapes_export(par_shapes_mesh const * mesh, char const * objfile)} */
    public static void par_shapes_export(@NativeType("par_shapes_mesh const *") ParShapesMesh mesh, @NativeType("char const *") ByteBuffer objfile) {
        if (CHECKS) {
            checkNT1(objfile);
        }
        $.export(mesh.address(), memAddress(objfile));
    }

    /** {@code void par_shapes_export(par_shapes_mesh const * mesh, char const * objfile)} */
    public static void par_shapes_export(@NativeType("par_shapes_mesh const *") ParShapesMesh mesh, @NativeType("char const *") CharSequence objfile) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(objfile, true);
            var objfileEncoded = stack.getPointerAddress();
            $.export(mesh.address(), objfileEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ par_shapes_compute_aabb ] ---

    /** {@code void par_shapes_compute_aabb(par_shapes_mesh const * mesh, float * aabb)} */
    public static void par_shapes_compute_aabb(@NativeType("par_shapes_mesh const *") ParShapesMesh mesh, @NativeType("float *") FloatBuffer aabb) {
        if (CHECKS) {
            check(aabb, 6);
        }
        $.compute_aabb(mesh.address(), memAddress(aabb));
    }

    // --- [ par_shapes_clone ] ---

    /** {@code par_shapes_mesh * par_shapes_clone(par_shapes_mesh const * mesh, par_shapes_mesh * target)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_clone(@NativeType("par_shapes_mesh const *") ParShapesMesh mesh, @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh target) {
        var __result = $.clone(mesh.address(), memAddressSafe(target));
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_merge ] ---

    /** {@code void par_shapes_merge(par_shapes_mesh * dst, par_shapes_mesh const * src)} */
    public static void par_shapes_merge(@NativeType("par_shapes_mesh *") ParShapesMesh dst, @NativeType("par_shapes_mesh const *") ParShapesMesh src) {
        $.merge(dst.address(), src.address());
    }

    // --- [ par_shapes_translate ] ---

    /** {@code void par_shapes_translate(par_shapes_mesh * mesh, float x, float y, float z)} */
    public static void par_shapes_translate(@NativeType("par_shapes_mesh *") ParShapesMesh mesh, float x, float y, float z) {
        $.translate(mesh.address(), x, y, z);
    }

    // --- [ par_shapes_rotate ] ---

    /** {@code void par_shapes_rotate(par_shapes_mesh * mesh, float radians, float const * axis)} */
    public static void par_shapes_rotate(@NativeType("par_shapes_mesh *") ParShapesMesh mesh, float radians, @NativeType("float const *") FloatBuffer axis) {
        if (CHECKS) {
            check(axis, 3);
        }
        $.rotate(mesh.address(), radians, memAddress(axis));
    }

    // --- [ par_shapes_scale ] ---

    /** {@code void par_shapes_scale(par_shapes_mesh * mesh, float x, float y, float z)} */
    public static void par_shapes_scale(@NativeType("par_shapes_mesh *") ParShapesMesh mesh, float x, float y, float z) {
        $.scale(mesh.address(), x, y, z);
    }

    // --- [ par_shapes_merge_and_free ] ---

    /** {@code void par_shapes_merge_and_free(par_shapes_mesh * dst, par_shapes_mesh * src)} */
    public static void par_shapes_merge_and_free(@NativeType("par_shapes_mesh *") ParShapesMesh dst, @NativeType("par_shapes_mesh *") ParShapesMesh src) {
        $.merge_and_free(dst.address(), src.address());
    }

    // --- [ par_shapes_invert ] ---

    /** {@code void par_shapes_invert(par_shapes_mesh * mesh, int startface, int nfaces)} */
    public static void par_shapes_invert(@NativeType("par_shapes_mesh *") ParShapesMesh mesh, int startface, int nfaces) {
        $.invert(mesh.address(), startface, nfaces);
    }

    // --- [ par_shapes_remove_degenerate ] ---

    /** {@code void par_shapes_remove_degenerate(par_shapes_mesh * mesh, float minarea)} */
    public static void par_shapes_remove_degenerate(@NativeType("par_shapes_mesh *") ParShapesMesh mesh, float minarea) {
        $.remove_degenerate(mesh.address(), minarea);
    }

    // --- [ par_shapes_unweld ] ---

    /** {@code void par_shapes_unweld(par_shapes_mesh * mesh, bool create_indices)} */
    public static void par_shapes_unweld(@NativeType("par_shapes_mesh *") ParShapesMesh mesh, @NativeType("bool") boolean create_indices) {
        $.unweld(mesh.address(), create_indices);
    }

    // --- [ par_shapes_weld ] ---

    /** {@code par_shapes_mesh * par_shapes_weld(par_shapes_mesh const * mesh, float epsilon, PAR_SHAPES_T * mapping)} */
    public static @Nullable @NativeType("par_shapes_mesh *") ParShapesMesh par_shapes_weld(@NativeType("par_shapes_mesh const *") ParShapesMesh mesh, float epsilon, @Nullable @NativeType("PAR_SHAPES_T *") IntBuffer mapping) {
        if (CHECKS) {
            checkSafe(mapping, mesh.npoints());
        }
        var __result = $.weld(mesh.address(), epsilon, memAddressSafe(mapping));
        return ParShapesMesh.createSafe(__result);
    }

    // --- [ par_shapes_compute_normals ] ---

    /** {@code void par_shapes_compute_normals(par_shapes_mesh * mesh)} */
    public static void par_shapes_compute_normals(@NativeType("par_shapes_mesh *") ParShapesMesh mesh) {
        $.compute_normals(mesh.address());
    }

    // --- [ par_shapes_set_epsilon_welded_normals ] ---

    /** {@code void par_shapes_set_epsilon_welded_normals(float epsilon)} */
    public static void par_shapes_set_epsilon_welded_normals(float epsilon) {
        $.set_epsilon_welded_normals(epsilon);
    }

    // --- [ par_shapes_set_epsilon_degenerate_sphere ] ---

    /** {@code void par_shapes_set_epsilon_degenerate_sphere(float epsilon)} */
    public static void par_shapes_set_epsilon_degenerate_sphere(float epsilon) {
        $.set_epsilon_degenerate_sphere(epsilon);
    }

    // --- [ par_shapes__compute_welded_normals ] ---

    /** {@code void par_shapes__compute_welded_normals(par_shapes_mesh * m)} */
    public static void par_shapes__compute_welded_normals(@NativeType("par_shapes_mesh *") ParShapesMesh m) {
        $._compute_welded_normals(m.address());
    }

    // --- [ par_shapes__connect ] ---

    /** {@code void par_shapes__connect(par_shapes_mesh * scene, par_shapes_mesh * cylinder, int slices)} */
    public static void par_shapes__connect(@NativeType("par_shapes_mesh *") ParShapesMesh scene, @NativeType("par_shapes_mesh *") ParShapesMesh cylinder, int slices) {
        $._connect(scene.address(), cylinder.address(), slices);
    }

}