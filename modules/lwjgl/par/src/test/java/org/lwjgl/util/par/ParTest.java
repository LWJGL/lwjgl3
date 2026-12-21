/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.util.par;

import org.testng.annotations.*;

import java.util.*;

import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.util.par.ParShapes.*;
import static org.lwjgl.util.par.ParStreamlines.*;
import static org.testng.Assert.*;

@Test
public class ParTest {

    public void testCylindersAndSpheres() {
        assertNull(par_shapes_create_cylinder(1, 1)); // bad
        assertNull(par_shapes_create_cylinder(1, 3)); // bad
        par_shapes_free_mesh(Objects.requireNonNull(par_shapes_create_cylinder(3, 1))); // good

        var m = Objects.requireNonNull(par_shapes_create_cylinder(5, 6));
        assertEquals(m.npoints(), 42);
        par_shapes_free_mesh(m);

        int slices, stacks;

        slices = 5;
        stacks = 6;
        m = Objects.requireNonNull(par_shapes_create_cylinder(slices, stacks));
        assertEquals(m.ntriangles(), slices * stacks * 2);
        par_shapes_free_mesh(m);

        slices = 5;
        stacks = 6;
        m = Objects.requireNonNull(par_shapes_create_parametric_sphere(slices, stacks));
        assertEquals(m.ntriangles(), slices * 2 + (stacks - 2) * slices * 2);
        par_shapes_free_mesh(m);

        slices = 12;
        stacks = 13;
        m = Objects.requireNonNull(par_shapes_create_parametric_sphere(slices, stacks));
        assertEquals(m.ntriangles(), slices * 2 + (stacks - 2) * slices * 2);
        par_shapes_free_mesh(m);

        slices = 16;
        stacks = 16;
        m = Objects.requireNonNull(par_shapes_create_parametric_sphere(slices, stacks));
        assertEquals(m.ntriangles(), slices * 2 + (stacks - 2) * slices * 2);
        par_shapes_free_mesh(m);
    }

    public void testCloneResize() {
        var small = Objects.requireNonNull(par_shapes_create_plane(3, 3));
        var large = Objects.requireNonNull(par_shapes_create_plane(20, 20));
        var clone = Objects.requireNonNull(par_shapes_clone(small, null));
        try {
            for (var source : List.of(large, small)) {
                par_shapes_clone(source, clone);
                assertEquals(clone.npoints(), source.npoints());
                assertEquals(clone.ntriangles(), source.ntriangles());
                assertEquals(clone.points(3 * clone.npoints()), source.points(3 * source.npoints()));
                assertEquals(clone.triangles(3 * clone.ntriangles()), source.triangles(3 * source.ntriangles()));
                assertEquals(clone.normals(3 * clone.npoints()), source.normals(3 * source.npoints()));
                assertEquals(clone.tcoords(2 * clone.npoints()), source.tcoords(2 * source.npoints()));
            }
        } finally {
            par_shapes_free_mesh(clone);
            par_shapes_free_mesh(large);
            par_shapes_free_mesh(small);
        }
    }

    public void testMerge() {
        var a = Objects.requireNonNull(par_shapes_create_klein_bottle(10, 20));
        var b = Objects.requireNonNull(par_shapes_create_plane(3, 3));

        var npts  = a.npoints();
        var ntris = a.ntriangles();

        par_shapes_merge(a, b);

        assertEquals(a.npoints(), npts + b.npoints());
        assertEquals(a.ntriangles(), ntris + b.ntriangles());

        par_shapes_free_mesh(b);
        par_shapes_free_mesh(a);
    }

