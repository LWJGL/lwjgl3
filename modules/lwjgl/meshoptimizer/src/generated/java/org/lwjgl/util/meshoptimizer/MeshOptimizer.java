/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.meshoptimizer;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.Struct;
import org.lwjgl.system.ffm.*;

import static java.lang.Float.*;
import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class MeshOptimizer {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary MESHOPTIMIZER = Library.loadNative(MeshOptimizer.class, "org.lwjgl.meshoptimizer", Configuration.MESHOPTIMIZER_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_meshoptimizer")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(MESHOPTIMIZER, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("meshopt_")
    public interface Binding {
        long generateVertexRemap(@FFMPointer long destination, @FFMNullable @FFMPointer long indices, long index_count, @FFMPointer long vertices, long vertex_count, long vertex_size);
        long generateVertexRemapMulti(@FFMPointer long destination, @FFMNullable @FFMPointer long indices, long index_count, long vertex_count, @FFMPointer long streams, long stream_count);
        long generateVertexRemapCustom(@FFMPointer long destination, @FFMNullable @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride, @FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long context);
        void remapVertexBuffer(@FFMPointer long destination, @FFMPointer long vertices, long vertex_count, long vertex_size, @FFMPointer long remap);
        void remapIndexBuffer(@FFMPointer long destination, @FFMNullable @FFMPointer long indices, long index_count, @FFMPointer long remap);
        long filterIndexBuffer(@FFMPointer long destination, @FFMPointer long indices, long index_count, @FFMPointer long vertices, long vertex_count, long vertex_size, long vertex_stride);
        long filterIndexBufferMulti(@FFMPointer long destination, @FFMPointer long indices, long index_count, long vertex_count, @FFMPointer long streams, long stream_count);
        void generateShadowIndexBuffer(@FFMPointer long destination, @FFMPointer long indices, long index_count, @FFMPointer long vertices, long vertex_count, long vertex_size, long vertex_stride);
        void generateShadowIndexBufferMulti(@FFMPointer long destination, @FFMPointer long indices, long index_count, long vertex_count, @FFMPointer long streams, long stream_count);
        void generatePositionRemap(@FFMPointer long destination, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride);
        void generateAdjacencyIndexBuffer(@FFMPointer long destination, @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride);
        void generateTessellationIndexBuffer(@FFMPointer long destination, @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride);
        long generateProvokingIndexBuffer(@FFMPointer long destination, @FFMPointer long reorder, @FFMPointer long indices, long index_count, long vertex_count);
        void optimizeVertexCache(@FFMPointer long destination, @FFMPointer long indices, long index_count, long vertex_count);
        void optimizeVertexCacheStrip(@FFMPointer long destination, @FFMPointer long indices, long index_count, long vertex_count);
        void optimizeVertexCacheFifo(@FFMPointer long destination, @FFMPointer long indices, long index_count, long vertex_count, @FFMUnsigned int cache_size);
        void optimizeOverdraw(@FFMPointer long destination, @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride, float threshold);
        long optimizeVertexFetch(@FFMPointer long destination, @FFMPointer long indices, long index_count, @FFMPointer long vertices, long vertex_count, long vertex_size);
        long optimizeVertexFetchRemap(@FFMPointer long destination, @FFMPointer long indices, long index_count, long vertex_count);
        long encodeIndexBuffer(@FFMPointer long buffer, long buffer_size, @FFMPointer long indices, long index_count);
        long encodeIndexBufferBound(long index_count, long vertex_count);
        void encodeIndexVersion(int version);
        int decodeIndexBuffer(@FFMPointer long destination, long index_count, long index_size, @FFMPointer long buffer, long buffer_size);
        int decodeIndexVersion(@FFMPointer long buffer, long buffer_size);
        long encodeIndexSequence(@FFMPointer long buffer, long buffer_size, @FFMPointer long indices, long index_count);
        long encodeIndexSequenceBound(long index_count, long vertex_count);
        int decodeIndexSequence(@FFMPointer long destination, long index_count, long index_size, @FFMPointer long buffer, long buffer_size);
        long encodeMeshlet(@FFMPointer long buffer, long buffer_size, @FFMNullable @FFMPointer long vertices, long vertex_count, @FFMPointer long triangles, long triangle_count);
        long encodeMeshletBound(long max_vertices, long max_triangles);
        int decodeMeshlet(@FFMNullable @FFMPointer long vertices, long vertex_count, long vertex_size, @FFMPointer long triangles, long triangle_count, long triangle_size, @FFMPointer long buffer, long buffer_size);
        int decodeMeshletRaw(@FFMNullable @FFMPointer long vertices, long vertex_count, @FFMPointer long triangles, long triangle_count, @FFMPointer long buffer, long buffer_size);
        long encodeVertexBuffer(@FFMPointer long buffer, long buffer_size, @FFMPointer long vertices, long vertex_count, long vertex_size);
        long encodeVertexBufferBound(long vertex_count, long vertex_size);
        long encodeVertexBufferLevel(@FFMPointer long buffer, long buffer_size, @FFMPointer long vertices, long vertex_count, long vertex_size, int level, int version);
        void encodeVertexVersion(int version);
        int decodeVertexBuffer(@FFMPointer long destination, long vertex_count, long vertex_size, @FFMPointer long buffer, long buffer_size);
        int decodeVertexVersion(@FFMPointer long buffer, long buffer_size);
        void decodeFilterOct(@FFMPointer long buffer, long count, long stride);
        void decodeFilterQuat(@FFMPointer long buffer, long count, long stride);
        void decodeFilterExp(@FFMPointer long buffer, long count, long stride);
        void decodeFilterColor(@FFMPointer long buffer, long count, long stride);
        void encodeFilterOct(@FFMPointer long destination, long count, long stride, int bits, @FFMPointer long data);
        void encodeFilterQuat(@FFMPointer long destination, long count, long stride, int bits, @FFMPointer long data);
        void encodeFilterExp(@FFMPointer long destination, long count, long stride, int bits, @FFMPointer long data, @FFMUnsigned int mode);
        void encodeFilterColor(@FFMPointer long destination, long count, long stride, int bits, @FFMPointer long data);
        long simplify(@FFMPointer long destination, @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride, long target_index_count, float target_error, @FFMUnsigned int options, @FFMNullable @FFMPointer long result_error);
        long simplifyWithAttributes(@FFMPointer long destination, @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride, @FFMPointer long vertex_attributes, long vertex_attributes_stride, @FFMPointer long attribute_weights, long attribute_count, @FFMNullable @FFMPointer long vertex_lock, long target_index_count, float target_error, @FFMUnsigned int options, @FFMNullable @FFMPointer long result_error);
        long simplifyWithUpdate(@FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride, @FFMPointer long vertex_attributes, long vertex_attributes_stride, @FFMPointer long attribute_weights, long attribute_count, @FFMNullable @FFMPointer long vertex_lock, long target_index_count, float target_error, @FFMUnsigned int options, @FFMNullable @FFMPointer long result_error);
        long simplifySloppy(@FFMPointer long destination, @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride, @FFMNullable @FFMPointer long vertex_lock, long target_index_count, float target_error, @FFMNullable @FFMPointer long result_error);
        long simplifyPrune(@FFMPointer long destination, @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride, float target_error);
        long simplifyPoints(@FFMPointer long destination, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride, @FFMNullable @FFMPointer long vertex_colors, long vertex_colors_stride, float color_weight, long target_vertex_count);
        float simplifyScale(@FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride);
        long stripify(@FFMPointer long destination, @FFMPointer long indices, long index_count, long vertex_count, @FFMUnsigned int restart_index);
        long stripifyBound(long index_count);
        long unstripify(@FFMPointer long destination, @FFMPointer long indices, long index_count, @FFMUnsigned int restart_index);
        long unstripifyBound(long index_count);
        @FFMByValue MeshoptVertexCacheStatistics.FFM analyzeVertexCache(SegmentAllocator __allocator, @FFMPointer long indices, long index_count, long vertex_count, @FFMUnsigned int cache_size, @FFMUnsigned int warp_size, @FFMUnsigned int primgroup_size);
        @FFMByValue MeshoptVertexFetchStatistics.FFM analyzeVertexFetch(SegmentAllocator __allocator, @FFMPointer long indices, long index_count, long vertex_count, long vertex_size);
        @FFMByValue MeshoptOverdrawStatistics.FFM analyzeOverdraw(SegmentAllocator __allocator, @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride);
        @FFMByValue MeshoptCoverageStatistics.FFM analyzeCoverage(SegmentAllocator __allocator, @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride);
        long buildMeshlets(@FFMPointer long meshlets, @FFMPointer long meshlet_vertices, @FFMPointer long meshlet_triangles, @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride, long max_vertices, long max_triangles, float cone_weight);
        long buildMeshletsScan(@FFMPointer long meshlets, @FFMPointer long meshlet_vertices, @FFMPointer long meshlet_triangles, @FFMPointer long indices, long index_count, long vertex_count, long max_vertices, long max_triangles);
        long buildMeshletsBound(long index_count, long max_vertices, long max_triangles);
        long buildMeshletsFlex(@FFMPointer long meshlets, @FFMPointer long meshlet_vertices, @FFMPointer long meshlet_triangles, @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride, long max_vertices, long min_triangles, long max_triangles, float cone_weight, float split_factor);
        long buildMeshletsSpatial(@FFMPointer long meshlets, @FFMPointer long meshlet_vertices, @FFMPointer long meshlet_triangles, @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride, long max_vertices, long min_triangles, long max_triangles, float fill_weight);
        void optimizeMeshlet(@FFMPointer long meshlet_vertices, @FFMPointer long meshlet_triangles, long triangle_count, long vertex_count);
        void optimizeMeshletLevel(@FFMPointer long meshlet_vertices, long vertex_count, @FFMPointer long meshlet_triangles, long triangle_count, int level);
        @FFMByValue MeshoptBounds.FFM computeClusterBounds(SegmentAllocator __allocator, @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride);
        @FFMByValue MeshoptBounds.FFM computeMeshletBounds(SegmentAllocator __allocator, @FFMPointer long meshlet_vertices, @FFMPointer long meshlet_triangles, long triangle_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride);
        @FFMByValue MeshoptBounds.FFM computeSphereBounds(SegmentAllocator __allocator, @FFMPointer long positions, long count, long positions_stride, @FFMNullable @FFMPointer long radii, long radii_stride);
        long extractMeshletIndices(@FFMPointer long vertices, @FFMPointer long triangles, @FFMPointer long indices, long index_count);
        long partitionClusters(@FFMPointer long destination, @FFMPointer long cluster_indices, long total_index_count, @FFMPointer long cluster_index_counts, long cluster_count, @FFMNullable @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride, long target_partition_size);
        void spatialSortRemap(@FFMPointer long destination, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride);
        void spatialSortTriangles(@FFMPointer long destination, @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride);
        void spatialClusterPoints(@FFMPointer long destination, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride, long cluster_size);
        long opacityMapMeasure(@FFMPointer long levels, @FFMPointer long sources, @FFMPointer long omm_indices, @FFMPointer long indices, long index_count, @FFMPointer long vertex_uvs, long vertex_count, long vertex_uvs_stride, @FFMUnsigned int texture_width, @FFMUnsigned int texture_height, int max_level, float target_edge);
        void opacityMapRasterize(@FFMPointer long result, int level, int states, @FFMPointer long uv0, @FFMPointer long uv1, @FFMPointer long uv2, @FFMPointer long texture_data, long texture_stride, long texture_pitch, @FFMUnsigned int texture_width, @FFMUnsigned int texture_height);
        long opacityMapEntrySize(int level, int states);
        long opacityMapCompact(@FFMPointer long data, long data_size, @FFMPointer long levels, @FFMPointer long offsets, long omm_count, @FFMPointer long omm_indices, long triangle_count, int states);
        void generateTangents(@FFMPointer long result, @FFMNullable @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride, @FFMPointer long vertex_normals, long vertex_normals_stride, @FFMPointer long vertex_uvs, long vertex_uvs_stride, @FFMUnsigned int options);
        void generateNormals(@FFMPointer long result, @FFMNullable @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride, float crease_angle, float smoothing);
        long remesh(@FFMNullable @FFMPointer long destination, long max_triangle_count, @FFMPointer long indices, long index_count, @FFMPointer long vertex_positions, long vertex_count, long vertex_positions_stride, int resolution, @FFMUnsigned int options);
        int quantizeUnorm_ref(float v, int N);
        int quantizeSnorm_ref(float v, int N);
        @FFMName("meshopt_quantizeHalf")
        short quantizeHalf_ref(float v);
        @FFMName("meshopt_quantizeFloat")
        float quantizeFloat_ref(float v, int N);
        @FFMName("meshopt_dequantizeHalf")
        float dequantizeHalf_ref(@FFMUnsigned short h);
        int computePositionExponent(@FFMPointer long minv, @FFMPointer long maxv, int min_exp, int max_bits);
        void setAllocator(@FFMPointer long allocate, @FFMPointer long deallocate);
    }

    /** Returns the meshoptimizer {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return MESHOPTIMIZER;
    }

    public static final int MESHOPTIMIZER_VERSION = 1030;

    public static final int
        meshopt_EncodeExpSeparate        = 0,
        meshopt_EncodeExpSharedVector    = 1,
        meshopt_EncodeExpSharedComponent = 2,
        meshopt_EncodeExpClamped         = 3;

    public static final int
        meshopt_SimplifyLockBorder      = 1 << 0,
        meshopt_SimplifySparse          = 1 << 1,
        meshopt_SimplifyErrorAbsolute   = 1 << 2,
        meshopt_SimplifyPrune           = 1 << 3,
        meshopt_SimplifyRegularize      = 1 << 4,
        meshopt_SimplifyPermissive      = 1 << 5,
        meshopt_SimplifyRegularizeLight = 1 << 6,
        meshopt_SimplifyPreserveFolds   = 1 << 7,
        meshopt_SimplifyErrorClamped    = 1 << 8;

    public static final int
        meshopt_SimplifyVertex_Lock     = 1 << 0,
        meshopt_SimplifyVertex_Protect  = 1 << 1,
        meshopt_SimplifyVertex_Priority = 1 << 2;

    public static final int
        meshopt_TangentCompatible   = 1 << 0,
        meshopt_TangentZeroFallback = 1 << 1;

    public static final int
        meshopt_RemeshShell = 1 << 0,
        meshopt_RemeshSolve = 1 << 1;

    protected MeshOptimizer() {
        throw new UnsupportedOperationException();
    }

    // --- [ meshopt_generateVertexRemap ] ---

    /** {@code size_t meshopt_generateVertexRemap(unsigned int * destination, unsigned int const * indices, size_t index_count, void const * vertices, size_t vertex_count, size_t vertex_size)} */
    public static @NativeType("size_t") long meshopt_generateVertexRemap(@NativeType("unsigned int *") IntBuffer destination, @Nullable @NativeType("unsigned int const *") IntBuffer indices, @NativeType("size_t") long index_count, @NativeType("void const *") ByteBuffer vertices, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_size) {
        if (CHECKS) {
            check(destination, vertex_count);
            checkSafe(indices, index_count);
            check(vertices, vertex_count * vertex_size);
        }
        return $.generateVertexRemap(memAddress(destination), memAddressSafe(indices), index_count, memAddress(vertices), vertex_count, vertex_size);
    }

    // --- [ meshopt_generateVertexRemapMulti ] ---

    /** {@code size_t meshopt_generateVertexRemapMulti(unsigned int * destination, unsigned int const * indices, size_t index_count, size_t vertex_count, struct meshopt_Stream const * streams, size_t stream_count)} */
    public static long nmeshopt_generateVertexRemapMulti(long destination, long indices, long index_count, long vertex_count, long streams, long stream_count) {
        if (CHECKS) {
            Struct.validate(streams, (int)stream_count, MeshoptStream.SIZEOF, MeshoptStream::validate);
        }
        return $.generateVertexRemapMulti(destination, indices, index_count, vertex_count, streams, stream_count);
    }

    /** {@code size_t meshopt_generateVertexRemapMulti(unsigned int * destination, unsigned int const * indices, size_t index_count, size_t vertex_count, struct meshopt_Stream const * streams, size_t stream_count)} */
    public static @NativeType("size_t") long meshopt_generateVertexRemapMulti(@NativeType("unsigned int *") IntBuffer destination, @Nullable @NativeType("unsigned int const *") IntBuffer indices, @NativeType("size_t") long vertex_count, @NativeType("struct meshopt_Stream const *") MeshoptStream.Buffer streams) {
        if (CHECKS) {
            check(destination, vertex_count);
        }
        return nmeshopt_generateVertexRemapMulti(memAddress(destination), memAddressSafe(indices), indices == null ? vertex_count : Integer.toUnsignedLong(remainingSafe(indices)), vertex_count, streams.address(), streams.remaining());
    }

    // --- [ meshopt_generateVertexRemapCustom ] ---

    /** {@code size_t meshopt_generateVertexRemapCustom(unsigned int * destination, unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride, int (*) (void *, unsigned int, unsigned int) callback, void * context)} */
    public static @NativeType("size_t") long meshopt_generateVertexRemapCustom(@NativeType("unsigned int *") IntBuffer destination, @Nullable @NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, @Nullable @NativeType("int (*) (void *, unsigned int, unsigned int)") MeshoptEquals callback, @NativeType("void *") long context) {
        if (CHECKS) {
            check(destination, vertex_count);
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        return $.generateVertexRemapCustom(memAddress(destination), memAddressSafe(indices), indices == null ? vertex_count : Integer.toUnsignedLong(remainingSafe(indices)), memAddress(vertex_positions), vertex_count, vertex_positions_stride, memAddressSafe(callback), context);
    }

    // --- [ meshopt_remapVertexBuffer ] ---

    /** {@code void meshopt_remapVertexBuffer(void * destination, void const * vertices, size_t vertex_count, size_t vertex_size, unsigned int const * remap)} */
    public static void meshopt_remapVertexBuffer(@NativeType("void *") ByteBuffer destination, @NativeType("void const *") ByteBuffer vertices, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_size, @NativeType("unsigned int const *") IntBuffer remap) {
        if (CHECKS) {
            check(vertices, vertex_count * vertex_size);
            check(remap, vertex_count);
        }
        $.remapVertexBuffer(memAddress(destination), memAddress(vertices), vertex_count, vertex_size, memAddress(remap));
    }

    // --- [ meshopt_remapIndexBuffer ] ---

    /** {@code void meshopt_remapIndexBuffer(unsigned int * destination, unsigned int const * indices, size_t index_count, unsigned int const * remap)} */
    public static void meshopt_remapIndexBuffer(@NativeType("unsigned int *") IntBuffer destination, @Nullable @NativeType("unsigned int const *") IntBuffer indices, @NativeType("size_t") long index_count, @NativeType("unsigned int const *") IntBuffer remap) {
        if (CHECKS) {
            check(destination, index_count);
            checkSafe(indices, index_count);
        }
        $.remapIndexBuffer(memAddress(destination), memAddressSafe(indices), index_count, memAddress(remap));
    }

    // --- [ meshopt_filterIndexBuffer ] ---

    /** {@code size_t meshopt_filterIndexBuffer(unsigned int * destination, unsigned int const * indices, size_t index_count, void const * vertices, size_t vertex_count, size_t vertex_size, size_t vertex_stride)} */
    public static @NativeType("size_t") long meshopt_filterIndexBuffer(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("void const *") ByteBuffer vertices, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_size, @NativeType("size_t") long vertex_stride) {
        if (CHECKS) {
            check(destination, indices.remaining());
            check(vertices, vertex_count * vertex_stride);
        }
        return $.filterIndexBuffer(memAddress(destination), memAddress(indices), (long)indices.remaining(), memAddress(vertices), vertex_count, vertex_size, vertex_stride);
    }

    // --- [ meshopt_filterIndexBufferMulti ] ---

    /** {@code size_t meshopt_filterIndexBufferMulti(unsigned int * destination, unsigned int const * indices, size_t index_count, size_t vertex_count, struct meshopt_Stream const * streams, size_t stream_count)} */
    public static long nmeshopt_filterIndexBufferMulti(long destination, long indices, long index_count, long vertex_count, long streams, long stream_count) {
        if (CHECKS) {
            Struct.validate(streams, (int)stream_count, MeshoptStream.SIZEOF, MeshoptStream::validate);
        }
        return $.filterIndexBufferMulti(destination, indices, index_count, vertex_count, streams, stream_count);
    }

    /** {@code size_t meshopt_filterIndexBufferMulti(unsigned int * destination, unsigned int const * indices, size_t index_count, size_t vertex_count, struct meshopt_Stream const * streams, size_t stream_count)} */
    public static @NativeType("size_t") long meshopt_filterIndexBufferMulti(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("size_t") long vertex_count, @NativeType("struct meshopt_Stream const *") MeshoptStream.Buffer streams) {
        if (CHECKS) {
            check(destination, indices.remaining());
        }
        return nmeshopt_filterIndexBufferMulti(memAddress(destination), memAddress(indices), indices.remaining(), vertex_count, streams.address(), streams.remaining());
    }

    // --- [ meshopt_generateShadowIndexBuffer ] ---

    /** {@code void meshopt_generateShadowIndexBuffer(unsigned int * destination, unsigned int const * indices, size_t index_count, void const * vertices, size_t vertex_count, size_t vertex_size, size_t vertex_stride)} */
    public static void meshopt_generateShadowIndexBuffer(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("void const *") ByteBuffer vertices, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_size, @NativeType("size_t") long vertex_stride) {
        if (CHECKS) {
            check(destination, indices.remaining());
            check(vertices, vertex_count * vertex_stride);
        }
        $.generateShadowIndexBuffer(memAddress(destination), memAddress(indices), (long)indices.remaining(), memAddress(vertices), vertex_count, vertex_size, vertex_stride);
    }

    // --- [ meshopt_generateShadowIndexBufferMulti ] ---

    /** {@code void meshopt_generateShadowIndexBufferMulti(unsigned int * destination, unsigned int const * indices, size_t index_count, size_t vertex_count, struct meshopt_Stream const * streams, size_t stream_count)} */
    public static void nmeshopt_generateShadowIndexBufferMulti(long destination, long indices, long index_count, long vertex_count, long streams, long stream_count) {
        if (CHECKS) {
            Struct.validate(streams, (int)stream_count, MeshoptStream.SIZEOF, MeshoptStream::validate);
        }
        $.generateShadowIndexBufferMulti(destination, indices, index_count, vertex_count, streams, stream_count);
    }

    /** {@code void meshopt_generateShadowIndexBufferMulti(unsigned int * destination, unsigned int const * indices, size_t index_count, size_t vertex_count, struct meshopt_Stream const * streams, size_t stream_count)} */
    public static void meshopt_generateShadowIndexBufferMulti(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("size_t") long vertex_count, @NativeType("struct meshopt_Stream const *") MeshoptStream.Buffer streams) {
        if (CHECKS) {
            check(destination, indices.remaining());
        }
        nmeshopt_generateShadowIndexBufferMulti(memAddress(destination), memAddress(indices), indices.remaining(), vertex_count, streams.address(), streams.remaining());
    }

    // --- [ meshopt_generatePositionRemap ] ---

    /** {@code void meshopt_generatePositionRemap(unsigned int * destination, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride)} */
    public static void meshopt_generatePositionRemap(@NativeType("unsigned int *") IntBuffer destination, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride) {
        if (CHECKS) {
            check(destination, vertex_count);
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        $.generatePositionRemap(memAddress(destination), memAddress(vertex_positions), vertex_count, vertex_positions_stride);
    }

    // --- [ meshopt_generateAdjacencyIndexBuffer ] ---

    /** {@code void meshopt_generateAdjacencyIndexBuffer(unsigned int * destination, unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride)} */
    public static void meshopt_generateAdjacencyIndexBuffer(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride) {
        if (CHECKS) {
            check(destination, indices.remaining() << 1);
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        $.generateAdjacencyIndexBuffer(memAddress(destination), memAddress(indices), (long)indices.remaining(), memAddress(vertex_positions), vertex_count, vertex_positions_stride);
    }

    // --- [ meshopt_generateTessellationIndexBuffer ] ---

    /** {@code void meshopt_generateTessellationIndexBuffer(unsigned int * destination, unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride)} */
    public static void meshopt_generateTessellationIndexBuffer(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride) {
        if (CHECKS) {
            check(destination, indices.remaining() << 2);
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        $.generateTessellationIndexBuffer(memAddress(destination), memAddress(indices), (long)indices.remaining(), memAddress(vertex_positions), vertex_count, vertex_positions_stride);
    }

    // --- [ meshopt_generateProvokingIndexBuffer ] ---

    /** {@code size_t meshopt_generateProvokingIndexBuffer(unsigned int * destination, unsigned int * reorder, unsigned int const * indices, size_t index_count, size_t vertex_count)} */
    public static @NativeType("size_t") long meshopt_generateProvokingIndexBuffer(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int *") IntBuffer reorder, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("size_t") long index_count, @NativeType("size_t") long vertex_count) {
        if (CHECKS) {
            check(destination, index_count);
            check(reorder, vertex_count + index_count / 3);
            check(indices, index_count);
        }
        return $.generateProvokingIndexBuffer(memAddress(destination), memAddress(reorder), memAddress(indices), index_count, vertex_count);
    }

    // --- [ meshopt_optimizeVertexCache ] ---

    /** {@code void meshopt_optimizeVertexCache(unsigned int * destination, unsigned int const * indices, size_t index_count, size_t vertex_count)} */
    public static void meshopt_optimizeVertexCache(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("size_t") long vertex_count) {
        if (CHECKS) {
            check(destination, indices.remaining());
        }
        $.optimizeVertexCache(memAddress(destination), memAddress(indices), (long)indices.remaining(), vertex_count);
    }

    // --- [ meshopt_optimizeVertexCacheStrip ] ---

    /** {@code void meshopt_optimizeVertexCacheStrip(unsigned int * destination, unsigned int const * indices, size_t index_count, size_t vertex_count)} */
    public static void meshopt_optimizeVertexCacheStrip(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("size_t") long vertex_count) {
        if (CHECKS) {
            check(destination, indices.remaining());
        }
        $.optimizeVertexCacheStrip(memAddress(destination), memAddress(indices), (long)indices.remaining(), vertex_count);
    }

    // --- [ meshopt_optimizeVertexCacheFifo ] ---

    /** {@code void meshopt_optimizeVertexCacheFifo(unsigned int * destination, unsigned int const * indices, size_t index_count, size_t vertex_count, unsigned int cache_size)} */
    public static void meshopt_optimizeVertexCacheFifo(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("size_t") long vertex_count, @NativeType("unsigned int") int cache_size) {
        if (CHECKS) {
            check(destination, indices.remaining());
        }
        $.optimizeVertexCacheFifo(memAddress(destination), memAddress(indices), (long)indices.remaining(), vertex_count, cache_size);
    }

    // --- [ meshopt_optimizeOverdraw ] ---

    /** {@code void meshopt_optimizeOverdraw(unsigned int * destination, unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride, float threshold)} */
    public static void meshopt_optimizeOverdraw(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, float threshold) {
        if (CHECKS) {
            check(destination, indices.remaining());
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        $.optimizeOverdraw(memAddress(destination), memAddress(indices), (long)indices.remaining(), memAddress(vertex_positions), vertex_count, vertex_positions_stride, threshold);
    }

    // --- [ meshopt_optimizeVertexFetch ] ---

    /** {@code size_t meshopt_optimizeVertexFetch(void * destination, unsigned int * indices, size_t index_count, void const * vertices, size_t vertex_count, size_t vertex_size)} */
    public static @NativeType("size_t") long meshopt_optimizeVertexFetch(@NativeType("void *") ByteBuffer destination, @NativeType("unsigned int *") IntBuffer indices, @NativeType("void const *") ByteBuffer vertices, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_size) {
        if (CHECKS) {
            check(destination, vertex_count * vertex_size);
            check(vertices, vertex_count * vertex_size);
        }
        return $.optimizeVertexFetch(memAddress(destination), memAddress(indices), (long)indices.remaining(), memAddress(vertices), vertex_count, vertex_size);
    }

    // --- [ meshopt_optimizeVertexFetchRemap ] ---

    /** {@code size_t meshopt_optimizeVertexFetchRemap(unsigned int * destination, unsigned int const * indices, size_t index_count, size_t vertex_count)} */
    public static @NativeType("size_t") long meshopt_optimizeVertexFetchRemap(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices) {
        return $.optimizeVertexFetchRemap(memAddress(destination), memAddress(indices), (long)indices.remaining(), (long)destination.remaining());
    }

    // --- [ meshopt_encodeIndexBuffer ] ---

    /** {@code size_t meshopt_encodeIndexBuffer(unsigned char * buffer, size_t buffer_size, unsigned int const * indices, size_t index_count)} */
    public static @NativeType("size_t") long meshopt_encodeIndexBuffer(@NativeType("unsigned char *") ByteBuffer buffer, @NativeType("unsigned int const *") IntBuffer indices) {
        return $.encodeIndexBuffer(memAddress(buffer), (long)buffer.remaining(), memAddress(indices), (long)indices.remaining());
    }

    // --- [ meshopt_encodeIndexBufferBound ] ---

    /** {@code size_t meshopt_encodeIndexBufferBound(size_t index_count, size_t vertex_count)} */
    public static @NativeType("size_t") long meshopt_encodeIndexBufferBound(@NativeType("size_t") long index_count, @NativeType("size_t") long vertex_count) {
        return $.encodeIndexBufferBound(index_count, vertex_count);
    }

    // --- [ meshopt_encodeIndexVersion ] ---

    /** {@code void meshopt_encodeIndexVersion(int version)} */
    public static void meshopt_encodeIndexVersion(int version) {
        $.encodeIndexVersion(version);
    }

    // --- [ meshopt_decodeIndexBuffer ] ---

    /** {@code int meshopt_decodeIndexBuffer(void * destination, size_t index_count, size_t index_size, unsigned char const * buffer, size_t buffer_size)} */
    public static int meshopt_decodeIndexBuffer(@NativeType("void *") ByteBuffer destination, @NativeType("size_t") long index_count, @NativeType("size_t") long index_size, @NativeType("unsigned char const *") ByteBuffer buffer) {
        if (CHECKS) {
            check(destination, index_count * index_size);
        }
        return $.decodeIndexBuffer(memAddress(destination), index_count, index_size, memAddress(buffer), (long)buffer.remaining());
    }

    // --- [ meshopt_decodeIndexVersion ] ---

    /** {@code int meshopt_decodeIndexVersion(unsigned char const * buffer, size_t buffer_size)} */
    public static int meshopt_decodeIndexVersion(@NativeType("unsigned char const *") ByteBuffer buffer) {
        return $.decodeIndexVersion(memAddress(buffer), (long)buffer.remaining());
    }

    // --- [ meshopt_encodeIndexSequence ] ---

    /** {@code size_t meshopt_encodeIndexSequence(unsigned char * buffer, size_t buffer_size, unsigned int const * indices, size_t index_count)} */
    public static @NativeType("size_t") long meshopt_encodeIndexSequence(@NativeType("unsigned char *") ByteBuffer buffer, @NativeType("unsigned int const *") IntBuffer indices) {
        return $.encodeIndexSequence(memAddress(buffer), (long)buffer.remaining(), memAddress(indices), (long)indices.remaining());
    }

    // --- [ meshopt_encodeIndexSequenceBound ] ---

    /** {@code size_t meshopt_encodeIndexSequenceBound(size_t index_count, size_t vertex_count)} */
    public static @NativeType("size_t") long meshopt_encodeIndexSequenceBound(@NativeType("size_t") long index_count, @NativeType("size_t") long vertex_count) {
        return $.encodeIndexSequenceBound(index_count, vertex_count);
    }

    // --- [ meshopt_decodeIndexSequence ] ---

    /** {@code int meshopt_decodeIndexSequence(void * destination, size_t index_count, size_t index_size, unsigned char const * buffer, size_t buffer_size)} */
    public static int meshopt_decodeIndexSequence(@NativeType("void *") ByteBuffer destination, @NativeType("size_t") long index_count, @NativeType("size_t") long index_size, @NativeType("unsigned char const *") ByteBuffer buffer) {
        if (CHECKS) {
            check(destination, index_count * index_size);
        }
        return $.decodeIndexSequence(memAddress(destination), index_count, index_size, memAddress(buffer), (long)buffer.remaining());
    }

    // --- [ meshopt_encodeMeshlet ] ---

    /** {@code size_t meshopt_encodeMeshlet(unsigned char * buffer, size_t buffer_size, unsigned int const * vertices, size_t vertex_count, unsigned char const * triangles, size_t triangle_count)} */
    public static @NativeType("size_t") long meshopt_encodeMeshlet(@NativeType("unsigned char *") ByteBuffer buffer, @Nullable @NativeType("unsigned int const *") IntBuffer vertices, @NativeType("unsigned char const *") ByteBuffer triangles) {
        return $.encodeMeshlet(memAddress(buffer), (long)buffer.remaining(), memAddressSafe(vertices), (long)remainingSafe(vertices), memAddress(triangles), Integer.toUnsignedLong(triangles.remaining()) / 3);
    }

    // --- [ meshopt_encodeMeshletBound ] ---

    /** {@code size_t meshopt_encodeMeshletBound(size_t max_vertices, size_t max_triangles)} */
    public static @NativeType("size_t") long meshopt_encodeMeshletBound(@NativeType("size_t") long max_vertices, @NativeType("size_t") long max_triangles) {
        return $.encodeMeshletBound(max_vertices, max_triangles);
    }

    // --- [ meshopt_decodeMeshlet ] ---

    /** {@code int meshopt_decodeMeshlet(void * vertices, size_t vertex_count, size_t vertex_size, void * triangles, size_t triangle_count, size_t triangle_size, unsigned char const * buffer, size_t buffer_size)} */
    public static int meshopt_decodeMeshlet(@Nullable @NativeType("void *") ByteBuffer vertices, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_size, @NativeType("void *") ByteBuffer triangles, @NativeType("size_t") long triangle_count, @NativeType("size_t") long triangle_size, @NativeType("unsigned char const *") ByteBuffer buffer) {
        if (CHECKS) {
            checkSafe(vertices, (vertex_count * vertex_size + 3) & ~3L);
            check(triangles, (triangle_count * triangle_size + 3) & ~3L);
        }
        return $.decodeMeshlet(memAddressSafe(vertices), vertex_count, vertex_size, memAddress(triangles), triangle_count, triangle_size, memAddress(buffer), (long)buffer.remaining());
    }

    // --- [ meshopt_decodeMeshletRaw ] ---

    /** {@code int meshopt_decodeMeshletRaw(unsigned int * vertices, size_t vertex_count, unsigned int * triangles, size_t triangle_count, unsigned char const * buffer, size_t buffer_size)} */
    public static int meshopt_decodeMeshletRaw(@Nullable @NativeType("unsigned int *") IntBuffer vertices, @NativeType("size_t") long vertex_count, @NativeType("unsigned int *") IntBuffer triangles, @NativeType("size_t") long triangle_count, @NativeType("unsigned char const *") ByteBuffer buffer) {
        if (CHECKS) {
            checkSafe(vertices, (vertex_count + 3) & ~3L);
            check(triangles, (triangle_count + 3) & ~3L);
        }
        return $.decodeMeshletRaw(memAddressSafe(vertices), vertex_count, memAddress(triangles), triangle_count, memAddress(buffer), (long)buffer.remaining());
    }

    // --- [ meshopt_encodeVertexBuffer ] ---

    /** {@code size_t meshopt_encodeVertexBuffer(unsigned char * buffer, size_t buffer_size, void const * vertices, size_t vertex_count, size_t vertex_size)} */
    public static @NativeType("size_t") long meshopt_encodeVertexBuffer(@NativeType("unsigned char *") ByteBuffer buffer, @NativeType("void const *") ByteBuffer vertices, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_size) {
        if (CHECKS) {
            check(vertices, vertex_count * vertex_size);
        }
        return $.encodeVertexBuffer(memAddress(buffer), (long)buffer.remaining(), memAddress(vertices), vertex_count, vertex_size);
    }

    // --- [ meshopt_encodeVertexBufferBound ] ---

    /** {@code size_t meshopt_encodeVertexBufferBound(size_t vertex_count, size_t vertex_size)} */
    public static @NativeType("size_t") long meshopt_encodeVertexBufferBound(@NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_size) {
        return $.encodeVertexBufferBound(vertex_count, vertex_size);
    }

    // --- [ meshopt_encodeVertexBufferLevel ] ---

    /** {@code size_t meshopt_encodeVertexBufferLevel(unsigned char * buffer, size_t buffer_size, void const * vertices, size_t vertex_count, size_t vertex_size, int level, int version)} */
    public static @NativeType("size_t") long meshopt_encodeVertexBufferLevel(@NativeType("unsigned char *") ByteBuffer buffer, @NativeType("void const *") ByteBuffer vertices, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_size, int level, int version) {
        if (CHECKS) {
            check(vertices, vertex_count * vertex_size);
        }
        return $.encodeVertexBufferLevel(memAddress(buffer), (long)buffer.remaining(), memAddress(vertices), vertex_count, vertex_size, level, version);
    }

    // --- [ meshopt_encodeVertexVersion ] ---

    /** {@code void meshopt_encodeVertexVersion(int version)} */
    public static void meshopt_encodeVertexVersion(int version) {
        $.encodeVertexVersion(version);
    }

    // --- [ meshopt_decodeVertexBuffer ] ---

    /** {@code int meshopt_decodeVertexBuffer(void * destination, size_t vertex_count, size_t vertex_size, unsigned char const * buffer, size_t buffer_size)} */
    public static int meshopt_decodeVertexBuffer(@NativeType("void *") ByteBuffer destination, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_size, @NativeType("unsigned char const *") ByteBuffer buffer) {
        if (CHECKS) {
            check(destination, vertex_count * vertex_size);
        }
        return $.decodeVertexBuffer(memAddress(destination), vertex_count, vertex_size, memAddress(buffer), (long)buffer.remaining());
    }

    // --- [ meshopt_decodeVertexVersion ] ---

    /** {@code int meshopt_decodeVertexVersion(unsigned char const * buffer, size_t buffer_size)} */
    public static int meshopt_decodeVertexVersion(@NativeType("unsigned char const *") ByteBuffer buffer) {
        return $.decodeVertexVersion(memAddress(buffer), (long)buffer.remaining());
    }

    // --- [ meshopt_decodeFilterOct ] ---

    /** {@code void meshopt_decodeFilterOct(void * buffer, size_t count, size_t stride)} */
    public static void meshopt_decodeFilterOct(@NativeType("void *") ByteBuffer buffer, @NativeType("size_t") long count, @NativeType("size_t") long stride) {
        if (CHECKS) {
            check(buffer, count * stride);
        }
        $.decodeFilterOct(memAddress(buffer), count, stride);
    }

    /** {@code void meshopt_decodeFilterOct(void * buffer, size_t count, size_t stride)} */
    public static void meshopt_decodeFilterOct(@NativeType("void *") ShortBuffer buffer, @NativeType("size_t") long count, @NativeType("size_t") long stride) {
        if (CHECKS) {
            check(buffer, (count * stride) >> 1);
        }
        $.decodeFilterOct(memAddress(buffer), count, stride);
    }

    // --- [ meshopt_decodeFilterQuat ] ---

    /** {@code void meshopt_decodeFilterQuat(void * buffer, size_t count, size_t stride)} */
    public static void meshopt_decodeFilterQuat(@NativeType("void *") ByteBuffer buffer, @NativeType("size_t") long count, @NativeType("size_t") long stride) {
        if (CHECKS) {
            check(buffer, count * stride);
        }
        $.decodeFilterQuat(memAddress(buffer), count, stride);
    }

    /** {@code void meshopt_decodeFilterQuat(void * buffer, size_t count, size_t stride)} */
    public static void meshopt_decodeFilterQuat(@NativeType("void *") ShortBuffer buffer, @NativeType("size_t") long count, @NativeType("size_t") long stride) {
        if (CHECKS) {
            check(buffer, (count * stride) >> 1);
        }
        $.decodeFilterQuat(memAddress(buffer), count, stride);
    }

    // --- [ meshopt_decodeFilterExp ] ---

    /** {@code void meshopt_decodeFilterExp(void * buffer, size_t count, size_t stride)} */
    public static void meshopt_decodeFilterExp(@NativeType("void *") ByteBuffer buffer, @NativeType("size_t") long count, @NativeType("size_t") long stride) {
        if (CHECKS) {
            check(buffer, count * stride);
        }
        $.decodeFilterExp(memAddress(buffer), count, stride);
    }

    /** {@code void meshopt_decodeFilterExp(void * buffer, size_t count, size_t stride)} */
    public static void meshopt_decodeFilterExp(@NativeType("void *") IntBuffer buffer, @NativeType("size_t") long count, @NativeType("size_t") long stride) {
        if (CHECKS) {
            check(buffer, (count * stride) >> 2);
        }
        $.decodeFilterExp(memAddress(buffer), count, stride);
    }

    // --- [ meshopt_decodeFilterColor ] ---

    /** {@code void meshopt_decodeFilterColor(void * buffer, size_t count, size_t stride)} */
    public static void meshopt_decodeFilterColor(@NativeType("void *") ByteBuffer buffer, @NativeType("size_t") long count, @NativeType("size_t") long stride) {
        if (CHECKS) {
            check(buffer, count * stride);
        }
        $.decodeFilterColor(memAddress(buffer), count, stride);
    }

    /** {@code void meshopt_decodeFilterColor(void * buffer, size_t count, size_t stride)} */
    public static void meshopt_decodeFilterColor(@NativeType("void *") ShortBuffer buffer, @NativeType("size_t") long count, @NativeType("size_t") long stride) {
        if (CHECKS) {
            check(buffer, (count * stride) >> 1);
        }
        $.decodeFilterColor(memAddress(buffer), count, stride);
    }

    // --- [ meshopt_encodeFilterOct ] ---

    /** {@code void meshopt_encodeFilterOct(void * destination, size_t count, size_t stride, int bits, float const * data)} */
    public static void meshopt_encodeFilterOct(@NativeType("void *") ByteBuffer destination, @NativeType("size_t") long count, @NativeType("size_t") long stride, int bits, @NativeType("float const *") FloatBuffer data) {
        if (CHECKS) {
            check(destination, count * stride);
            check(data, count * 4);
        }
        $.encodeFilterOct(memAddress(destination), count, stride, bits, memAddress(data));
    }

    /** {@code void meshopt_encodeFilterOct(void * destination, size_t count, size_t stride, int bits, float const * data)} */
    public static void meshopt_encodeFilterOct(@NativeType("void *") ShortBuffer destination, @NativeType("size_t") long count, @NativeType("size_t") long stride, int bits, @NativeType("float const *") FloatBuffer data) {
        if (CHECKS) {
            check(destination, (count * stride) >> 1);
            check(data, count * 4);
        }
        $.encodeFilterOct(memAddress(destination), count, stride, bits, memAddress(data));
    }

    // --- [ meshopt_encodeFilterQuat ] ---

    /** {@code void meshopt_encodeFilterQuat(void * destination, size_t count, size_t stride, int bits, float const * data)} */
    public static void meshopt_encodeFilterQuat(@NativeType("void *") ByteBuffer destination, @NativeType("size_t") long count, @NativeType("size_t") long stride, int bits, @NativeType("float const *") FloatBuffer data) {
        if (CHECKS) {
            check(destination, count * stride);
            check(data, count * 4);
        }
        $.encodeFilterQuat(memAddress(destination), count, stride, bits, memAddress(data));
    }

    /** {@code void meshopt_encodeFilterQuat(void * destination, size_t count, size_t stride, int bits, float const * data)} */
    public static void meshopt_encodeFilterQuat(@NativeType("void *") ShortBuffer destination, @NativeType("size_t") long count, @NativeType("size_t") long stride, int bits, @NativeType("float const *") FloatBuffer data) {
        if (CHECKS) {
            check(destination, (count * stride) >> 1);
            check(data, count * 4);
        }
        $.encodeFilterQuat(memAddress(destination), count, stride, bits, memAddress(data));
    }

    // --- [ meshopt_encodeFilterExp ] ---

    /** {@code void meshopt_encodeFilterExp(void * destination, size_t count, size_t stride, int bits, float const * data, enum meshopt_EncodeExpMode mode)} */
    public static void meshopt_encodeFilterExp(@NativeType("void *") ByteBuffer destination, @NativeType("size_t") long count, @NativeType("size_t") long stride, int bits, @NativeType("float const *") FloatBuffer data, @NativeType("enum meshopt_EncodeExpMode") int mode) {
        if (CHECKS) {
            check(destination, count * stride);
            check(data, count * (stride >> 2));
        }
        $.encodeFilterExp(memAddress(destination), count, stride, bits, memAddress(data), mode);
    }

    /** {@code void meshopt_encodeFilterExp(void * destination, size_t count, size_t stride, int bits, float const * data, enum meshopt_EncodeExpMode mode)} */
    public static void meshopt_encodeFilterExp(@NativeType("void *") IntBuffer destination, @NativeType("size_t") long count, @NativeType("size_t") long stride, int bits, @NativeType("float const *") FloatBuffer data, @NativeType("enum meshopt_EncodeExpMode") int mode) {
        if (CHECKS) {
            check(destination, (count * stride) >> 2);
            check(data, count * (stride >> 2));
        }
        $.encodeFilterExp(memAddress(destination), count, stride, bits, memAddress(data), mode);
    }

    // --- [ meshopt_encodeFilterColor ] ---

    /** {@code void meshopt_encodeFilterColor(void * destination, size_t count, size_t stride, int bits, float const * data)} */
    public static void meshopt_encodeFilterColor(@NativeType("void *") ByteBuffer destination, @NativeType("size_t") long count, @NativeType("size_t") long stride, int bits, @NativeType("float const *") FloatBuffer data) {
        if (CHECKS) {
            check(destination, count * stride);
            check(data, count * 4);
        }
        $.encodeFilterColor(memAddress(destination), count, stride, bits, memAddress(data));
    }

    /** {@code void meshopt_encodeFilterColor(void * destination, size_t count, size_t stride, int bits, float const * data)} */
    public static void meshopt_encodeFilterColor(@NativeType("void *") ShortBuffer destination, @NativeType("size_t") long count, @NativeType("size_t") long stride, int bits, @NativeType("float const *") FloatBuffer data) {
        if (CHECKS) {
            check(destination, (count * stride) >> 1);
            check(data, count * 4);
        }
        $.encodeFilterColor(memAddress(destination), count, stride, bits, memAddress(data));
    }

    // --- [ meshopt_simplify ] ---

    /** {@code size_t meshopt_simplify(unsigned int * destination, unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride, size_t target_index_count, float target_error, unsigned int options, float * result_error)} */
    public static @NativeType("size_t") long meshopt_simplify(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, @NativeType("size_t") long target_index_count, float target_error, @NativeType("unsigned int") int options, @Nullable @NativeType("float *") FloatBuffer result_error) {
        if (CHECKS) {
            check(destination, indices.remaining());
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
            checkSafe(result_error, 1);
        }
        return $.simplify(memAddress(destination), memAddress(indices), (long)indices.remaining(), memAddress(vertex_positions), vertex_count, vertex_positions_stride, target_index_count, target_error, options, memAddressSafe(result_error));
    }

    // --- [ meshopt_simplifyWithAttributes ] ---

    /** {@code size_t meshopt_simplifyWithAttributes(unsigned int * destination, unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride, float const * vertex_attributes, size_t vertex_attributes_stride, float const * attribute_weights, size_t attribute_count, unsigned char const * vertex_lock, size_t target_index_count, float target_error, unsigned int options, float * result_error)} */
    public static @NativeType("size_t") long meshopt_simplifyWithAttributes(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, @NativeType("float const *") FloatBuffer vertex_attributes, @NativeType("size_t") long vertex_attributes_stride, @NativeType("float const *") FloatBuffer attribute_weights, @Nullable @NativeType("unsigned char const *") ByteBuffer vertex_lock, @NativeType("size_t") long target_index_count, float target_error, @NativeType("unsigned int") int options, @Nullable @NativeType("float *") FloatBuffer result_error) {
        if (CHECKS) {
            check(destination, indices.remaining());
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
            check(vertex_attributes, vertex_count * (vertex_attributes_stride >>> 2));
            checkSafe(vertex_lock, vertex_count);
            checkSafe(result_error, 1);
        }
        return $.simplifyWithAttributes(memAddress(destination), memAddress(indices), (long)indices.remaining(), memAddress(vertex_positions), vertex_count, vertex_positions_stride, memAddress(vertex_attributes), vertex_attributes_stride, memAddress(attribute_weights), (long)attribute_weights.remaining(), memAddressSafe(vertex_lock), target_index_count, target_error, options, memAddressSafe(result_error));
    }

    // --- [ meshopt_simplifyWithUpdate ] ---

    /** {@code size_t meshopt_simplifyWithUpdate(unsigned int * indices, size_t index_count, float * vertex_positions, size_t vertex_count, size_t vertex_positions_stride, float * vertex_attributes, size_t vertex_attributes_stride, float const * attribute_weights, size_t attribute_count, unsigned char const * vertex_lock, size_t target_index_count, float target_error, unsigned int options, float * result_error)} */
    public static @NativeType("size_t") long meshopt_simplifyWithUpdate(@NativeType("unsigned int *") IntBuffer indices, @NativeType("float *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, @NativeType("float *") FloatBuffer vertex_attributes, @NativeType("size_t") long vertex_attributes_stride, @NativeType("float const *") FloatBuffer attribute_weights, @Nullable @NativeType("unsigned char const *") ByteBuffer vertex_lock, @NativeType("size_t") long target_index_count, float target_error, @NativeType("unsigned int") int options, @Nullable @NativeType("float *") FloatBuffer result_error) {
        if (CHECKS) {
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
            check(vertex_attributes, vertex_count * (vertex_attributes_stride >>> 2));
            checkSafe(vertex_lock, vertex_count);
            checkSafe(result_error, 1);
        }
        return $.simplifyWithUpdate(memAddress(indices), (long)indices.remaining(), memAddress(vertex_positions), vertex_count, vertex_positions_stride, memAddress(vertex_attributes), vertex_attributes_stride, memAddress(attribute_weights), (long)attribute_weights.remaining(), memAddressSafe(vertex_lock), target_index_count, target_error, options, memAddressSafe(result_error));
    }

    // --- [ meshopt_simplifySloppy ] ---

    /** {@code size_t meshopt_simplifySloppy(unsigned int * destination, unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride, unsigned char const * vertex_lock, size_t target_index_count, float target_error, float * result_error)} */
    public static @NativeType("size_t") long meshopt_simplifySloppy(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, @Nullable @NativeType("unsigned char const *") ByteBuffer vertex_lock, @NativeType("size_t") long target_index_count, float target_error, @Nullable @NativeType("float *") FloatBuffer result_error) {
        if (CHECKS) {
            check(destination, indices.remaining());
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
            checkSafe(vertex_lock, vertex_count);
            checkSafe(result_error, 1);
        }
        return $.simplifySloppy(memAddress(destination), memAddress(indices), (long)indices.remaining(), memAddress(vertex_positions), vertex_count, vertex_positions_stride, memAddressSafe(vertex_lock), target_index_count, target_error, memAddressSafe(result_error));
    }

    // --- [ meshopt_simplifyPrune ] ---

    /** {@code size_t meshopt_simplifyPrune(unsigned int * destination, unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride, float target_error)} */
    public static @NativeType("size_t") long meshopt_simplifyPrune(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, float target_error) {
        if (CHECKS) {
            check(destination, indices.remaining());
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        return $.simplifyPrune(memAddress(destination), memAddress(indices), (long)indices.remaining(), memAddress(vertex_positions), vertex_count, vertex_positions_stride, target_error);
    }

    // --- [ meshopt_simplifyPoints ] ---

    /** {@code size_t meshopt_simplifyPoints(unsigned int * destination, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride, float const * vertex_colors, size_t vertex_colors_stride, float color_weight, size_t target_vertex_count)} */
    public static @NativeType("size_t") long meshopt_simplifyPoints(@NativeType("unsigned int *") IntBuffer destination, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, @Nullable @NativeType("float const *") FloatBuffer vertex_colors, @NativeType("size_t") long vertex_colors_stride, float color_weight, @NativeType("size_t") long target_vertex_count) {
        if (CHECKS) {
            check(destination, target_vertex_count);
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
            checkSafe(vertex_colors, vertex_count * (vertex_colors_stride >>> 2));
        }
        return $.simplifyPoints(memAddress(destination), memAddress(vertex_positions), vertex_count, vertex_positions_stride, memAddressSafe(vertex_colors), vertex_colors_stride, color_weight, target_vertex_count);
    }

    // --- [ meshopt_simplifyScale ] ---

    /** {@code float meshopt_simplifyScale(float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride)} */
    public static float meshopt_simplifyScale(@NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride) {
        if (CHECKS) {
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        return $.simplifyScale(memAddress(vertex_positions), vertex_count, vertex_positions_stride);
    }

    // --- [ meshopt_stripify ] ---

    /** {@code size_t meshopt_stripify(unsigned int * destination, unsigned int const * indices, size_t index_count, size_t vertex_count, unsigned int restart_index)} */
    public static @NativeType("size_t") long meshopt_stripify(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("size_t") long vertex_count, @NativeType("unsigned int") int restart_index) {
        return $.stripify(memAddress(destination), memAddress(indices), (long)indices.remaining(), vertex_count, restart_index);
    }

    // --- [ meshopt_stripifyBound ] ---

    /** {@code size_t meshopt_stripifyBound(size_t index_count)} */
    public static @NativeType("size_t") long meshopt_stripifyBound(@NativeType("size_t") long index_count) {
        return $.stripifyBound(index_count);
    }

    // --- [ meshopt_unstripify ] ---

    /** {@code size_t meshopt_unstripify(unsigned int * destination, unsigned int const * indices, size_t index_count, unsigned int restart_index)} */
    public static @NativeType("size_t") long meshopt_unstripify(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("unsigned int") int restart_index) {
        return $.unstripify(memAddress(destination), memAddress(indices), (long)indices.remaining(), restart_index);
    }

    // --- [ meshopt_unstripifyBound ] ---

    /** {@code size_t meshopt_unstripifyBound(size_t index_count)} */
    public static @NativeType("size_t") long meshopt_unstripifyBound(@NativeType("size_t") long index_count) {
        return $.unstripifyBound(index_count);
    }

    // --- [ meshopt_analyzeVertexCache ] ---

    /** {@code struct meshopt_VertexCacheStatistics meshopt_analyzeVertexCache(unsigned int const * indices, size_t index_count, size_t vertex_count, unsigned int cache_size, unsigned int warp_size, unsigned int primgroup_size)} */
    public static void nmeshopt_analyzeVertexCache(long indices, long index_count, long vertex_count, int cache_size, int warp_size, int primgroup_size, long __result) {
        $.analyzeVertexCache((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), indices, index_count, vertex_count, cache_size, warp_size, primgroup_size);
    }

    /** {@code struct meshopt_VertexCacheStatistics meshopt_analyzeVertexCache(unsigned int const * indices, size_t index_count, size_t vertex_count, unsigned int cache_size, unsigned int warp_size, unsigned int primgroup_size)} */
    public static @NativeType("struct meshopt_VertexCacheStatistics") MeshoptVertexCacheStatistics meshopt_analyzeVertexCache(@NativeType("unsigned int const *") IntBuffer indices, @NativeType("size_t") long vertex_count, @NativeType("unsigned int") int cache_size, @NativeType("unsigned int") int warp_size, @NativeType("unsigned int") int primgroup_size, @NativeType("struct meshopt_VertexCacheStatistics") MeshoptVertexCacheStatistics __result) {
        nmeshopt_analyzeVertexCache(memAddress(indices), indices.remaining(), vertex_count, cache_size, warp_size, primgroup_size, __result.address());
        return __result;
    }

    // --- [ meshopt_analyzeVertexFetch ] ---

    /** {@code struct meshopt_VertexFetchStatistics meshopt_analyzeVertexFetch(unsigned int const * indices, size_t index_count, size_t vertex_count, size_t vertex_size)} */
    public static void nmeshopt_analyzeVertexFetch(long indices, long index_count, long vertex_count, long vertex_size, long __result) {
        $.analyzeVertexFetch((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), indices, index_count, vertex_count, vertex_size);
    }

    /** {@code struct meshopt_VertexFetchStatistics meshopt_analyzeVertexFetch(unsigned int const * indices, size_t index_count, size_t vertex_count, size_t vertex_size)} */
    public static @NativeType("struct meshopt_VertexFetchStatistics") MeshoptVertexFetchStatistics meshopt_analyzeVertexFetch(@NativeType("unsigned int const *") IntBuffer indices, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_size, @NativeType("struct meshopt_VertexFetchStatistics") MeshoptVertexFetchStatistics __result) {
        nmeshopt_analyzeVertexFetch(memAddress(indices), indices.remaining(), vertex_count, vertex_size, __result.address());
        return __result;
    }

    // --- [ meshopt_analyzeOverdraw ] ---

    /** {@code struct meshopt_OverdrawStatistics meshopt_analyzeOverdraw(unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride)} */
    public static void nmeshopt_analyzeOverdraw(long indices, long index_count, long vertex_positions, long vertex_count, long vertex_positions_stride, long __result) {
        $.analyzeOverdraw((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), indices, index_count, vertex_positions, vertex_count, vertex_positions_stride);
    }

    /** {@code struct meshopt_OverdrawStatistics meshopt_analyzeOverdraw(unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride)} */
    public static @NativeType("struct meshopt_OverdrawStatistics") MeshoptOverdrawStatistics meshopt_analyzeOverdraw(@NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, @NativeType("struct meshopt_OverdrawStatistics") MeshoptOverdrawStatistics __result) {
        if (CHECKS) {
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        nmeshopt_analyzeOverdraw(memAddress(indices), indices.remaining(), memAddress(vertex_positions), vertex_count, vertex_positions_stride, __result.address());
        return __result;
    }

    // --- [ meshopt_analyzeCoverage ] ---

    /** {@code struct meshopt_CoverageStatistics meshopt_analyzeCoverage(unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride)} */
    public static void nmeshopt_analyzeCoverage(long indices, long index_count, long vertex_positions, long vertex_count, long vertex_positions_stride, long __result) {
        $.analyzeCoverage((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), indices, index_count, vertex_positions, vertex_count, vertex_positions_stride);
    }

    /** {@code struct meshopt_CoverageStatistics meshopt_analyzeCoverage(unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride)} */
    public static @NativeType("struct meshopt_CoverageStatistics") MeshoptCoverageStatistics meshopt_analyzeCoverage(@NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, @NativeType("struct meshopt_CoverageStatistics") MeshoptCoverageStatistics __result) {
        if (CHECKS) {
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        nmeshopt_analyzeCoverage(memAddress(indices), indices.remaining(), memAddress(vertex_positions), vertex_count, vertex_positions_stride, __result.address());
        return __result;
    }

    // --- [ meshopt_buildMeshlets ] ---

    /** {@code size_t meshopt_buildMeshlets(struct meshopt_Meshlet * meshlets, unsigned int * meshlet_vertices, unsigned char * meshlet_triangles, unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride, size_t max_vertices, size_t max_triangles, float cone_weight)} */
    public static @NativeType("size_t") long meshopt_buildMeshlets(@NativeType("struct meshopt_Meshlet *") MeshoptMeshlet.Buffer meshlets, @NativeType("unsigned int *") IntBuffer meshlet_vertices, @NativeType("unsigned char *") ByteBuffer meshlet_triangles, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, @NativeType("size_t") long max_vertices, @NativeType("size_t") long max_triangles, float cone_weight) {
        if (CHECKS) {
            check(meshlet_vertices, indices.remaining());
            check(meshlet_triangles, indices.remaining());
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        return $.buildMeshlets(meshlets.address(), memAddress(meshlet_vertices), memAddress(meshlet_triangles), memAddress(indices), (long)indices.remaining(), memAddress(vertex_positions), vertex_count, vertex_positions_stride, max_vertices, max_triangles, cone_weight);
    }

    // --- [ meshopt_buildMeshletsScan ] ---

    /** {@code size_t meshopt_buildMeshletsScan(struct meshopt_Meshlet * meshlets, unsigned int * meshlet_vertices, unsigned char * meshlet_triangles, unsigned int const * indices, size_t index_count, size_t vertex_count, size_t max_vertices, size_t max_triangles)} */
    public static @NativeType("size_t") long meshopt_buildMeshletsScan(@NativeType("struct meshopt_Meshlet *") MeshoptMeshlet.Buffer meshlets, @NativeType("unsigned int *") IntBuffer meshlet_vertices, @NativeType("unsigned char *") ByteBuffer meshlet_triangles, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("size_t") long vertex_count, @NativeType("size_t") long max_vertices, @NativeType("size_t") long max_triangles) {
        if (CHECKS) {
            check(meshlet_vertices, indices.remaining());
            check(meshlet_triangles, indices.remaining());
        }
        return $.buildMeshletsScan(meshlets.address(), memAddress(meshlet_vertices), memAddress(meshlet_triangles), memAddress(indices), (long)indices.remaining(), vertex_count, max_vertices, max_triangles);
    }

    // --- [ meshopt_buildMeshletsBound ] ---

    /** {@code size_t meshopt_buildMeshletsBound(size_t index_count, size_t max_vertices, size_t max_triangles)} */
    public static @NativeType("size_t") long meshopt_buildMeshletsBound(@NativeType("size_t") long index_count, @NativeType("size_t") long max_vertices, @NativeType("size_t") long max_triangles) {
        return $.buildMeshletsBound(index_count, max_vertices, max_triangles);
    }

    // --- [ meshopt_buildMeshletsFlex ] ---

    /** {@code size_t meshopt_buildMeshletsFlex(struct meshopt_Meshlet * meshlets, unsigned int * meshlet_vertices, unsigned char * meshlet_triangles, unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride, size_t max_vertices, size_t min_triangles, size_t max_triangles, float cone_weight, float split_factor)} */
    public static @NativeType("size_t") long meshopt_buildMeshletsFlex(@NativeType("struct meshopt_Meshlet *") MeshoptMeshlet.Buffer meshlets, @NativeType("unsigned int *") IntBuffer meshlet_vertices, @NativeType("unsigned char *") ByteBuffer meshlet_triangles, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, @NativeType("size_t") long max_vertices, @NativeType("size_t") long min_triangles, @NativeType("size_t") long max_triangles, float cone_weight, float split_factor) {
        if (CHECKS) {
            check(meshlet_vertices, indices.remaining());
            check(meshlet_triangles, indices.remaining());
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        return $.buildMeshletsFlex(meshlets.address(), memAddress(meshlet_vertices), memAddress(meshlet_triangles), memAddress(indices), (long)indices.remaining(), memAddress(vertex_positions), vertex_count, vertex_positions_stride, max_vertices, min_triangles, max_triangles, cone_weight, split_factor);
    }

    // --- [ meshopt_buildMeshletsSpatial ] ---

    /** {@code size_t meshopt_buildMeshletsSpatial(struct meshopt_Meshlet * meshlets, unsigned int * meshlet_vertices, unsigned char * meshlet_triangles, unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride, size_t max_vertices, size_t min_triangles, size_t max_triangles, float fill_weight)} */
    public static @NativeType("size_t") long meshopt_buildMeshletsSpatial(@NativeType("struct meshopt_Meshlet *") MeshoptMeshlet.Buffer meshlets, @NativeType("unsigned int *") IntBuffer meshlet_vertices, @NativeType("unsigned char *") ByteBuffer meshlet_triangles, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, @NativeType("size_t") long max_vertices, @NativeType("size_t") long min_triangles, @NativeType("size_t") long max_triangles, float fill_weight) {
        if (CHECKS) {
            check(meshlet_vertices, indices.remaining());
            check(meshlet_triangles, indices.remaining());
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        return $.buildMeshletsSpatial(meshlets.address(), memAddress(meshlet_vertices), memAddress(meshlet_triangles), memAddress(indices), (long)indices.remaining(), memAddress(vertex_positions), vertex_count, vertex_positions_stride, max_vertices, min_triangles, max_triangles, fill_weight);
    }

    // --- [ meshopt_optimizeMeshlet ] ---

    /** {@code void meshopt_optimizeMeshlet(unsigned int * meshlet_vertices, unsigned char * meshlet_triangles, size_t triangle_count, size_t vertex_count)} */
    public static void meshopt_optimizeMeshlet(@NativeType("unsigned int *") IntBuffer meshlet_vertices, @NativeType("unsigned char *") ByteBuffer meshlet_triangles) {
        $.optimizeMeshlet(memAddress(meshlet_vertices), memAddress(meshlet_triangles), Integer.toUnsignedLong(meshlet_triangles.remaining()) / 3, (long)meshlet_vertices.remaining());
    }

    // --- [ meshopt_optimizeMeshletLevel ] ---

    /** {@code void meshopt_optimizeMeshletLevel(unsigned int * meshlet_vertices, size_t vertex_count, unsigned char * meshlet_triangles, size_t triangle_count, int level)} */
    public static void meshopt_optimizeMeshletLevel(@NativeType("unsigned int *") IntBuffer meshlet_vertices, @NativeType("unsigned char *") ByteBuffer meshlet_triangles, int level) {
        $.optimizeMeshletLevel(memAddress(meshlet_vertices), (long)meshlet_vertices.remaining(), memAddress(meshlet_triangles), Integer.toUnsignedLong(meshlet_triangles.remaining()) / 3, level);
    }

    // --- [ meshopt_computeClusterBounds ] ---

    /** {@code struct meshopt_Bounds meshopt_computeClusterBounds(unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride)} */
    public static void nmeshopt_computeClusterBounds(long indices, long index_count, long vertex_positions, long vertex_count, long vertex_positions_stride, long __result) {
        $.computeClusterBounds((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), indices, index_count, vertex_positions, vertex_count, vertex_positions_stride);
    }

    /** {@code struct meshopt_Bounds meshopt_computeClusterBounds(unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride)} */
    public static @NativeType("struct meshopt_Bounds") MeshoptBounds meshopt_computeClusterBounds(@NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, @NativeType("struct meshopt_Bounds") MeshoptBounds __result) {
        if (CHECKS) {
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        nmeshopt_computeClusterBounds(memAddress(indices), indices.remaining(), memAddress(vertex_positions), vertex_count, vertex_positions_stride, __result.address());
        return __result;
    }

    // --- [ meshopt_computeMeshletBounds ] ---

    /** {@code struct meshopt_Bounds meshopt_computeMeshletBounds(unsigned int const * meshlet_vertices, unsigned char const * meshlet_triangles, size_t triangle_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride)} */
    public static void nmeshopt_computeMeshletBounds(long meshlet_vertices, long meshlet_triangles, long triangle_count, long vertex_positions, long vertex_count, long vertex_positions_stride, long __result) {
        $.computeMeshletBounds((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), meshlet_vertices, meshlet_triangles, triangle_count, vertex_positions, vertex_count, vertex_positions_stride);
    }

    /** {@code struct meshopt_Bounds meshopt_computeMeshletBounds(unsigned int const * meshlet_vertices, unsigned char const * meshlet_triangles, size_t triangle_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride)} */
    public static @NativeType("struct meshopt_Bounds") MeshoptBounds meshopt_computeMeshletBounds(@NativeType("unsigned int const *") IntBuffer meshlet_vertices, @NativeType("unsigned char const *") ByteBuffer meshlet_triangles, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, @NativeType("struct meshopt_Bounds") MeshoptBounds __result) {
        if (CHECKS) {
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        nmeshopt_computeMeshletBounds(memAddress(meshlet_vertices), memAddress(meshlet_triangles), Integer.toUnsignedLong(meshlet_triangles.remaining()) / 3, memAddress(vertex_positions), vertex_count, vertex_positions_stride, __result.address());
        return __result;
    }

    // --- [ meshopt_computeSphereBounds ] ---

    /** {@code struct meshopt_Bounds meshopt_computeSphereBounds(float const * positions, size_t count, size_t positions_stride, float const * radii, size_t radii_stride)} */
    public static void nmeshopt_computeSphereBounds(long positions, long count, long positions_stride, long radii, long radii_stride, long __result) {
        $.computeSphereBounds((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), positions, count, positions_stride, radii, radii_stride);
    }

    /** {@code struct meshopt_Bounds meshopt_computeSphereBounds(float const * positions, size_t count, size_t positions_stride, float const * radii, size_t radii_stride)} */
    public static @NativeType("struct meshopt_Bounds") MeshoptBounds meshopt_computeSphereBounds(@NativeType("float const *") FloatBuffer positions, @NativeType("size_t") long count, @NativeType("size_t") long positions_stride, @Nullable @NativeType("float const *") FloatBuffer radii, @NativeType("size_t") long radii_stride, @NativeType("struct meshopt_Bounds") MeshoptBounds __result) {
        if (CHECKS) {
            check(positions, count * (positions_stride >>> 2));
            checkSafe(radii, count * (radii_stride >>> 2));
        }
        nmeshopt_computeSphereBounds(memAddress(positions), count, positions_stride, memAddressSafe(radii), radii_stride, __result.address());
        return __result;
    }

    // --- [ meshopt_extractMeshletIndices ] ---

    /** {@code size_t meshopt_extractMeshletIndices(unsigned int * vertices, unsigned char * triangles, unsigned int const * indices, size_t index_count)} */
    public static @NativeType("size_t") long meshopt_extractMeshletIndices(@NativeType("unsigned int *") IntBuffer vertices, @NativeType("unsigned char *") ByteBuffer triangles, @NativeType("unsigned int const *") IntBuffer indices) {
        if (CHECKS) {
            check(triangles, indices.remaining());
        }
        return $.extractMeshletIndices(memAddress(vertices), memAddress(triangles), memAddress(indices), (long)indices.remaining());
    }

    // --- [ meshopt_partitionClusters ] ---

    /** {@code size_t meshopt_partitionClusters(unsigned int * destination, unsigned int const * cluster_indices, size_t total_index_count, unsigned int const * cluster_index_counts, size_t cluster_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride, size_t target_partition_size)} */
    public static @NativeType("size_t") long meshopt_partitionClusters(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer cluster_indices, @NativeType("unsigned int const *") IntBuffer cluster_index_counts, @Nullable @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, @NativeType("size_t") long target_partition_size) {
        if (CHECKS) {
            check(destination, cluster_index_counts.remaining());
            checkSafe(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        return $.partitionClusters(memAddress(destination), memAddress(cluster_indices), (long)cluster_indices.remaining(), memAddress(cluster_index_counts), (long)cluster_index_counts.remaining(), memAddressSafe(vertex_positions), vertex_count, vertex_positions_stride, target_partition_size);
    }

    // --- [ meshopt_spatialSortRemap ] ---

    /** {@code void meshopt_spatialSortRemap(unsigned int * destination, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride)} */
    public static void meshopt_spatialSortRemap(@NativeType("unsigned int *") IntBuffer destination, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride) {
        if (CHECKS) {
            check(destination, vertex_count);
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        $.spatialSortRemap(memAddress(destination), memAddress(vertex_positions), vertex_count, vertex_positions_stride);
    }

    // --- [ meshopt_spatialSortTriangles ] ---

    /** {@code void meshopt_spatialSortTriangles(unsigned int * destination, unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride)} */
    public static void meshopt_spatialSortTriangles(@NativeType("unsigned int *") IntBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride) {
        if (CHECKS) {
            check(destination, indices.remaining());
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        $.spatialSortTriangles(memAddress(destination), memAddress(indices), (long)indices.remaining(), memAddress(vertex_positions), vertex_count, vertex_positions_stride);
    }

    // --- [ meshopt_spatialClusterPoints ] ---

    /** {@code void meshopt_spatialClusterPoints(unsigned int * destination, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride, size_t cluster_size)} */
    public static void meshopt_spatialClusterPoints(@NativeType("unsigned int *") IntBuffer destination, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, @NativeType("size_t") long cluster_size) {
        if (CHECKS) {
            check(destination, vertex_count);
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        $.spatialClusterPoints(memAddress(destination), memAddress(vertex_positions), vertex_count, vertex_positions_stride, cluster_size);
    }

    // --- [ meshopt_opacityMapMeasure ] ---

    /** {@code size_t meshopt_opacityMapMeasure(unsigned char * levels, unsigned int * sources, int * omm_indices, unsigned int const * indices, size_t index_count, float const * vertex_uvs, size_t vertex_count, size_t vertex_uvs_stride, unsigned int texture_width, unsigned int texture_height, int max_level, float target_edge)} */
    public static @NativeType("size_t") long meshopt_opacityMapMeasure(@NativeType("unsigned char *") ByteBuffer levels, @NativeType("unsigned int *") IntBuffer sources, @NativeType("int *") IntBuffer omm_indices, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_uvs, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_uvs_stride, @NativeType("unsigned int") int texture_width, @NativeType("unsigned int") int texture_height, int max_level, float target_edge) {
        if (CHECKS) {
            check(vertex_uvs, vertex_count * (vertex_uvs_stride >>> 2));
        }
        return $.opacityMapMeasure(memAddress(levels), memAddress(sources), memAddress(omm_indices), memAddress(indices), (long)indices.remaining(), memAddress(vertex_uvs), vertex_count, vertex_uvs_stride, texture_width, texture_height, max_level, target_edge);
    }

    // --- [ meshopt_opacityMapRasterize ] ---

    /** {@code void meshopt_opacityMapRasterize(unsigned char * result, int level, int states, float const * uv0, float const * uv1, float const * uv2, unsigned char const * texture_data, size_t texture_stride, size_t texture_pitch, unsigned int texture_width, unsigned int texture_height)} */
    public static void meshopt_opacityMapRasterize(@NativeType("unsigned char *") ByteBuffer result, int level, int states, @NativeType("float const *") FloatBuffer uv0, @NativeType("float const *") FloatBuffer uv1, @NativeType("float const *") FloatBuffer uv2, @NativeType("unsigned char const *") ByteBuffer texture_data, @NativeType("size_t") long texture_stride, @NativeType("size_t") long texture_pitch, @NativeType("unsigned int") int texture_width, @NativeType("unsigned int") int texture_height) {
        if (CHECKS) {
            check(uv0, 2);
            check(uv1, 2);
            check(uv2, 2);
            check(texture_data, (texture_height - 1L) * texture_pitch + (texture_width - 1L) * texture_stride + 1L);
        }
        $.opacityMapRasterize(memAddress(result), level, states, memAddress(uv0), memAddress(uv1), memAddress(uv2), memAddress(texture_data), texture_stride, texture_pitch, texture_width, texture_height);
    }

    // --- [ meshopt_opacityMapEntrySize ] ---

    /** {@code size_t meshopt_opacityMapEntrySize(int level, int states)} */
    public static @NativeType("size_t") long meshopt_opacityMapEntrySize(int level, int states) {
        return $.opacityMapEntrySize(level, states);
    }

    // --- [ meshopt_opacityMapCompact ] ---

    /** {@code size_t meshopt_opacityMapCompact(unsigned char * data, size_t data_size, unsigned char * levels, unsigned int * offsets, size_t omm_count, int * omm_indices, size_t triangle_count, int states)} */
    public static @NativeType("size_t") long meshopt_opacityMapCompact(@NativeType("unsigned char *") ByteBuffer data, @NativeType("unsigned char *") ByteBuffer levels, @NativeType("unsigned int *") IntBuffer offsets, @NativeType("int *") IntBuffer omm_indices, int states) {
        if (CHECKS) {
            check(offsets, levels.remaining());
        }
        return $.opacityMapCompact(memAddress(data), (long)data.remaining(), memAddress(levels), memAddress(offsets), (long)levels.remaining(), memAddress(omm_indices), (long)omm_indices.remaining(), states);
    }

    // --- [ meshopt_generateTangents ] ---

    /** {@code void meshopt_generateTangents(float * result, unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride, float const * vertex_normals, size_t vertex_normals_stride, float const * vertex_uvs, size_t vertex_uvs_stride, unsigned int options)} */
    public static void meshopt_generateTangents(@NativeType("float *") FloatBuffer result, @Nullable @NativeType("unsigned int const *") IntBuffer indices, @NativeType("size_t") long index_count, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, @NativeType("float const *") FloatBuffer vertex_normals, @NativeType("size_t") long vertex_normals_stride, @NativeType("float const *") FloatBuffer vertex_uvs, @NativeType("size_t") long vertex_uvs_stride, @NativeType("unsigned int") int options) {
        if (CHECKS) {
            check(result, index_count * 4);
            checkSafe(indices, index_count);
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
            check(vertex_normals, vertex_count * (vertex_normals_stride >>> 2));
            check(vertex_uvs, vertex_count * (vertex_uvs_stride >>> 2));
        }
        $.generateTangents(memAddress(result), memAddressSafe(indices), index_count, memAddress(vertex_positions), vertex_count, vertex_positions_stride, memAddress(vertex_normals), vertex_normals_stride, memAddress(vertex_uvs), vertex_uvs_stride, options);
    }

    // --- [ meshopt_generateNormals ] ---

    /** {@code void meshopt_generateNormals(float * result, unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride, float crease_angle, float smoothing)} */
    public static void meshopt_generateNormals(@NativeType("float *") FloatBuffer result, @Nullable @NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, float crease_angle, float smoothing) {
        long index_count = indices == null ? vertex_count : Integer.toUnsignedLong(remainingSafe(indices));
        if (CHECKS) {
            check(result, index_count * 3);
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        $.generateNormals(memAddress(result), memAddressSafe(indices), index_count, memAddress(vertex_positions), vertex_count, vertex_positions_stride, crease_angle, smoothing);
    }

    // --- [ meshopt_remesh ] ---

    /** {@code size_t meshopt_remesh(float * destination, size_t max_triangle_count, unsigned int const * indices, size_t index_count, float const * vertex_positions, size_t vertex_count, size_t vertex_positions_stride, int resolution, unsigned int options)} */
    public static @NativeType("size_t") long meshopt_remesh(@Nullable @NativeType("float *") FloatBuffer destination, @NativeType("unsigned int const *") IntBuffer indices, @NativeType("float const *") FloatBuffer vertex_positions, @NativeType("size_t") long vertex_count, @NativeType("size_t") long vertex_positions_stride, int resolution, @NativeType("unsigned int") int options) {
        if (CHECKS) {
            check(vertex_positions, vertex_count * (vertex_positions_stride >>> 2));
        }
        return $.remesh(memAddressSafe(destination), Integer.toUnsignedLong(remainingSafe(destination)) / 9, memAddress(indices), (long)indices.remaining(), memAddress(vertex_positions), vertex_count, vertex_positions_stride, resolution, options);
    }

    // --- [ meshopt_quantizeUnorm_ref ] ---

    /** {@code int meshopt_quantizeUnorm_ref(float v, int N)} */
    static int meshopt_quantizeUnorm_ref(float v, int N) {
        return $.quantizeUnorm_ref(v, N);
    }

    // --- [ meshopt_quantizeSnorm_ref ] ---

    /** {@code int meshopt_quantizeSnorm_ref(float v, int N)} */
    static int meshopt_quantizeSnorm_ref(float v, int N) {
        return $.quantizeSnorm_ref(v, N);
    }

    // --- [ meshopt_quantizeHalf_ref ] ---

    /** {@code unsigned short meshopt_quantizeHalf_ref(float v)} */
    static @NativeType("unsigned short") short meshopt_quantizeHalf_ref(float v) {
        return $.quantizeHalf_ref(v);
    }

    // --- [ meshopt_quantizeFloat_ref ] ---

    /** {@code float meshopt_quantizeFloat_ref(float v, int N)} */
    static float meshopt_quantizeFloat_ref(float v, int N) {
        return $.quantizeFloat_ref(v, N);
    }

    // --- [ meshopt_dequantizeHalf_ref ] ---

    /** {@code float meshopt_dequantizeHalf_ref(unsigned short h)} */
    static float meshopt_dequantizeHalf_ref(@NativeType("unsigned short") short h) {
        return $.dequantizeHalf_ref(h);
    }

    // --- [ meshopt_computePositionExponent ] ---

    /** {@code int meshopt_computePositionExponent(float const * minv, float const * maxv, int min_exp, int max_bits)} */
    public static int meshopt_computePositionExponent(@NativeType("float const *") FloatBuffer minv, @NativeType("float const *") FloatBuffer maxv, int min_exp, int max_bits) {
        if (CHECKS) {
            check(minv, 3);
            check(maxv, 3);
        }
        return $.computePositionExponent(memAddress(minv), memAddress(maxv), min_exp, max_bits);
    }

    // --- [ meshopt_setAllocator ] ---

    /** {@code void meshopt_setAllocator(void * (*) (size_t) allocate, void (*) (void *) deallocate)} */
    public static void meshopt_setAllocator(@NativeType("void * (*) (size_t)") MeshoptAllocate allocate, @NativeType("void (*) (void *)") MeshoptDeallocate deallocate) {
        $.setAllocator(allocate.address(), deallocate.address());
    }

    /**
     * Quantizes a float in {@code [0..1]} range into an N-bit fixed point {@code unorm} value.
     * 
     * <p>Assumes reconstruction function <code>q / (2<sup>N</sup> - 1)</code>, which is the case for fixed-function normalized fixed point conversion. Maximum
     * reconstruction error: <code>1 / 2<sup>N+1</sup></code>.</p>
     */
    public static int meshopt_quantizeUnorm(float v, int N) {
        float scale = (1 << N) - 1;

        v = (v >= 0f) ? v : 0f;
        v = (v <= 1f) ? v : 1f;

        return (int)(v * scale + 0.5f);
    }

    /**
     * Quantizes a float in {@code [-1..1]} range into an N-bit fixed point {@code snorm} value.
     * 
     * <p>Assumes reconstruction function <code>q / (2<sup>N-1</sup> - 1)</code>, which is the case for fixed-function normalized fixed point conversion (except early
     * OpenGL versions). Maximum reconstruction error: <code>1 / 2<sup>N</sup></code>.</p>
     */
    public static int meshopt_quantizeSnorm(float v, int N) {
        float scale = (1 << (N - 1)) - 1;

        float round = (v >= 0f ? 0.5f : -0.5f);

        v = (v >= -1f) ? v : -1f;
        v = (v <= +1f) ? v : +1f;

        return (int)(v * scale + round);
    }

    /**
     * Quantizes a float into half-precision (as defined by IEEE-754 fp16) floating point value.
     * 
     * <p>Generates {@code +-inf} for overflow, preserves {@code NaN}, flushes denormals to zero, rounds to nearest. Representable magnitude range:
     * {@code [6e-5; 65504]}. Maximum relative reconstruction error: {@code 5e-4}.</p>
     */
    public static short meshopt_quantizeHalf(float v) {
        int ui = floatToRawIntBits(v);

        int s  = (ui >>> 16) & 0x8000;
        int em = ui & 0x7fffffff;

        /* bias exponent and round to nearest; 112 is relative exponent bias (127-15) */
        int h = (em - (112 << 23) + (1 << 12)) >> 13;

        /* underflow: flush to zero; 113 encodes exponent -14 */
        h = (em < (113 << 23)) ? 0 : h;

        /* overflow: infinity; 143 encodes exponent 16 */
        h = (em >= (143 << 23)) ? 0x7c00 : h;

        /* NaN; note that we convert all types of NaN to qNaN */
        h = (em > (255 << 23)) ? 0x7e00 : h;

        return (short)(s | h);
    }

    /**
     * Quantizes a float into a floating point value with a limited number of significant mantissa bits, preserving the IEEE-754 fp32 binary representation.
     * 
     * <p>Generates {@code +-inf} for overflow, preserves {@code NaN}, flushes denormals to zero, rounds to nearest. Assumes {@code N} is in a valid mantissa
     * precision range, which is {@code 1..23}.</p>
     */
    public static float meshopt_quantizeFloat(float v, int N) {
        int ui = floatToRawIntBits(v);

        int mask  = (1 << (23 - N)) - 1;
        int round = (1 << (23 - N)) >> 1;

        int e   = ui & 0x7f800000;
        int rui = (ui + round) & ~mask;

        /* round all numbers except inf/nan; this is important to make sure nan doesn't overflow into -0 */
        ui = e == 0x7f800000 ? ui : rui;

        /* flush denormals to zero */
        ui = e == 0 ? 0 : ui;

        return intBitsToFloat(ui);
    }

    /**
     * Reverse quantization of a half-precision (as defined by IEEE-754 fp16) floating point value.
     * 
     * <p>Preserves Inf/NaN, flushes denormals to zero.</p>
     */
    public static float meshopt_dequantizeHalf(@NativeType("unsigned short") short h) {
        int s = (h & 0x8000) << 16;
        int em = h & 0x7fff;

        // bias exponent and pad mantissa with 0; 112 is relative exponent bias (127-15)
        int r = (em + (112 << 10)) << 13;

        // denormal: flush to zero
        r = (em < (1 << 10)) ? 0 : r;

        // infinity/NaN; note that we preserve NaN payload as a byproduct of unifying inf/nan cases
        // 112 is an exponent bias fixup; since we already applied it once, applying it twice converts 31 to 255
        r += (em >= (31 << 10)) ? (112 << 23) : 0;

        return intBitsToFloat(s | r);
    }

}