    public void testTransforms() {
        ParShapesMesh a, b;

        // should support translation
        a = Objects.requireNonNull(par_shapes_create_cylinder(20, 3));
        b = Objects.requireNonNull(par_shapes_create_cylinder(4, 3));

        par_shapes_translate(a, 0.5f, 0.5f, 0.25f);
        par_shapes_merge(a, b);

        par_shapes_free_mesh(b);
        par_shapes_free_mesh(a);

        // should support rotation

        a = Objects.requireNonNull(par_shapes_create_cylinder(20, 3));
        b = Objects.requireNonNull(par_shapes_create_cylinder(4, 3));

        var axis1 = memAllocFloat(3);
        axis1
            .put(0, 0.0f)
            .put(1, 1.0f)
            .put(2, 0.0f);

        var axis2 = memAllocFloat(3);
        axis2
            .put(0, 0.0f)
            .put(1, 0.0f)
            .put(2, 1.0f);

        par_shapes_rotate(a, (float)(Math.PI * 0.5), axis1);
        par_shapes_rotate(a, (float)(Math.PI * 0.25), axis2);

        par_shapes_merge(a, b);

        memFree(axis2);
        memFree(axis1);

        par_shapes_free_mesh(b);
        par_shapes_free_mesh(a);

        // should support non-uniform scale

        a = Objects.requireNonNull(par_shapes_create_cylinder(15, 3));

        par_shapes_scale(a, 1.0f, 1.0f, 5.0f);

        par_shapes_free_mesh(a);
    }

    public void testMiscShapes() {
        // create an orientable disk in 3-space

        var slices = 32;

        var normal = memAllocFloat(3);
        normal
            .put(0, 0.0f)
            .put(1, 0.0f)
            .put(2, 1.0f);

        var center = memAllocFloat(3);
        center
            .put(0, 0.0f)
            .put(1, 0.0f)
            .put(2, 0.0f);

        ParShapesMesh a, b;

        assertNull(par_shapes_create_disk(1.0f, 2, center, normal));
        par_shapes_free_mesh(Objects.requireNonNull(par_shapes_create_disk(1.0f, 3, center, normal)));

        a = Objects.requireNonNull(par_shapes_create_disk(1.0f, slices, center, normal));

        normal
            .put(0, 0.0f)
            .put(1, 1.0f)
            .put(2, 0.0f);
        center
            .put(0, 0.0f)
            .put(1, 0.0f)
            .put(2, 0.2f);

        b = Objects.requireNonNull(par_shapes_create_disk(0.2f, slices, center, normal));

        par_shapes_merge(a, b);

        par_shapes_free_mesh(b);
        par_shapes_free_mesh(a);

        // create a rock on the Y plane

        slices = 32;
        center
            .put(0, 0.0f)
            .put(1, 0.0f)
            .put(2, 0.0f);

        a = Objects.requireNonNull(par_shapes_create_disk(2.0f, slices, center, normal));
        b = Objects.requireNonNull(par_shapes_create_rock(1, 2));

        var aabb = memAllocFloat(6);
        par_shapes_compute_aabb(b, aabb);

        par_shapes_translate(b, 0, -aabb.get(1) / 2, 0);

        par_shapes_merge(a, b);

        memFree(aabb);

        par_shapes_free_mesh(b);
        par_shapes_free_mesh(a);

        // create a polyhedron on the Y plane

        a = Objects.requireNonNull(par_shapes_create_disk(2.0f, slices, center, normal));
        b = Objects.requireNonNull(par_shapes_create_dodecahedron());

        par_shapes_translate(b, 0, 0.934f, 0);

        par_shapes_merge(a, b);

        par_shapes_free_mesh(b);
        par_shapes_free_mesh(a);

        memFree(center);
        memFree(normal);

        // create a rounded cylinder via composition

        var O          = memAllocFloat(3);
        var I          = memAllocFloat(3);
        var J          = memAllocFloat(3);
        var K          = memAllocFloat(3);
        var top_center = memAllocFloat(3);

        O
            .put(0, 0.0f)
            .put(1, 0.0f)
            .put(2, 0.0f);

        I
            .put(0, 1.0f)
            .put(1, 0.0f)
            .put(2, 0.0f);

        J
            .put(0, 0.0f)
            .put(1, 1.0f)
            .put(2, 0.0f);

        K
            .put(0, 0.0f)
            .put(1, 0.0f)
            .put(2, 1.0f);

        top_center
            .put(0, 0.0f)
            .put(1, 1.2f)
            .put(2, 0.0f);

        var tess = 30;

        a = Objects.requireNonNull(par_shapes_create_disk(2.5f, tess, O, J));
        b = Objects.requireNonNull(par_shapes_create_cylinder(tess, 3));
        var c = Objects.requireNonNull(par_shapes_create_torus(15, tess, 0.1f));
        var d = Objects.requireNonNull(par_shapes_create_disk(1, tess, top_center, J));

        par_shapes_rotate(c, (float)(Math.PI / tess), K);
        par_shapes_translate(c, 0, 0, 1);
        par_shapes_scale(b, 1.2f, 1.2f, 1);

        par_shapes_merge(b, c);

        par_shapes_rotate(b, (float)(-Math.PI * 0.5), I);

        par_shapes_merge(b, d);
        par_shapes_merge(b, a);

        par_shapes_scale(b, 1, 2, 1);

        par_shapes_free_mesh(d);
        par_shapes_free_mesh(c);
        par_shapes_free_mesh(b);
        par_shapes_free_mesh(a);

        memFree(top_center);
        memFree(K);
        memFree(J);
        memFree(I);
        memFree(O);
    }

    public void testIncompleteLSystem() {
        var mesh = Objects.requireNonNull(par_shapes_create_lsystem("shape tube\ntz 1\tshape connect\nrx", 5, 1, null, NULL));
        try {
            assertEquals(mesh.npoints(), 18);
            assertEquals(mesh.ntriangles(), 20);
        } finally {
            par_shapes_free_mesh(mesh);
        }
    }

    public void testLSystems() {
        var program =
            """
            sx 2 sy 2
            ry 90 rx 90
            shape tube rx 15  call rlimb rx -15
            shape tube rx -15 call llimb rx 15
            shape tube ry 15  call rlimb ry -15
            shape tube ry 15  call llimb ry -15
            rule rlimb
                sx 0.925 sy 0.925 tz 1 rx 1.2
                call rlimb2
            rule rlimb2.1
                shape connect
                call rlimb
            rule rlimb2.1
                rx 15  shape tube call rlimb rx -15
                rx -15 shape tube call llimb rx 15
            rule rlimb.1
                call llimb
            rule llimb.1
                call rlimb
            rule llimb.10
                sx 0.925 sy 0.925
                tz 1
                rx -1.2
                shape connect
                call llimb""";

        var O = memAllocFloat(3);
        var J = memAllocFloat(3);

        O
            .put(0, 0.0f)
            .put(1, 0.0f)
            .put(2, 0.0f);

        J
            .put(0, 0.0f)
            .put(1, 1.0f)
            .put(2, 0.0f);

        var mesh = Objects.requireNonNull(par_shapes_create_lsystem(program, 5, 60, null, NULL));
        var disk = Objects.requireNonNull(par_shapes_create_disk(10, 30, O, J));

        par_shapes_merge(mesh, disk);

        par_shapes_free_mesh(disk);
        par_shapes_free_mesh(mesh);

        memFree(J);
        memFree(O);
    }

    public void testStreamlines() {
        try (var stack = stackPush()) {
            var config = ParSLConfig.calloc(stack)
                .thickness(3.0f);

            var ctx = parsl_create_context(config);

            var mesh = Objects.requireNonNull(
                parsl_mesh_from_lines(ctx, ParSLSpineList.calloc(stack)
                    .vertices(ParSLPosition.malloc(3, stack)
                        .apply(0, it -> it.x(0.0f).y(0.0f))
                        .apply(1, it -> it.x(2.0f).y(1.0f))
                        .apply(2, it -> it.x(4.0f).y(0.0f)))
                    .spine_lengths(stack.shorts((short)3)))
            );

            assertEquals(mesh.num_triangles(), 4);
            assertEquals(mesh.num_vertices(), 6);
            assertNotNull(mesh.positions());
            assertNull(mesh.annotations());
            assertNull(mesh.spine_lengths());
            assertNull(mesh.random_offsets());

            parsl_destroy_context(ctx);
        }
    }

}