/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.bgfx;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class BGFX {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary BGFX = Library.loadNative(BGFX.class, "org.lwjgl.bgfx", Configuration.BGFX_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("bgfx")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(BGFX, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("bgfx_")
    public interface Binding {
        @FFMFunctionAddress
        void job_fn(MemorySegment __functionAddress, @FFMUnsigned int _begin, @FFMUnsigned int _end, @FFMNullable @FFMPointer long _userData);
        void texture_region_init(@FFMPointer long _this, @FFMUnsigned short _handle, @FFMUnsigned short _x, @FFMUnsigned short _y, @FFMUnsigned short _width, @FFMUnsigned short _height);
        void buffer_region_init_texture(@FFMPointer long _this, @FFMPointer long _texture);
        void buffer_region_init_buffer(@FFMPointer long _this, @FFMByValue BGFXBufferHandle.FFM _handle, @FFMUnsigned int _offset, @FFMUnsigned int _size);
        void attachment_init(@FFMPointer long _this, @FFMUnsigned short _handle, @FFMUnsigned int _access, @FFMUnsigned short _layer, @FFMUnsigned short _numLayers, @FFMUnsigned short _mip, @FFMUnsigned byte _flags);
        @FFMPointer long vertex_layout_begin(@FFMPointer long _this, @FFMUnsigned int _renderer);
        @FFMPointer long vertex_layout_add(@FFMPointer long _this, @FFMUnsigned int _attrib, @FFMUnsigned byte _num, @FFMUnsigned int _type, boolean _normalized, boolean _asInt);
        void vertex_layout_decode(@FFMPointer long _this, @FFMUnsigned int _attrib, @FFMPointer long _num, @FFMPointer long _type, @FFMPointer long _normalized, @FFMPointer long _asInt);
        boolean vertex_layout_has(@FFMPointer long _this, @FFMUnsigned int _attr);
        @FFMPointer long vertex_layout_skip(@FFMPointer long _this, @FFMUnsigned byte _num);
        void vertex_layout_end(@FFMPointer long _this);
        short vertex_layout_get_offset(@FFMPointer long _this, @FFMUnsigned int _attrib);
        short vertex_layout_get_stride(@FFMPointer long _this);
        int vertex_layout_get_size(@FFMPointer long _this, @FFMUnsigned int _num);
        void vertex_pack(@FFMPointer long _input, boolean _inputNormalized, @FFMUnsigned int _attr, @FFMPointer long _layout, @FFMPointer long _data, @FFMUnsigned int _index);
        void vertex_unpack(@FFMPointer long _output, @FFMUnsigned int _attr, @FFMPointer long _layout, @FFMPointer long _data, @FFMUnsigned int _index);
        void vertex_convert(@FFMPointer long _dstLayout, @FFMPointer long _dstData, @FFMPointer long _srcLayout, @FFMPointer long _srcData, @FFMUnsigned int _num);
        int topology_convert(@FFMUnsigned int _conversion, @FFMNullable @FFMPointer long _dst, @FFMUnsigned int _dstSize, @FFMPointer long _indices, @FFMUnsigned int _numIndices, boolean _index32);
        void topology_sort_tri_list(@FFMUnsigned int _sort, @FFMPointer long _dst, @FFMUnsigned int _dstSize, @FFMPointer long _dir, @FFMPointer long _pos, @FFMPointer long _vertices, @FFMUnsigned int _stride, @FFMPointer long _indices, @FFMUnsigned int _numIndices, boolean _index32);
        byte get_supported_renderers(@FFMUnsigned byte _max, @FFMPointer long _enum);
        @FFMPointer long get_renderer_name(@FFMUnsigned int _type);
        void init_ctor(@FFMPointer long _init);
        boolean init(@FFMPointer long _init);
        void shutdown();
        void reset(@FFMUnsigned int _flags, @FFMNullable @FFMPointer long _swapChain);
        int frame(@FFMUnsigned byte _flags);
        int get_renderer_type();
        @FFMPointer long get_caps();
        @FFMPointer long get_stats();
        @FFMPointer long alloc(@FFMUnsigned int _size);
        @FFMPointer long copy(@FFMPointer long _data, @FFMUnsigned int _size);
        @FFMPointer long make_ref(@FFMPointer long _data, @FFMUnsigned int _size);
        @FFMPointer long make_ref_release(@FFMPointer long _data, @FFMUnsigned int _size, @FFMPointer long _releaseFn, @FFMNullable @FFMPointer long _userData);
        void set_debug(@FFMUnsigned int _debug, @FFMUnsigned short _handle, @FFMUnsigned byte _scale);
        void dbg_text_clear(@FFMUnsigned byte _attr, boolean _small);
        void dbg_text_image(@FFMUnsigned short _x, @FFMUnsigned short _y, @FFMUnsigned short _width, @FFMUnsigned short _height, @FFMPointer long _data, @FFMUnsigned short _pitch);
        short create_index_buffer(@FFMPointer long _mem, @FFMUnsigned short _flags);
        int read_buffer(@FFMPointer long _src, @FFMPointer long _data);
        void set_index_buffer_name(@FFMUnsigned short _handle, @FFMPointer long _name, int _len);
        void destroy_index_buffer(@FFMUnsigned short _handle);
        short create_vertex_layout(@FFMPointer long _layout);
        void destroy_vertex_layout(@FFMUnsigned short _handle);
        short create_vertex_buffer(@FFMPointer long _mem, @FFMPointer long _layout, @FFMUnsigned short _flags);
        void set_vertex_buffer_name(@FFMUnsigned short _handle, @FFMPointer long _name, int _len);
        void destroy_vertex_buffer(@FFMUnsigned short _handle);
        short create_dynamic_index_buffer(@FFMUnsigned int _num, @FFMUnsigned short _flags);
        short create_dynamic_index_buffer_mem(@FFMPointer long _mem, @FFMUnsigned short _flags);
        void update_dynamic_index_buffer(@FFMUnsigned short _handle, @FFMUnsigned int _startIndex, @FFMPointer long _mem);
        void destroy_dynamic_index_buffer(@FFMUnsigned short _handle);
        short create_dynamic_vertex_buffer(@FFMUnsigned int _num, @FFMPointer long _layout, @FFMUnsigned short _flags);
        short create_dynamic_vertex_buffer_mem(@FFMPointer long _mem, @FFMPointer long _layout, @FFMUnsigned short _flags);
        void update_dynamic_vertex_buffer(@FFMUnsigned short _handle, @FFMUnsigned int _startVertex, @FFMPointer long _mem);
        void destroy_dynamic_vertex_buffer(@FFMUnsigned short _handle);
        int get_avail_transient_index_buffer(@FFMUnsigned int _num, boolean _index32);
        int get_avail_transient_vertex_buffer(@FFMUnsigned int _num, @FFMPointer long _layout);
        int get_avail_instance_data_buffer(@FFMUnsigned int _num, @FFMUnsigned short _stride);
        void alloc_transient_index_buffer(@FFMPointer long _tib, @FFMUnsigned int _num, boolean _index32);
        void alloc_transient_vertex_buffer(@FFMPointer long _tvb, @FFMUnsigned int _num, @FFMPointer long _layout);
        boolean alloc_transient_buffers(@FFMPointer long _tvb, @FFMPointer long _layout, @FFMUnsigned int _numVertices, @FFMPointer long _tib, @FFMUnsigned int _numIndices, boolean _index32);
        void alloc_instance_data_buffer(@FFMPointer long _idb, @FFMUnsigned int _num, @FFMUnsigned short _stride);
        short create_indirect_buffer(@FFMUnsigned int _num);
        void destroy_indirect_buffer(@FFMUnsigned short _handle);
        short create_shader(@FFMPointer long _mem);
        short get_shader_uniforms(@FFMUnsigned short _handle, @FFMPointer long _uniforms, @FFMUnsigned short _max);
        void set_shader_name(@FFMUnsigned short _handle, @FFMPointer long _name, int _len);
        void destroy_shader(@FFMUnsigned short _handle);
        short create_program(@FFMUnsigned short _vsh, @FFMUnsigned short _fsh, boolean _destroyShaders);
        short create_compute_program(@FFMUnsigned short _csh, boolean _destroyShaders);
        void destroy_program(@FFMUnsigned short _handle);
        boolean is_texture_valid(@FFMUnsigned short _depth, boolean _cubeMap, @FFMUnsigned short _numLayers, @FFMUnsigned int _format, long _flags);
        boolean is_video_codec_valid(@FFMUnsigned int _codec, @FFMUnsigned byte _chroma, @FFMUnsigned byte _bitDepth, @FFMUnsigned short _codedWidth, @FFMUnsigned short _codedHeight, @FFMUnsigned byte _maxDpbSlots, @FFMUnsigned byte _maxActiveReferences);
        boolean is_frame_buffer_valid(@FFMUnsigned byte _num, @FFMPointer long _attachment);
        void calc_texture_size(@FFMPointer long _info, @FFMUnsigned short _width, @FFMUnsigned short _height, @FFMUnsigned short _depth, boolean _cubeMap, boolean _hasMips, @FFMUnsigned short _numLayers, @FFMUnsigned int _format);
        short create_texture(@FFMPointer long _mem, long _flags, @FFMUnsigned byte _skip, @FFMNullable @FFMPointer long _info);
        short create_texture_2d(@FFMUnsigned short _width, @FFMUnsigned short _height, boolean _hasMips, @FFMUnsigned short _numLayers, @FFMUnsigned int _format, long _flags, @FFMNullable @FFMPointer long _mem, long _external);
        short create_texture_2d_scaled(@FFMUnsigned int _ratio, boolean _hasMips, @FFMUnsigned short _numLayers, @FFMUnsigned int _format, long _flags);
        short create_texture_3d(@FFMUnsigned short _width, @FFMUnsigned short _height, @FFMUnsigned short _depth, boolean _hasMips, @FFMUnsigned int _format, long _flags, @FFMNullable @FFMPointer long _mem, long _external);
        short create_texture_cube(@FFMUnsigned short _size, boolean _hasMips, @FFMUnsigned short _numLayers, @FFMUnsigned int _format, long _flags, @FFMNullable @FFMPointer long _mem, long _external);
        short alloc_transient_texture_2d(@FFMUnsigned short _width, @FFMUnsigned short _height, boolean _hasMips, @FFMUnsigned short _numLayers, @FFMUnsigned int _format, long _flags);
        short alloc_transient_texture_3d(@FFMUnsigned short _width, @FFMUnsigned short _height, @FFMUnsigned short _depth, boolean _hasMips, @FFMUnsigned int _format, long _flags);
        short alloc_transient_texture_cube(@FFMUnsigned short _size, boolean _hasMips, @FFMUnsigned short _numLayers, @FFMUnsigned int _format, long _flags);
        void update_texture_2d(@FFMUnsigned short _handle, @FFMUnsigned short _layer, @FFMUnsigned byte _mip, @FFMUnsigned short _x, @FFMUnsigned short _y, @FFMUnsigned short _width, @FFMUnsigned short _height, @FFMPointer long _mem, @FFMUnsigned short _pitch);
        void update_texture_3d(@FFMUnsigned short _handle, @FFMUnsigned byte _mip, @FFMUnsigned short _x, @FFMUnsigned short _y, @FFMUnsigned short _z, @FFMUnsigned short _width, @FFMUnsigned short _height, @FFMUnsigned short _depth, @FFMPointer long _mem);
        void update_texture_cube(@FFMUnsigned short _handle, @FFMUnsigned short _layer, @FFMUnsigned byte _side, @FFMUnsigned byte _mip, @FFMUnsigned short _x, @FFMUnsigned short _y, @FFMUnsigned short _width, @FFMUnsigned short _height, @FFMPointer long _mem, @FFMUnsigned short _pitch);
        void clear_texture(@FFMUnsigned short _handle, @FFMUnsigned byte _mip, @FFMUnsigned byte _numMips, @FFMUnsigned short _layer, @FFMUnsigned short _numLayers);
        int read_texture(@FFMPointer long _src, @FFMPointer long _data);
        void set_texture_name(@FFMUnsigned short _handle, @FFMPointer long _name, int _len);
        @FFMPointer long get_direct_access_ptr(@FFMUnsigned short _handle);
        void destroy_texture(@FFMUnsigned short _handle);
        short create_frame_buffer(@FFMUnsigned short _width, @FFMUnsigned short _height, @FFMUnsigned int _format, long _textureFlags);
        short create_frame_buffer_scaled(@FFMUnsigned int _ratio, @FFMUnsigned int _format, long _textureFlags);
        short create_frame_buffer_from_handles(@FFMUnsigned byte _num, @FFMPointer long _handles, boolean _destroyTextures);
        short create_frame_buffer_from_attachment(@FFMUnsigned byte _num, @FFMPointer long _attachment, boolean _destroyTextures);
        short alloc_transient_frame_buffer_from_handles(@FFMUnsigned byte _num, @FFMPointer long _handles);
        short alloc_transient_frame_buffer_from_attachment(@FFMUnsigned byte _num, @FFMPointer long _attachment);
        short create_frame_buffer_from_swap_chain(@FFMPointer long _desc);
        void update_swap_chain(@FFMUnsigned short _handle, @FFMPointer long _desc);
        void set_frame_buffer_name(@FFMUnsigned short _handle, @FFMPointer long _name, int _len);
        short get_texture(@FFMUnsigned short _handle, @FFMUnsigned byte _attachment);
        void destroy_frame_buffer(@FFMUnsigned short _handle);
        short create_uniform(@FFMPointer long _name, @FFMUnsigned int _type, @FFMUnsigned short _num);
        short create_uniform_with_freq(@FFMPointer long _name, @FFMUnsigned int _freq, @FFMUnsigned int _type, @FFMUnsigned short _num);
        void get_uniform_info(@FFMUnsigned short _handle, @FFMPointer long _info);
        void destroy_uniform(@FFMUnsigned short _handle);
        short create_occlusion_query();
        int get_result(@FFMUnsigned short _handle, @FFMNullable @FFMPointer long _result);
        void destroy_occlusion_query(@FFMUnsigned short _handle);
        void set_palette_color(@FFMUnsigned byte _index, @FFMPointer long _rgba);
        void set_palette_color_rgba32f(@FFMUnsigned byte _index, float _r, float _g, float _b, float _a);
        void set_palette_color_rgba8(@FFMUnsigned byte _index, @FFMUnsigned int _rgba);
        void set_view_name(@FFMUnsigned short _id, @FFMPointer long _name, int _len);
        void set_view_rect(@FFMUnsigned short _id, short _x, short _y, @FFMUnsigned short _width, @FFMUnsigned short _height, float _minDepth, float _maxDepth);
        void set_view_rect_ratio(@FFMUnsigned short _id, short _x, short _y, @FFMUnsigned int _ratio);
        void set_view_scissor(@FFMUnsigned short _id, @FFMUnsigned short _x, @FFMUnsigned short _y, @FFMUnsigned short _width, @FFMUnsigned short _height);
        void set_view_depth_bias(@FFMUnsigned short _id, int _constant, float _slopeScale, float _clamp);
        void set_view_sample_mask(@FFMUnsigned short _id, @FFMUnsigned int _mask);
        void set_view_clear(@FFMUnsigned short _id, @FFMUnsigned short _flags, @FFMUnsigned int _rgba, float _depth, @FFMUnsigned byte _stencil);
        void set_view_clear_mrt(@FFMUnsigned short _id, @FFMUnsigned short _flags, float _depth, @FFMUnsigned byte _stencil, @FFMUnsigned byte _0, @FFMUnsigned byte _1, @FFMUnsigned byte _2, @FFMUnsigned byte _3, @FFMUnsigned byte _4, @FFMUnsigned byte _5, @FFMUnsigned byte _6, @FFMUnsigned byte _7);
        void set_view_mode(@FFMUnsigned short _id, @FFMUnsigned int _mode);
        void set_view_frame_buffer(@FFMUnsigned short _id, @FFMUnsigned short _handle);
        void set_view_transform(@FFMUnsigned short _id, @FFMNullable @FFMPointer long _view, @FFMNullable @FFMPointer long _proj);
        void set_view_order(@FFMUnsigned short _id, @FFMUnsigned short _num, @FFMNullable @FFMPointer long _order);
        void set_view_shading_rate(@FFMUnsigned short _id, @FFMUnsigned int _shadingRate);
        void reset_view(@FFMUnsigned short _id);
        @FFMPointer long encoder_begin(boolean _forceNewEncoder);
        void encoder_end(@FFMPointer long _encoder);
        void encoder_set_marker(@FFMPointer long _this, @FFMPointer long _name, int _len);
        void encoder_set_state(@FFMPointer long _this, long _state, @FFMUnsigned int _rgba);
        void encoder_set_condition(@FFMPointer long _this, @FFMUnsigned short _handle, boolean _visible);
        void encoder_set_stencil(@FFMPointer long _this, @FFMUnsigned int _fstencil, @FFMUnsigned int _bstencil);
        void encoder_set_sample_mask(@FFMPointer long _this, @FFMUnsigned int _mask);
        short encoder_set_scissor(@FFMPointer long _this, @FFMUnsigned short _x, @FFMUnsigned short _y, @FFMUnsigned short _width, @FFMUnsigned short _height);
        void encoder_set_scissor_cached(@FFMPointer long _this, @FFMUnsigned short _cache);
        short encoder_set_depth_control(@FFMPointer long _this, int _constant, float _slopeScale, float _clamp, boolean _depthClamp);
        void encoder_set_depth_control_cached(@FFMPointer long _this, @FFMUnsigned short _cache);
        int encoder_set_transform(@FFMPointer long _this, @FFMPointer long _mtx, @FFMUnsigned short _num);
        void encoder_set_transform_cached(@FFMPointer long _this, @FFMUnsigned int _cache, @FFMUnsigned short _num);
        int encoder_alloc_transform(@FFMPointer long _this, @FFMPointer long _transform, @FFMUnsigned short _num);
        void encoder_set_uniform(@FFMPointer long _this, @FFMUnsigned short _handle, @FFMPointer long _value, @FFMUnsigned short _num);
        void encoder_set_uniform_ref(@FFMPointer long _this, @FFMUnsigned short _handle, @FFMPointer long _value, @FFMUnsigned short _num);
        void set_view_uniform(@FFMUnsigned short _id, @FFMUnsigned short _handle, @FFMPointer long _value, @FFMUnsigned short _num);
        void set_frame_uniform(@FFMUnsigned short _handle, @FFMPointer long _value, @FFMUnsigned short _num);
        void encoder_set_index_buffer(@FFMPointer long _this, @FFMUnsigned short _handle, @FFMUnsigned int _firstIndex, @FFMUnsigned int _numIndices);
        void encoder_set_dynamic_index_buffer(@FFMPointer long _this, @FFMUnsigned short _handle, @FFMUnsigned int _firstIndex, @FFMUnsigned int _numIndices);
        void encoder_set_transient_index_buffer(@FFMPointer long _this, @FFMPointer long _tib, @FFMUnsigned int _firstIndex, @FFMUnsigned int _numIndices);
        void encoder_set_vertex_buffer(@FFMPointer long _this, @FFMUnsigned byte _stream, @FFMUnsigned short _handle, @FFMUnsigned int _startVertex, @FFMUnsigned int _numVertices);
        void encoder_set_vertex_buffer_with_layout(@FFMPointer long _this, @FFMUnsigned byte _stream, @FFMUnsigned short _handle, @FFMUnsigned int _startVertex, @FFMUnsigned int _numVertices, @FFMUnsigned short _layoutHandle);
        void encoder_set_dynamic_vertex_buffer(@FFMPointer long _this, @FFMUnsigned byte _stream, @FFMUnsigned short _handle, @FFMUnsigned int _startVertex, @FFMUnsigned int _numVertices);
        void encoder_set_dynamic_vertex_buffer_with_layout(@FFMPointer long _this, @FFMUnsigned byte _stream, @FFMUnsigned short _handle, @FFMUnsigned int _startVertex, @FFMUnsigned int _numVertices, @FFMUnsigned short _layoutHandle);
        void encoder_set_transient_vertex_buffer(@FFMPointer long _this, @FFMUnsigned byte _stream, @FFMPointer long _tvb, @FFMUnsigned int _startVertex, @FFMUnsigned int _numVertices);
        void encoder_set_transient_vertex_buffer_with_layout(@FFMPointer long _this, @FFMUnsigned byte _stream, @FFMPointer long _tvb, @FFMUnsigned int _startVertex, @FFMUnsigned int _numVertices, @FFMUnsigned short _layoutHandle);
        void encoder_set_vertex_count(@FFMPointer long _this, @FFMUnsigned int _numVertices);
        void encoder_set_instance_data_buffer(@FFMPointer long _this, @FFMPointer long _idb, @FFMUnsigned int _start, @FFMUnsigned int _num);
        void encoder_set_instance_data_from_vertex_buffer(@FFMPointer long _this, @FFMUnsigned short _handle, @FFMUnsigned int _start, @FFMUnsigned int _num);
        void encoder_set_instance_data_from_dynamic_vertex_buffer(@FFMPointer long _this, @FFMUnsigned short _handle, @FFMUnsigned int _start, @FFMUnsigned int _num);
        void encoder_set_instance_count(@FFMPointer long _this, @FFMUnsigned int _numInstances);
        void encoder_set_texture(@FFMPointer long _this, @FFMUnsigned byte _stage, @FFMUnsigned short _sampler, @FFMUnsigned short _handle, @FFMUnsigned int _flags);
        void encoder_set_texture_view(@FFMPointer long _this, @FFMUnsigned byte _stage, @FFMUnsigned short _sampler, @FFMUnsigned short _handle, @FFMUnsigned short _firstLayer, @FFMUnsigned short _numLayers, @FFMUnsigned byte _firstMip, @FFMUnsigned byte _numMips, @FFMUnsigned int _flags, @FFMUnsigned byte _lodMin, @FFMUnsigned byte _lodMax);
        void encoder_touch(@FFMPointer long _this, @FFMUnsigned short _id);
        void encoder_submit(@FFMPointer long _this, @FFMUnsigned short _id, @FFMUnsigned short _handle, @FFMUnsigned int _depth, @FFMUnsigned byte _flags);
        void encoder_submit_occlusion_query(@FFMPointer long _this, @FFMUnsigned short _id, @FFMUnsigned short _program, @FFMUnsigned short _occlusionQuery, @FFMUnsigned int _depth, @FFMUnsigned byte _flags);
        void encoder_submit_indirect(@FFMPointer long _this, @FFMUnsigned short _id, @FFMUnsigned short _handle, @FFMUnsigned short _indirectHandle, @FFMUnsigned int _start, @FFMUnsigned int _num, @FFMUnsigned int _depth, @FFMUnsigned byte _flags);
        void encoder_submit_indirect_count(@FFMPointer long _this, @FFMUnsigned short _id, @FFMUnsigned short _program, @FFMUnsigned short _indirectHandle, @FFMUnsigned int _start, @FFMUnsigned short _numHandle, @FFMUnsigned int _numIndex, @FFMUnsigned int _numMax, @FFMUnsigned int _depth, @FFMUnsigned byte _flags);
        void encoder_set_compute_index_buffer(@FFMPointer long _this, @FFMUnsigned byte _stage, @FFMUnsigned short _handle, @FFMUnsigned int _access, @FFMUnsigned int _offset, @FFMUnsigned int _size);
        void encoder_set_compute_vertex_buffer(@FFMPointer long _this, @FFMUnsigned byte _stage, @FFMUnsigned short _handle, @FFMUnsigned int _access, @FFMUnsigned int _offset, @FFMUnsigned int _size);
        void encoder_set_compute_dynamic_index_buffer(@FFMPointer long _this, @FFMUnsigned byte _stage, @FFMUnsigned short _handle, @FFMUnsigned int _access, @FFMUnsigned int _offset, @FFMUnsigned int _size);
        void encoder_set_compute_dynamic_vertex_buffer(@FFMPointer long _this, @FFMUnsigned byte _stage, @FFMUnsigned short _handle, @FFMUnsigned int _access, @FFMUnsigned int _offset, @FFMUnsigned int _size);
        void encoder_set_compute_indirect_buffer(@FFMPointer long _this, @FFMUnsigned byte _stage, @FFMUnsigned short _handle, @FFMUnsigned int _access);
        void encoder_set_image(@FFMPointer long _this, @FFMUnsigned byte _stage, @FFMUnsigned short _handle, @FFMUnsigned byte _mip, @FFMUnsigned int _access, @FFMUnsigned int _format);
        void encoder_set_image_view(@FFMPointer long _this, @FFMUnsigned byte _stage, @FFMUnsigned short _handle, @FFMUnsigned short _firstLayer, @FFMUnsigned short _numLayers, @FFMUnsigned byte _mip, @FFMUnsigned int _access, @FFMUnsigned int _format);
        void encoder_dispatch(@FFMPointer long _this, @FFMUnsigned short _id, @FFMUnsigned short _handle, @FFMUnsigned int _numX, @FFMUnsigned int _numY, @FFMUnsigned int _numZ, @FFMUnsigned byte _flags);
        void encoder_dispatch_indirect(@FFMPointer long _this, @FFMUnsigned short _id, @FFMUnsigned short _handle, @FFMUnsigned short _indirectHandle, @FFMUnsigned int _start, @FFMUnsigned int _num, @FFMUnsigned byte _flags);
        void encoder_discard(@FFMPointer long _this, @FFMUnsigned byte _flags);
        void encoder_blit(@FFMPointer long _this, @FFMUnsigned short _id, @FFMPointer long _dst, @FFMPointer long _src);
        void encoder_blit_buffer(@FFMPointer long _this, @FFMUnsigned short _id, @FFMPointer long _dst, @FFMPointer long _src);
        void encoder_blit_to_buffer(@FFMPointer long _this, @FFMUnsigned short _id, @FFMPointer long _dst, @FFMPointer long _src);
        void encoder_blit_from_buffer(@FFMPointer long _this, @FFMUnsigned short _id, @FFMPointer long _dst, @FFMPointer long _src);
        void request_screen_shot(@FFMUnsigned short _handle, @FFMPointer long _filePath);
        void set_marker(@FFMPointer long _name, int _len);
        void set_state(long _state, @FFMUnsigned int _rgba);
        void set_condition(@FFMUnsigned short _handle, boolean _visible);
        void set_stencil(@FFMUnsigned int _fstencil, @FFMUnsigned int _bstencil);
        void set_sample_mask(@FFMUnsigned int _mask);
        short set_scissor(@FFMUnsigned short _x, @FFMUnsigned short _y, @FFMUnsigned short _width, @FFMUnsigned short _height);
        void set_scissor_cached(@FFMUnsigned short _cache);
        short set_depth_control(int _constant, float _slopeScale, float _clamp, boolean _depthClamp);
        void set_depth_control_cached(@FFMUnsigned short _cache);
        int set_transform(@FFMPointer long _mtx, @FFMUnsigned short _num);
        void set_transform_cached(@FFMUnsigned int _cache, @FFMUnsigned short _num);
        int alloc_transform(@FFMPointer long _transform, @FFMUnsigned short _num);
        void set_uniform(@FFMUnsigned short _handle, @FFMPointer long _value, @FFMUnsigned short _num);
        void set_uniform_ref(@FFMUnsigned short _handle, @FFMPointer long _value, @FFMUnsigned short _num);
        void set_index_buffer(@FFMUnsigned short _handle, @FFMUnsigned int _firstIndex, @FFMUnsigned int _numIndices);
        void set_dynamic_index_buffer(@FFMUnsigned short _handle, @FFMUnsigned int _firstIndex, @FFMUnsigned int _numIndices);
        void set_transient_index_buffer(@FFMPointer long _tib, @FFMUnsigned int _firstIndex, @FFMUnsigned int _numIndices);
        void set_vertex_buffer(@FFMUnsigned byte _stream, @FFMUnsigned short _handle, @FFMUnsigned int _startVertex, @FFMUnsigned int _numVertices);
        void set_vertex_buffer_with_layout(@FFMUnsigned byte _stream, @FFMUnsigned short _handle, @FFMUnsigned int _startVertex, @FFMUnsigned int _numVertices, @FFMUnsigned short _layoutHandle);
        void set_dynamic_vertex_buffer(@FFMUnsigned byte _stream, @FFMUnsigned short _handle, @FFMUnsigned int _startVertex, @FFMUnsigned int _numVertices);
        void set_dynamic_vertex_buffer_with_layout(@FFMUnsigned byte _stream, @FFMUnsigned short _handle, @FFMUnsigned int _startVertex, @FFMUnsigned int _numVertices, @FFMUnsigned short _layoutHandle);
        void set_transient_vertex_buffer(@FFMUnsigned byte _stream, @FFMPointer long _tvb, @FFMUnsigned int _startVertex, @FFMUnsigned int _numVertices);
        void set_transient_vertex_buffer_with_layout(@FFMUnsigned byte _stream, @FFMPointer long _tvb, @FFMUnsigned int _startVertex, @FFMUnsigned int _numVertices, @FFMUnsigned short _layoutHandle);
        void set_vertex_count(@FFMUnsigned int _numVertices);
        void set_instance_data_buffer(@FFMPointer long _idb, @FFMUnsigned int _start, @FFMUnsigned int _num);
        void set_instance_data_from_vertex_buffer(@FFMUnsigned short _handle, @FFMUnsigned int _start, @FFMUnsigned int _num);
        void set_instance_data_from_dynamic_vertex_buffer(@FFMUnsigned short _handle, @FFMUnsigned int _start, @FFMUnsigned int _num);
        void set_instance_count(@FFMUnsigned int _numInstances);
        void set_texture(@FFMUnsigned byte _stage, @FFMUnsigned short _sampler, @FFMUnsigned short _handle, @FFMUnsigned int _flags);
        void set_texture_view(@FFMUnsigned byte _stage, @FFMUnsigned short _sampler, @FFMUnsigned short _handle, @FFMUnsigned short _firstLayer, @FFMUnsigned short _numLayers, @FFMUnsigned byte _firstMip, @FFMUnsigned byte _numMips, @FFMUnsigned int _flags, @FFMUnsigned byte _lodMin, @FFMUnsigned byte _lodMax);
        void touch(@FFMUnsigned short _id);
        void submit(@FFMUnsigned short _id, @FFMUnsigned short _program, @FFMUnsigned int _depth, @FFMUnsigned byte _flags);
        void submit_occlusion_query(@FFMUnsigned short _id, @FFMUnsigned short _program, @FFMUnsigned short _occlusionQuery, @FFMUnsigned int _depth, @FFMUnsigned byte _flags);
        void submit_indirect(@FFMUnsigned short _id, @FFMUnsigned short _program, @FFMUnsigned short _indirectHandle, @FFMUnsigned int _start, @FFMUnsigned int _num, @FFMUnsigned int _depth, @FFMUnsigned byte _flags);
        void submit_indirect_count(@FFMUnsigned short _id, @FFMUnsigned short _program, @FFMUnsigned short _indirectHandle, @FFMUnsigned int _start, @FFMUnsigned short _numHandle, @FFMUnsigned int _numIndex, @FFMUnsigned int _numMax, @FFMUnsigned int _depth, @FFMUnsigned byte _flags);
        void set_compute_index_buffer(@FFMUnsigned byte _stage, @FFMUnsigned short _handle, @FFMUnsigned int _access, @FFMUnsigned int _offset, @FFMUnsigned int _size);
        void set_compute_vertex_buffer(@FFMUnsigned byte _stage, @FFMUnsigned short _handle, @FFMUnsigned int _access, @FFMUnsigned int _offset, @FFMUnsigned int _size);
        void set_compute_dynamic_index_buffer(@FFMUnsigned byte _stage, @FFMUnsigned short _handle, @FFMUnsigned int _access, @FFMUnsigned int _offset, @FFMUnsigned int _size);
        void set_compute_dynamic_vertex_buffer(@FFMUnsigned byte _stage, @FFMUnsigned short _handle, @FFMUnsigned int _access, @FFMUnsigned int _offset, @FFMUnsigned int _size);
        void set_compute_indirect_buffer(@FFMUnsigned byte _stage, @FFMUnsigned short _handle, @FFMUnsigned int _access);
        void set_image(@FFMUnsigned byte _stage, @FFMUnsigned short _handle, @FFMUnsigned byte _mip, @FFMUnsigned int _access, @FFMUnsigned int _format);
        void set_image_view(@FFMUnsigned byte _stage, @FFMUnsigned short _handle, @FFMUnsigned short _firstLayer, @FFMUnsigned short _numLayers, @FFMUnsigned byte _mip, @FFMUnsigned int _access, @FFMUnsigned int _format);
        void dispatch(@FFMUnsigned short _id, @FFMUnsigned short _program, @FFMUnsigned int _numX, @FFMUnsigned int _numY, @FFMUnsigned int _numZ, @FFMUnsigned byte _flags);
        void dispatch_indirect(@FFMUnsigned short _id, @FFMUnsigned short _program, @FFMUnsigned short _indirectHandle, @FFMUnsigned int _start, @FFMUnsigned int _num, @FFMUnsigned byte _flags);
        void discard(@FFMUnsigned byte _flags);
        void blit(@FFMUnsigned short _id, @FFMPointer long _dst, @FFMPointer long _src);
        void blit_buffer(@FFMUnsigned short _id, @FFMPointer long _dst, @FFMPointer long _src);
        void blit_to_buffer(@FFMUnsigned short _id, @FFMPointer long _dst, @FFMPointer long _src);
        void blit_from_buffer(@FFMUnsigned short _id, @FFMPointer long _dst, @FFMPointer long _src);
    }

    /** Returns the bgfx {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return BGFX;
    }

    public static final int BGFX_API_VERSION = 178;

    public static final short BGFX_INVALID_HANDLE = (short)0xFFFF;

    public static final long
        BGFX_STATE_WRITE_R                 = 0x1L,
        BGFX_STATE_WRITE_G                 = 0x2L,
        BGFX_STATE_WRITE_B                 = 0x4L,
        BGFX_STATE_WRITE_A                 = 0x8L,
        BGFX_STATE_WRITE_Z                 = 0x4000000000L,
        BGFX_STATE_WRITE_RGB               = BGFX_STATE_WRITE_R | BGFX_STATE_WRITE_G | BGFX_STATE_WRITE_B,
        BGFX_STATE_WRITE_MASK              = BGFX_STATE_WRITE_RGB | BGFX_STATE_WRITE_A | BGFX_STATE_WRITE_Z,
        BGFX_STATE_DEPTH_TEST_LESS         = 0x10L,
        BGFX_STATE_DEPTH_TEST_LEQUAL       = 0x20L,
        BGFX_STATE_DEPTH_TEST_EQUAL        = 0x30L,
        BGFX_STATE_DEPTH_TEST_GEQUAL       = 0x40L,
        BGFX_STATE_DEPTH_TEST_GREATER      = 0x50L,
        BGFX_STATE_DEPTH_TEST_NOTEQUAL     = 0x60L,
        BGFX_STATE_DEPTH_TEST_NEVER        = 0x70L,
        BGFX_STATE_DEPTH_TEST_ALWAYS       = 0x80L,
        BGFX_STATE_BLEND_ZERO              = 0x1000L,
        BGFX_STATE_BLEND_ONE               = 0x2000L,
        BGFX_STATE_BLEND_SRC_COLOR         = 0x3000L,
        BGFX_STATE_BLEND_INV_SRC_COLOR     = 0x4000L,
        BGFX_STATE_BLEND_SRC_ALPHA         = 0x5000L,
        BGFX_STATE_BLEND_INV_SRC_ALPHA     = 0x6000L,
        BGFX_STATE_BLEND_DST_ALPHA         = 0x7000L,
        BGFX_STATE_BLEND_INV_DST_ALPHA     = 0x8000L,
        BGFX_STATE_BLEND_DST_COLOR         = 0x9000L,
        BGFX_STATE_BLEND_INV_DST_COLOR     = 0xA000L,
        BGFX_STATE_BLEND_SRC_ALPHA_SAT     = 0xB000L,
        BGFX_STATE_BLEND_FACTOR            = 0xC000L,
        BGFX_STATE_BLEND_INV_FACTOR        = 0xD000L,
        BGFX_STATE_BLEND_EQUATION_ADD      = 0x0L,
        BGFX_STATE_BLEND_EQUATION_SUB      = 0x10000000L,
        BGFX_STATE_BLEND_EQUATION_REVSUB   = 0x20000000L,
        BGFX_STATE_BLEND_EQUATION_MIN      = 0x30000000L,
        BGFX_STATE_BLEND_EQUATION_MAX      = 0x40000000L,
        BGFX_STATE_CULL_CW                 = 0x1000000000L,
        BGFX_STATE_CULL_CCW                = 0x2000000000L,
        BGFX_STATE_PT_TRISTRIP             = 0x1000000000000L,
        BGFX_STATE_PT_LINES                = 0x2000000000000L,
        BGFX_STATE_PT_LINESTRIP            = 0x3000000000000L,
        BGFX_STATE_PT_POINTS               = 0x4000000000000L,
        BGFX_STATE_MSAA                    = 0x100000000000000L,
        BGFX_STATE_LINEAA                  = 0x200000000000000L,
        BGFX_STATE_CONSERVATIVE_RASTER     = 0x400000000000000L,
        BGFX_STATE_NONE                    = 0x0L,
        BGFX_STATE_FRONT_CCW               = 0x8000000000L,
        BGFX_STATE_BLEND_INDEPENDENT       = 0x400000000L,
        BGFX_STATE_BLEND_ALPHA_TO_COVERAGE = 0x800000000L,
        BGFX_STATE_DEFAULT                 = (0L
        | BGFX_STATE_WRITE_RGB
        | BGFX_STATE_WRITE_A
        | BGFX_STATE_WRITE_Z
        | BGFX_STATE_DEPTH_TEST_LESS
        | BGFX_STATE_CULL_CW
        | BGFX_STATE_MSAA)
        ;

    public static final long
        BGFX_STATE_DEPTH_TEST_MASK     = 0xF0L,
        BGFX_STATE_BLEND_MASK          = 0xFFFF000L,
        BGFX_STATE_BLEND_EQUATION_MASK = 0x3F0000000L,
        BGFX_STATE_CULL_MASK           = 0x3000000000L,
        BGFX_STATE_ALPHA_REF_MASK      = 0xFF0000000000L,
        BGFX_STATE_PT_MASK             = 0x7000000000000L,
        BGFX_STATE_POINT_SIZE_MASK     = 0xF0000000000000L,
        BGFX_STATE_RESERVED_MASK       = 0xe000000000000000L,
        BGFX_STATE_MASK                = 0xffffffffffffffffL;

    public static final int
        BGFX_STATE_DEPTH_TEST_SHIFT     = 4,
        BGFX_STATE_BLEND_SHIFT          = 12,
        BGFX_STATE_BLEND_EQUATION_SHIFT = 28,
        BGFX_STATE_CULL_SHIFT           = 36,
        BGFX_STATE_ALPHA_REF_SHIFT      = 40,
        BGFX_STATE_PT_SHIFT             = 48,
        BGFX_STATE_POINT_SIZE_SHIFT     = 52,
        BGFX_STATE_RESERVED_SHIFT       = 61;

    public static final int
        BGFX_STENCIL_TEST_LESS         = 0x10000,
        BGFX_STENCIL_TEST_LEQUAL       = 0x20000,
        BGFX_STENCIL_TEST_EQUAL        = 0x30000,
        BGFX_STENCIL_TEST_GEQUAL       = 0x40000,
        BGFX_STENCIL_TEST_GREATER      = 0x50000,
        BGFX_STENCIL_TEST_NOTEQUAL     = 0x60000,
        BGFX_STENCIL_TEST_NEVER        = 0x70000,
        BGFX_STENCIL_TEST_ALWAYS       = 0x80000,
        BGFX_STENCIL_OP_FAIL_S_ZERO    = 0x0,
        BGFX_STENCIL_OP_FAIL_S_KEEP    = 0x100000,
        BGFX_STENCIL_OP_FAIL_S_REPLACE = 0x200000,
        BGFX_STENCIL_OP_FAIL_S_INCR    = 0x300000,
        BGFX_STENCIL_OP_FAIL_S_INCRSAT = 0x400000,
        BGFX_STENCIL_OP_FAIL_S_DECR    = 0x500000,
        BGFX_STENCIL_OP_FAIL_S_DECRSAT = 0x600000,
        BGFX_STENCIL_OP_FAIL_S_INVERT  = 0x700000,
        BGFX_STENCIL_OP_FAIL_Z_ZERO    = 0x0,
        BGFX_STENCIL_OP_FAIL_Z_KEEP    = 0x1000000,
        BGFX_STENCIL_OP_FAIL_Z_REPLACE = 0x2000000,
        BGFX_STENCIL_OP_FAIL_Z_INCR    = 0x3000000,
        BGFX_STENCIL_OP_FAIL_Z_INCRSAT = 0x4000000,
        BGFX_STENCIL_OP_FAIL_Z_DECR    = 0x5000000,
        BGFX_STENCIL_OP_FAIL_Z_DECRSAT = 0x6000000,
        BGFX_STENCIL_OP_FAIL_Z_INVERT  = 0x7000000,
        BGFX_STENCIL_OP_PASS_Z_ZERO    = 0x0,
        BGFX_STENCIL_OP_PASS_Z_KEEP    = 0x10000000,
        BGFX_STENCIL_OP_PASS_Z_REPLACE = 0x20000000,
        BGFX_STENCIL_OP_PASS_Z_INCR    = 0x30000000,
        BGFX_STENCIL_OP_PASS_Z_INCRSAT = 0x40000000,
        BGFX_STENCIL_OP_PASS_Z_DECR    = 0x50000000,
        BGFX_STENCIL_OP_PASS_Z_DECRSAT = 0x60000000,
        BGFX_STENCIL_OP_PASS_Z_INVERT  = 0x70000000,
        BGFX_STENCIL_NONE              = 0xFF00;

    public static final int
        BGFX_STENCIL_FUNC_REF_SHIFT   = 0,
        BGFX_STENCIL_FUNC_REF_MASK    = 0xFF,
        BGFX_STENCIL_FUNC_RMASK_SHIFT = 8,
        BGFX_STENCIL_FUNC_RMASK_MASK  = 0xFF00,
        BGFX_STENCIL_TEST_SHIFT       = 16,
        BGFX_STENCIL_TEST_MASK        = 0xF0000,
        BGFX_STENCIL_OP_FAIL_S_SHIFT  = 20,
        BGFX_STENCIL_OP_FAIL_S_MASK   = 0xF00000,
        BGFX_STENCIL_OP_FAIL_Z_SHIFT  = 24,
        BGFX_STENCIL_OP_FAIL_Z_MASK   = 0xF000000,
        BGFX_STENCIL_OP_PASS_Z_SHIFT  = 28,
        BGFX_STENCIL_OP_PASS_Z_MASK   = 0xf0000000,
        BGFX_STENCIL_MASK             = 0xffffffff;

    public static final int
        BGFX_CLEAR_NONE               = 0x0,
        BGFX_CLEAR_COLOR              = 0x1,
        BGFX_CLEAR_DEPTH              = 0x2,
        BGFX_CLEAR_STENCIL            = 0x4,
        BGFX_CLEAR_DISCARD_COLOR_0    = 0x8,
        BGFX_CLEAR_DISCARD_COLOR_1    = 0x10,
        BGFX_CLEAR_DISCARD_COLOR_2    = 0x20,
        BGFX_CLEAR_DISCARD_COLOR_3    = 0x40,
        BGFX_CLEAR_DISCARD_COLOR_4    = 0x80,
        BGFX_CLEAR_DISCARD_COLOR_5    = 0x100,
        BGFX_CLEAR_DISCARD_COLOR_6    = 0x200,
        BGFX_CLEAR_DISCARD_COLOR_7    = 0x400,
        BGFX_CLEAR_DISCARD_DEPTH      = 0x800,
        BGFX_CLEAR_DISCARD_STENCIL    = 0x1000,
        BGFX_CLEAR_DISCARD_COLOR_MASK = (0
        | BGFX_CLEAR_DISCARD_COLOR_0
        | BGFX_CLEAR_DISCARD_COLOR_1
        | BGFX_CLEAR_DISCARD_COLOR_2
        | BGFX_CLEAR_DISCARD_COLOR_3
        | BGFX_CLEAR_DISCARD_COLOR_4
        | BGFX_CLEAR_DISCARD_COLOR_5
        | BGFX_CLEAR_DISCARD_COLOR_6
        | BGFX_CLEAR_DISCARD_COLOR_7)
        ,
        BGFX_CLEAR_DISCARD_MASK       = (0
        | BGFX_CLEAR_DISCARD_COLOR_MASK
        | BGFX_CLEAR_DISCARD_DEPTH
        | BGFX_CLEAR_DISCARD_STENCIL)
        ;

    public static final byte
        BGFX_DISCARD_NONE           = 0x0,
        BGFX_DISCARD_BINDINGS       = 0x1,
        BGFX_DISCARD_INDEX_BUFFER   = 0x2,
        BGFX_DISCARD_INSTANCE_DATA  = 0x4,
        BGFX_DISCARD_STATE          = 0x8,
        BGFX_DISCARD_TRANSFORM      = 0x10,
        BGFX_DISCARD_VERTEX_STREAMS = 0x20,
        BGFX_DISCARD_ALL            = (byte)0xFF;

    public static final int
        BGFX_DEBUG_NONE      = 0x0,
        BGFX_DEBUG_WIREFRAME = 0x1,
        BGFX_DEBUG_IFH       = 0x2,
        BGFX_DEBUG_STATS     = 0x4,
        BGFX_DEBUG_TEXT      = 0x8,
        BGFX_DEBUG_PROFILER  = 0x10;

    public static final int
        BGFX_DIAGNOSTIC_NONE            = 0x0,
        BGFX_DIAGNOSTIC_VERBOSE         = 0x1,
        BGFX_DIAGNOSTIC_GPU_VALIDATION  = 0x2,
        BGFX_DIAGNOSTIC_SYNC_VALIDATION = 0x4,
        BGFX_DIAGNOSTIC_SERIALIZE       = 0x8,
        BGFX_DIAGNOSTIC_DRAW_VALIDATION = 0x10;

    public static final int
        BGFX_BUFFER_NONE               = 0x0,
        BGFX_BUFFER_COMPUTE_READ       = 0x100,
        BGFX_BUFFER_COMPUTE_WRITE      = 0x200,
        BGFX_BUFFER_DRAW_INDIRECT      = 0x400,
        BGFX_BUFFER_ALLOW_RESIZE       = 0x800,
        BGFX_BUFFER_INDEX32            = 0x1000,
        BGFX_BUFFER_COMPUTE_READ_WRITE = (0
        | BGFX_BUFFER_COMPUTE_READ
        | BGFX_BUFFER_COMPUTE_WRITE)
        ;

    public static final long
        BGFX_TEXTURE_NONE            = 0x0L,
        BGFX_TEXTURE_MSAA_SAMPLE     = 0x800000000L,
        BGFX_TEXTURE_RT              = 0x1000000000L,
        BGFX_TEXTURE_RT_MSAA_X2      = 0x2000000000L,
        BGFX_TEXTURE_RT_MSAA_X4      = 0x3000000000L,
        BGFX_TEXTURE_RT_MSAA_X8      = 0x4000000000L,
        BGFX_TEXTURE_RT_MSAA_X16     = 0x5000000000L,
        BGFX_TEXTURE_RT_WRITE_ONLY   = 0x8000000000L,
        BGFX_TEXTURE_COMPUTE_WRITE   = 0x100000000000L,
        BGFX_TEXTURE_SRGB            = 0x200000000000L,
        BGFX_TEXTURE_BLIT_DST        = 0x400000000000L,
        BGFX_TEXTURE_READ_BACK       = 0x800000000000L,
        BGFX_TEXTURE_RT_TRANSIENT    = 0x10000000000L,
        BGFX_TEXTURE_EXTERNAL_SHARED = 0x1000000000000L,
        BGFX_TEXTURE_SRGB_MUTABLE    = 0x40000000000000L;

    public static final int
        BGFX_TEXTURE_RT_MSAA_SHIFT   = 36,
        BGFX_TEXTURE_RT_SHIFT        = 36,
        BGFX_TEXTURE_MIP_COUNT_SHIFT = 49;

    public static final long
        BGFX_TEXTURE_RT_MSAA_MASK   = 0x7000000000L,
        BGFX_TEXTURE_RT_MASK        = 0xF000000000L,
        BGFX_TEXTURE_MIP_COUNT_MASK = 0x3E000000000000L;

    public static final int
        BGFX_SAMPLER_NONE             = 0x0,
        BGFX_SAMPLER_U_MIRROR         = 0x1,
        BGFX_SAMPLER_U_CLAMP          = 0x2,
        BGFX_SAMPLER_U_BORDER         = 0x3,
        BGFX_SAMPLER_V_MIRROR         = 0x4,
        BGFX_SAMPLER_V_CLAMP          = 0x8,
        BGFX_SAMPLER_V_BORDER         = 0xC,
        BGFX_SAMPLER_W_MIRROR         = 0x10,
        BGFX_SAMPLER_W_CLAMP          = 0x20,
        BGFX_SAMPLER_W_BORDER         = 0x30,
        BGFX_SAMPLER_UVW_MIRROR       = (0 | BGFX_SAMPLER_U_MIRROR | BGFX_SAMPLER_V_MIRROR | BGFX_SAMPLER_W_MIRROR),
        BGFX_SAMPLER_UVW_CLAMP        = (0 | BGFX_SAMPLER_U_CLAMP | BGFX_SAMPLER_V_CLAMP | BGFX_SAMPLER_W_CLAMP),
        BGFX_SAMPLER_UVW_BORDER       = (0 | BGFX_SAMPLER_U_BORDER | BGFX_SAMPLER_V_BORDER | BGFX_SAMPLER_W_BORDER),
        BGFX_SAMPLER_MIN_POINT        = 0x40,
        BGFX_SAMPLER_MIN_ANISOTROPIC  = 0x80,
        BGFX_SAMPLER_MAG_POINT        = 0x100,
        BGFX_SAMPLER_MAG_ANISOTROPIC  = 0x200,
        BGFX_SAMPLER_MIP_POINT        = 0x400,
        BGFX_SAMPLER_POINT            = (0 | BGFX_SAMPLER_MIN_POINT | BGFX_SAMPLER_MAG_POINT | BGFX_SAMPLER_MIP_POINT),
        BGFX_SAMPLER_COMPARE_LESS     = 0x10000,
        BGFX_SAMPLER_COMPARE_LEQUAL   = 0x20000,
        BGFX_SAMPLER_COMPARE_EQUAL    = 0x30000,
        BGFX_SAMPLER_COMPARE_GEQUAL   = 0x40000,
        BGFX_SAMPLER_COMPARE_GREATER  = 0x50000,
        BGFX_SAMPLER_COMPARE_NOTEQUAL = 0x60000,
        BGFX_SAMPLER_COMPARE_NEVER    = 0x70000,
        BGFX_SAMPLER_COMPARE_ALWAYS   = 0x80000,
        BGFX_SAMPLER_SAMPLE_STENCIL   = 0x100000,
        BGFX_SAMPLER_SRGB             = 0x200000;

    public static final int
        BGFX_SAMPLER_U_SHIFT            = 0,
        BGFX_SAMPLER_U_MASK             = 0x3,
        BGFX_SAMPLER_V_SHIFT            = 2,
        BGFX_SAMPLER_V_MASK             = 0xC,
        BGFX_SAMPLER_W_SHIFT            = 4,
        BGFX_SAMPLER_W_MASK             = 0x30,
        BGFX_SAMPLER_MIN_SHIFT          = 6,
        BGFX_SAMPLER_MIN_MASK           = 0xC0,
        BGFX_SAMPLER_MAG_SHIFT          = 8,
        BGFX_SAMPLER_MAG_MASK           = 0x300,
        BGFX_SAMPLER_MIP_SHIFT          = 10,
        BGFX_SAMPLER_MIP_MASK           = 0x400,
        BGFX_SAMPLER_COMPARE_SHIFT      = 16,
        BGFX_SAMPLER_COMPARE_MASK       = 0xF0000,
        BGFX_SAMPLER_BORDER_COLOR_SHIFT = 24,
        BGFX_SAMPLER_BORDER_COLOR_MASK  = 0xF000000,
        BGFX_SAMPLER_RESERVED_SHIFT     = 28,
        BGFX_SAMPLER_RESERVED_MASK      = 0xF0000000,
        BGFX_SAMPLER_SAMPLER_BITS_MASK  = (0
        | BGFX_SAMPLER_U_MASK
        | BGFX_SAMPLER_V_MASK
        | BGFX_SAMPLER_W_MASK
        | BGFX_SAMPLER_MIN_MASK
        | BGFX_SAMPLER_MAG_MASK
        | BGFX_SAMPLER_MIP_MASK
        | BGFX_SAMPLER_COMPARE_MASK)
        ;

    public static final int
        BGFX_RESET_NONE                   = 0x0,
        BGFX_RESET_FULLSCREEN             = 0x1,
        BGFX_RESET_FULLSCREEN_SHIFT       = 0,
        BGFX_RESET_FULLSCREEN_MASK        = 0x1,
        BGFX_RESET_MSAA_X2                = 0x10,
        BGFX_RESET_MSAA_X4                = 0x20,
        BGFX_RESET_MSAA_X8                = 0x30,
        BGFX_RESET_MSAA_X16               = 0x40,
        BGFX_RESET_MSAA_SHIFT             = 4,
        BGFX_RESET_MSAA_MASK              = 0x70,
        BGFX_RESET_VSYNC                  = 0x80,
        BGFX_RESET_MAXANISOTROPY          = 0x100,
        BGFX_RESET_CAPTURE                = 0x200,
        BGFX_RESET_LOW_LATENCY_ON         = 0x400,
        BGFX_RESET_LOW_LATENCY_BOOST      = 0x800,
        BGFX_RESET_LOW_LATENCY_SHIFT      = 10,
        BGFX_RESET_LOW_LATENCY_MASK       = 0xC00,
        BGFX_RESET_FLUSH_AFTER_RENDER     = 0x2000,
        BGFX_RESET_FLIP_AFTER_RENDER      = 0x4000,
        BGFX_RESET_SRGB_BACKBUFFER        = 0x8000,
        BGFX_RESET_HDR10                  = 0x10000,
        BGFX_RESET_HIDPI                  = 0x20000,
        BGFX_RESET_SUSPEND                = 0x80000,
        BGFX_RESET_TRANSPARENT_BACKBUFFER = 0x100000;

    public static final int
        BGFX_RESET_RESERVED_SHIFT = 31,
        BGFX_RESET_RESERVED_MASK  = 0x80000000;

    public static final int
        BGFX_SWAP_CHAIN_NONE                   = 0x0,
        BGFX_SWAP_CHAIN_FULLSCREEN             = 0x1,
        BGFX_SWAP_CHAIN_FULLSCREEN_SHIFT       = 0,
        BGFX_SWAP_CHAIN_FULLSCREEN_MASK        = 0x1,
        BGFX_SWAP_CHAIN_MSAA_X2                = 0x10,
        BGFX_SWAP_CHAIN_MSAA_X4                = 0x20,
        BGFX_SWAP_CHAIN_MSAA_X8                = 0x30,
        BGFX_SWAP_CHAIN_MSAA_X16               = 0x40,
        BGFX_SWAP_CHAIN_MSAA_SHIFT             = 4,
        BGFX_SWAP_CHAIN_MSAA_MASK              = 0x70,
        BGFX_SWAP_CHAIN_SRGB_BACKBUFFER        = 0x8000,
        BGFX_SWAP_CHAIN_HDR10                  = 0x10000,
        BGFX_SWAP_CHAIN_HIDPI                  = 0x20000,
        BGFX_SWAP_CHAIN_TRANSPARENT_BACKBUFFER = 0x100000;

    public static final long
        BGFX_CAPS_BLEND_INDEPENDENT       = 0x1L,
        BGFX_CAPS_COMPUTE                 = 0x2L,
        BGFX_CAPS_CONSERVATIVE_RASTER     = 0x4L,
        BGFX_CAPS_DRAW_INDIRECT           = 0x8L,
        BGFX_CAPS_DRAW_INDIRECT_COUNT     = 0x10L,
        BGFX_CAPS_FRAGMENT_ORDERING       = 0x20L,
        BGFX_CAPS_GRAPHICS_DEBUGGER       = 0x40L,
        BGFX_CAPS_HDR10                   = 0x80L,
        BGFX_CAPS_IMAGE_RW                = 0x100L,
        BGFX_CAPS_INDEX32                 = 0x200L,
        BGFX_CAPS_LOW_LATENCY             = 0x400L,
        BGFX_CAPS_PRIMITIVE_ID            = 0x800L,
        BGFX_CAPS_RENDERER_MULTITHREADED  = 0x1000L,
        BGFX_CAPS_SHADER_F16              = 0x2000L,
        BGFX_CAPS_SWAP_CHAIN              = 0x4000L,
        BGFX_CAPS_TEXTURE_ALIASING        = 0x8000L,
        BGFX_CAPS_TEXTURE_CUBE_ARRAY      = 0x10000L,
        BGFX_CAPS_TEXTURE_DIRECT_ACCESS   = 0x20000L,
        BGFX_CAPS_TEXTURE_EXTERNAL        = 0x40000L,
        BGFX_CAPS_TEXTURE_EXTERNAL_SHARED = 0x80000L,
        BGFX_CAPS_TRANSPARENT_BACKBUFFER  = 0x100000L,
        BGFX_CAPS_VARIABLE_RATE_SHADING   = 0x200000L,
        BGFX_CAPS_VERTEX_ATTRIB_UINT10    = 0x400000L,
        BGFX_CAPS_VIDEO_DECODE            = 0x800000L,
        BGFX_CAPS_VIEWPORT_LAYER_ARRAY    = 0x1000000L;

    public static final int
        BGFX_CAPS_FORMAT_TEXTURE_NONE                 = 0x0,
        BGFX_CAPS_FORMAT_TEXTURE_2D                   = 0x1,
        BGFX_CAPS_FORMAT_TEXTURE_2D_SRGB              = 0x2,
        BGFX_CAPS_FORMAT_TEXTURE_2D_EMULATED          = 0x4,
        BGFX_CAPS_FORMAT_TEXTURE_3D                   = 0x8,
        BGFX_CAPS_FORMAT_TEXTURE_3D_SRGB              = 0x10,
        BGFX_CAPS_FORMAT_TEXTURE_3D_EMULATED          = 0x20,
        BGFX_CAPS_FORMAT_TEXTURE_CUBE                 = 0x40,
        BGFX_CAPS_FORMAT_TEXTURE_CUBE_SRGB            = 0x80,
        BGFX_CAPS_FORMAT_TEXTURE_CUBE_EMULATED        = 0x100,
        BGFX_CAPS_FORMAT_TEXTURE_VERTEX               = 0x200,
        BGFX_CAPS_FORMAT_TEXTURE_IMAGE_READ           = 0x400,
        BGFX_CAPS_FORMAT_TEXTURE_IMAGE_WRITE          = 0x800,
        BGFX_CAPS_FORMAT_TEXTURE_FRAMEBUFFER          = 0x1000,
        BGFX_CAPS_FORMAT_TEXTURE_MSAA                 = 0x2000,
        BGFX_CAPS_FORMAT_TEXTURE_MIP_AUTOGEN          = 0x4000,
        BGFX_CAPS_FORMAT_TEXTURE_BACKBUFFER           = 0x8000,
        BGFX_CAPS_FORMAT_TEXTURE_VIDEO_DECODE_DST     = 0x10000,
        BGFX_CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA_X2  = 0x20000,
        BGFX_CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA_X4  = 0x40000,
        BGFX_CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA_X8  = 0x80000,
        BGFX_CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA_X16 = 0x100000,
        BGFX_CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA     = (0
        | BGFX_CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA_X2
        | BGFX_CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA_X4
        | BGFX_CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA_X8
        | BGFX_CAPS_FORMAT_TEXTURE_FRAMEBUFFER_MSAA_X16)
        ;

    public static final int
        BGFX_CAPS_VIDEO_CODEC_NONE       = 0x0,
        BGFX_CAPS_VIDEO_CODEC_BIT_8      = 0x1,
        BGFX_CAPS_VIDEO_CODEC_BIT_10     = 0x2,
        BGFX_CAPS_VIDEO_CODEC_BIT_12     = 0x4,
        BGFX_CAPS_VIDEO_CODEC_CHROMA_420 = 0x8,
        BGFX_CAPS_VIDEO_CODEC_CHROMA_422 = 0x10,
        BGFX_CAPS_VIDEO_CODEC_CHROMA_444 = 0x20;

    public static final byte
        BGFX_VIDEO_DECODER_INIT_NONE   = 0x0,
        BGFX_VIDEO_DECODER_INIT_RETAIN = 0x1;

    public static final byte
        BGFX_VIDEO_DECODE_FRAME_NONE    = 0x0,
        BGFX_VIDEO_DECODE_FRAME_SET     = 0x1,
        BGFX_VIDEO_DECODE_FRAME_NO_BLIT = 0x2,
        BGFX_VIDEO_DECODE_FRAME_FINAL   = 0x4,
        BGFX_VIDEO_DECODE_FRAME_LOOP    = 0x8;

    public static final byte
        BGFX_ATTACHMENT_NONE              = 0x0,
        BGFX_ATTACHMENT_AUTO_GEN_MIPS     = 0x1,
        BGFX_ATTACHMENT_READ_ONLY_DEPTH   = 0x2,
        BGFX_ATTACHMENT_READ_ONLY_STENCIL = 0x4,
        BGFX_ATTACHMENT_SRGB              = 0x8;

    public static final short
        BGFX_PCI_ID_NONE                = 0x0,
        BGFX_PCI_ID_SOFTWARE_RASTERIZER = 0x1,
        BGFX_PCI_ID_AMD                 = 0x1002,
        BGFX_PCI_ID_APPLE               = 0x106B,
        BGFX_PCI_ID_ARM                 = 0x13B5,
        BGFX_PCI_ID_GOOGLE              = 0x1AE0,
        BGFX_PCI_ID_IMAGINATION         = 0x1010,
        BGFX_PCI_ID_INTEL               = (short)0x8086,
        BGFX_PCI_ID_MICROSOFT           = 0x1414,
        BGFX_PCI_ID_NVIDIA              = 0x10DE,
        BGFX_PCI_ID_QUALCOMM            = 0x5143;

    public static final byte
        BGFX_CUBE_MAP_POSITIVE_X = 0x0,
        BGFX_CUBE_MAP_NEGATIVE_X = 0x1,
        BGFX_CUBE_MAP_POSITIVE_Y = 0x2,
        BGFX_CUBE_MAP_NEGATIVE_Y = 0x3,
        BGFX_CUBE_MAP_POSITIVE_Z = 0x4,
        BGFX_CUBE_MAP_NEGATIVE_Z = 0x5;

    public static final byte
        BGFX_FRAME_NONE          = 0x0,
        BGFX_FRAME_DEBUG_CAPTURE = 0x1,
        BGFX_FRAME_DISCARD       = 0x2,
        BGFX_FRAME_FLUSH         = 0x4;

    public static final int
        BGFX_FATAL_DEBUG_CHECK              = 0,
        BGFX_FATAL_INVALID_SHADER           = 1,
        BGFX_FATAL_UNABLE_TO_INITIALIZE     = 2,
        BGFX_FATAL_UNABLE_TO_CREATE_TEXTURE = 3,
        BGFX_FATAL_DEVICE_LOST              = 4,
        BGFX_FATAL_COUNT                    = 5;

    public static final int
        BGFX_RENDERER_TYPE_NOOP       = 0,
        BGFX_RENDERER_TYPE_AGC        = 1,
        BGFX_RENDERER_TYPE_DIRECT3D11 = 2,
        BGFX_RENDERER_TYPE_DIRECT3D12 = 3,
        BGFX_RENDERER_TYPE_GNM        = 4,
        BGFX_RENDERER_TYPE_METAL      = 5,
        BGFX_RENDERER_TYPE_NVN        = 6,
        BGFX_RENDERER_TYPE_OPENGLES   = 7,
        BGFX_RENDERER_TYPE_OPENGL     = 8,
        BGFX_RENDERER_TYPE_VULKAN     = 9,
        BGFX_RENDERER_TYPE_WEBGPU     = 10,
        BGFX_RENDERER_TYPE_COUNT      = 11;

    public static final int
        BGFX_ACCESS_READ      = 0,
        BGFX_ACCESS_WRITE     = 1,
        BGFX_ACCESS_READWRITE = 2,
        BGFX_ACCESS_COUNT     = 3;

    public static final int
        BGFX_ATTRIB_POSITION   = 0,
        BGFX_ATTRIB_NORMAL     = 1,
        BGFX_ATTRIB_TANGENT    = 2,
        BGFX_ATTRIB_BITANGENT  = 3,
        BGFX_ATTRIB_COLOR0     = 4,
        BGFX_ATTRIB_COLOR1     = 5,
        BGFX_ATTRIB_COLOR2     = 6,
        BGFX_ATTRIB_COLOR3     = 7,
        BGFX_ATTRIB_INDICES    = 8,
        BGFX_ATTRIB_WEIGHT     = 9,
        BGFX_ATTRIB_TEXCOORD0  = 10,
        BGFX_ATTRIB_TEXCOORD1  = 11,
        BGFX_ATTRIB_TEXCOORD2  = 12,
        BGFX_ATTRIB_TEXCOORD3  = 13,
        BGFX_ATTRIB_TEXCOORD4  = 14,
        BGFX_ATTRIB_TEXCOORD5  = 15,
        BGFX_ATTRIB_TEXCOORD6  = 16,
        BGFX_ATTRIB_TEXCOORD7  = 17,
        BGFX_ATTRIB_TEXCOORD8  = 18,
        BGFX_ATTRIB_TEXCOORD9  = 19,
        BGFX_ATTRIB_TEXCOORD10 = 20,
        BGFX_ATTRIB_TEXCOORD11 = 21,
        BGFX_ATTRIB_TEXCOORD12 = 22,
        BGFX_ATTRIB_TEXCOORD13 = 23,
        BGFX_ATTRIB_TEXCOORD14 = 24,
        BGFX_ATTRIB_TEXCOORD15 = 25,
        BGFX_ATTRIB_COUNT      = 26;

    public static final int
        BGFX_ATTRIB_TYPE_INT8   = 0,
        BGFX_ATTRIB_TYPE_UINT8  = 1,
        BGFX_ATTRIB_TYPE_UINT10 = 2,
        BGFX_ATTRIB_TYPE_INT16  = 3,
        BGFX_ATTRIB_TYPE_UINT16 = 4,
        BGFX_ATTRIB_TYPE_HALF   = 5,
        BGFX_ATTRIB_TYPE_FLOAT  = 6,
        BGFX_ATTRIB_TYPE_INT32  = 7,
        BGFX_ATTRIB_TYPE_UINT32 = 8,
        BGFX_ATTRIB_TYPE_COUNT  = 9;

    public static final int
        BGFX_TEXTURE_FORMAT_BC1           = 0,
        BGFX_TEXTURE_FORMAT_BC2           = 1,
        BGFX_TEXTURE_FORMAT_BC3           = 2,
        BGFX_TEXTURE_FORMAT_BC4           = 3,
        BGFX_TEXTURE_FORMAT_BC4S          = 4,
        BGFX_TEXTURE_FORMAT_BC5           = 5,
        BGFX_TEXTURE_FORMAT_BC5S          = 6,
        BGFX_TEXTURE_FORMAT_BC6H          = 7,
        BGFX_TEXTURE_FORMAT_BC6HU         = 8,
        BGFX_TEXTURE_FORMAT_BC7           = 9,
        BGFX_TEXTURE_FORMAT_ETC1          = 10,
        BGFX_TEXTURE_FORMAT_ETC2          = 11,
        BGFX_TEXTURE_FORMAT_ETC2A         = 12,
        BGFX_TEXTURE_FORMAT_ETC2A1        = 13,
        BGFX_TEXTURE_FORMAT_EACR11        = 14,
        BGFX_TEXTURE_FORMAT_EACR11S       = 15,
        BGFX_TEXTURE_FORMAT_EACRG11       = 16,
        BGFX_TEXTURE_FORMAT_EACRG11S      = 17,
        BGFX_TEXTURE_FORMAT_PTC12         = 18,
        BGFX_TEXTURE_FORMAT_PTC14         = 19,
        BGFX_TEXTURE_FORMAT_PTC12A        = 20,
        BGFX_TEXTURE_FORMAT_PTC14A        = 21,
        BGFX_TEXTURE_FORMAT_PTC22         = 22,
        BGFX_TEXTURE_FORMAT_PTC24         = 23,
        BGFX_TEXTURE_FORMAT_ATC           = 24,
        BGFX_TEXTURE_FORMAT_ATCE          = 25,
        BGFX_TEXTURE_FORMAT_ATCI          = 26,
        BGFX_TEXTURE_FORMAT_ASTC4x4       = 27,
        BGFX_TEXTURE_FORMAT_ASTC5X4       = 28,
        BGFX_TEXTURE_FORMAT_ASTC5x5       = 29,
        BGFX_TEXTURE_FORMAT_ASTC6X5       = 30,
        BGFX_TEXTURE_FORMAT_ASTC6x6       = 31,
        BGFX_TEXTURE_FORMAT_ASTC8x5       = 32,
        BGFX_TEXTURE_FORMAT_ASTC8x6       = 33,
        BGFX_TEXTURE_FORMAT_ASTC8X8       = 34,
        BGFX_TEXTURE_FORMAT_ASTC10x5      = 35,
        BGFX_TEXTURE_FORMAT_ASTC10X6      = 36,
        BGFX_TEXTURE_FORMAT_ASTC10X8      = 37,
        BGFX_TEXTURE_FORMAT_ASTC10X10     = 38,
        BGFX_TEXTURE_FORMAT_ASTC12X10     = 39,
        BGFX_TEXTURE_FORMAT_ASTC12X12     = 40,
        BGFX_TEXTURE_FORMAT_UNKNOWN       = 41,
        BGFX_TEXTURE_FORMAT_R1            = 42,
        BGFX_TEXTURE_FORMAT_A8            = 43,
        BGFX_TEXTURE_FORMAT_R8            = 44,
        BGFX_TEXTURE_FORMAT_R8I           = 45,
        BGFX_TEXTURE_FORMAT_R8U           = 46,
        BGFX_TEXTURE_FORMAT_R8S           = 47,
        BGFX_TEXTURE_FORMAT_R16           = 48,
        BGFX_TEXTURE_FORMAT_R16I          = 49,
        BGFX_TEXTURE_FORMAT_R16U          = 50,
        BGFX_TEXTURE_FORMAT_R16F          = 51,
        BGFX_TEXTURE_FORMAT_R16S          = 52,
        BGFX_TEXTURE_FORMAT_R32I          = 53,
        BGFX_TEXTURE_FORMAT_R32U          = 54,
        BGFX_TEXTURE_FORMAT_R32F          = 55,
        BGFX_TEXTURE_FORMAT_RG8           = 56,
        BGFX_TEXTURE_FORMAT_RG8I          = 57,
        BGFX_TEXTURE_FORMAT_RG8U          = 58,
        BGFX_TEXTURE_FORMAT_RG8S          = 59,
        BGFX_TEXTURE_FORMAT_RG16          = 60,
        BGFX_TEXTURE_FORMAT_RG16I         = 61,
        BGFX_TEXTURE_FORMAT_RG16U         = 62,
        BGFX_TEXTURE_FORMAT_RG16F         = 63,
        BGFX_TEXTURE_FORMAT_RG16S         = 64,
        BGFX_TEXTURE_FORMAT_RG32I         = 65,
        BGFX_TEXTURE_FORMAT_RG32U         = 66,
        BGFX_TEXTURE_FORMAT_RG32F         = 67,
        BGFX_TEXTURE_FORMAT_RGB8          = 68,
        BGFX_TEXTURE_FORMAT_RGB8I         = 69,
        BGFX_TEXTURE_FORMAT_RGB8U         = 70,
        BGFX_TEXTURE_FORMAT_RGB8S         = 71,
        BGFX_TEXTURE_FORMAT_RGB9E5F       = 72,
        BGFX_TEXTURE_FORMAT_BGRA8         = 73,
        BGFX_TEXTURE_FORMAT_RGBA8         = 74,
        BGFX_TEXTURE_FORMAT_RGBA8I        = 75,
        BGFX_TEXTURE_FORMAT_RGBA8U        = 76,
        BGFX_TEXTURE_FORMAT_RGBA8S        = 77,
        BGFX_TEXTURE_FORMAT_RGBA16        = 78,
        BGFX_TEXTURE_FORMAT_RGBA16I       = 79,
        BGFX_TEXTURE_FORMAT_RGBA16U       = 80,
        BGFX_TEXTURE_FORMAT_RGBA16F       = 81,
        BGFX_TEXTURE_FORMAT_RGBA16S       = 82,
        BGFX_TEXTURE_FORMAT_RGBA32I       = 83,
        BGFX_TEXTURE_FORMAT_RGBA32U       = 84,
        BGFX_TEXTURE_FORMAT_RGBA32F       = 85,
        BGFX_TEXTURE_FORMAT_B5G6R5        = 86,
        BGFX_TEXTURE_FORMAT_R5G6B5        = 87,
        BGFX_TEXTURE_FORMAT_BGRA4         = 88,
        BGFX_TEXTURE_FORMAT_RGBA4         = 89,
        BGFX_TEXTURE_FORMAT_BGR5A1        = 90,
        BGFX_TEXTURE_FORMAT_RGB5A1        = 91,
        BGFX_TEXTURE_FORMAT_RGB10A2       = 92,
        BGFX_TEXTURE_FORMAT_RGB10A2U      = 93,
        BGFX_TEXTURE_FORMAT_RG11B10F      = 94,
        BGFX_TEXTURE_FORMAT_UNKNOWN_DEPTH = 95,
        BGFX_TEXTURE_FORMAT_D16           = 96,
        BGFX_TEXTURE_FORMAT_D24           = 97,
        BGFX_TEXTURE_FORMAT_D24S8         = 98,
        BGFX_TEXTURE_FORMAT_D32           = 99,
        BGFX_TEXTURE_FORMAT_D16F          = 100,
        BGFX_TEXTURE_FORMAT_D24F          = 101,
        BGFX_TEXTURE_FORMAT_D32F          = 102,
        BGFX_TEXTURE_FORMAT_D32FS8        = 103,
        BGFX_TEXTURE_FORMAT_D0S8          = 104,
        BGFX_TEXTURE_FORMAT_COUNT         = 105;

    public static final int
        BGFX_UNIFORM_TYPE_SAMPLER = 0,
        BGFX_UNIFORM_TYPE_END     = 1,
        BGFX_UNIFORM_TYPE_VEC4    = 2,
        BGFX_UNIFORM_TYPE_MAT3    = 3,
        BGFX_UNIFORM_TYPE_MAT4    = 4,
        BGFX_UNIFORM_TYPE_COUNT   = 5;

    public static final int
        BGFX_UNIFORM_FREQ_DRAW  = 0,
        BGFX_UNIFORM_FREQ_VIEW  = 1,
        BGFX_UNIFORM_FREQ_FRAME = 2,
        BGFX_UNIFORM_FREQ_COUNT = 3;

    public static final int
        BGFX_COLOR_SPACE_SRGB      = 0,
        BGFX_COLOR_SPACE_DISPLAYP3 = 1,
        BGFX_COLOR_SPACE_SCRGB     = 2,
        BGFX_COLOR_SPACE_BT2100PQ  = 3,
        BGFX_COLOR_SPACE_BT2100HLG = 4,
        BGFX_COLOR_SPACE_COUNT     = 5;

    public static final int
        BGFX_BACKBUFFER_RATIO_EQUAL     = 0,
        BGFX_BACKBUFFER_RATIO_HALF      = 1,
        BGFX_BACKBUFFER_RATIO_QUARTER   = 2,
        BGFX_BACKBUFFER_RATIO_EIGHTH    = 3,
        BGFX_BACKBUFFER_RATIO_SIXTEENTH = 4,
        BGFX_BACKBUFFER_RATIO_DOUBLE    = 5,
        BGFX_BACKBUFFER_RATIO_COUNT     = 6;

    public static final int
        BGFX_OCCLUSION_QUERY_RESULT_INVISIBLE = 0,
        BGFX_OCCLUSION_QUERY_RESULT_VISIBLE   = 1,
        BGFX_OCCLUSION_QUERY_RESULT_NORESULT  = 2,
        BGFX_OCCLUSION_QUERY_RESULT_COUNT     = 3;

    public static final int
        BGFX_VIDEO_CODEC_H264  = 0,
        BGFX_VIDEO_CODEC_H265  = 1,
        BGFX_VIDEO_CODEC_AV1   = 2,
        BGFX_VIDEO_CODEC_VP9   = 3,
        BGFX_VIDEO_CODEC_COUNT = 4;

    public static final int
        BGFX_TOPOLOGY_TRI_LIST   = 0,
        BGFX_TOPOLOGY_TRI_STRIP  = 1,
        BGFX_TOPOLOGY_LINE_LIST  = 2,
        BGFX_TOPOLOGY_LINE_STRIP = 3,
        BGFX_TOPOLOGY_POINT_LIST = 4,
        BGFX_TOPOLOGY_COUNT      = 5;

    public static final int
        BGFX_TOPOLOGY_CONVERT_TRI_LIST_FLIP_WINDING   = 0,
        BGFX_TOPOLOGY_CONVERT_TRI_STRIP_FLIP_WINDING  = 1,
        BGFX_TOPOLOGY_CONVERT_TRI_LIST_TO_LINE_LIST   = 2,
        BGFX_TOPOLOGY_CONVERT_TRI_STRIP_TO_TRI_LIST   = 3,
        BGFX_TOPOLOGY_CONVERT_LINE_STRIP_TO_LINE_LIST = 4,
        BGFX_TOPOLOGY_CONVERT_COUNT                   = 5;

    public static final int
        BGFX_TOPOLOGY_SORT_DIRECTION_FRONT_TO_BACK_MIN = 0,
        BGFX_TOPOLOGY_SORT_DIRECTION_FRONT_TO_BACK_AVG = 1,
        BGFX_TOPOLOGY_SORT_DIRECTION_FRONT_TO_BACK_MAX = 2,
        BGFX_TOPOLOGY_SORT_DIRECTION_BACK_TO_FRONT_MIN = 3,
        BGFX_TOPOLOGY_SORT_DIRECTION_BACK_TO_FRONT_AVG = 4,
        BGFX_TOPOLOGY_SORT_DIRECTION_BACK_TO_FRONT_MAX = 5,
        BGFX_TOPOLOGY_SORT_DISTANCE_FRONT_TO_BACK_MIN  = 6,
        BGFX_TOPOLOGY_SORT_DISTANCE_FRONT_TO_BACK_AVG  = 7,
        BGFX_TOPOLOGY_SORT_DISTANCE_FRONT_TO_BACK_MAX  = 8,
        BGFX_TOPOLOGY_SORT_DISTANCE_BACK_TO_FRONT_MIN  = 9,
        BGFX_TOPOLOGY_SORT_DISTANCE_BACK_TO_FRONT_AVG  = 10,
        BGFX_TOPOLOGY_SORT_DISTANCE_BACK_TO_FRONT_MAX  = 11,
        BGFX_TOPOLOGY_SORT_COUNT                       = 12;

    public static final int
        BGFX_VIEW_MODE_DEFAULT          = 0,
        BGFX_VIEW_MODE_SEQUENTIAL       = 1,
        BGFX_VIEW_MODE_DEPTH_ASCENDING  = 2,
        BGFX_VIEW_MODE_DEPTH_DESCENDING = 3,
        BGFX_VIEW_MODE_COUNT            = 4;

    public static final int
        BGFX_VIEW_STATS_TYPE_BLIT    = 0,
        BGFX_VIEW_STATS_TYPE_COMPUTE = 1,
        BGFX_VIEW_STATS_TYPE_DRAW    = 2,
        BGFX_VIEW_STATS_TYPE_COUNT   = 3;

    public static final int
        BGFX_MEMORY_TYPE_TEXTURE       = 0,
        BGFX_MEMORY_TYPE_RENDERTARGET  = 1,
        BGFX_MEMORY_TYPE_BUFFER        = 2,
        BGFX_MEMORY_TYPE_UNIFORMBUFFER = 3,
        BGFX_MEMORY_TYPE_STAGING       = 4,
        BGFX_MEMORY_TYPE_SWAPCHAIN     = 5,
        BGFX_MEMORY_TYPE_INTERNAL      = 6,
        BGFX_MEMORY_TYPE_COUNT         = 7;

    public static final int
        BGFX_SHADING_RATE_RATE_1X_1 = 0,
        BGFX_SHADING_RATE_RATE_1X_2 = 1,
        BGFX_SHADING_RATE_RATE_2X_1 = 2,
        BGFX_SHADING_RATE_RATE_2X_2 = 3,
        BGFX_SHADING_RATE_RATE_2X_4 = 4,
        BGFX_SHADING_RATE_RATE_4X_2 = 5,
        BGFX_SHADING_RATE_RATE_4X_4 = 6,
        BGFX_SHADING_RATE_COUNT     = 7;

    public static final int
        BGFX_NATIVE_WINDOW_HANDLE_TYPE_DEFAULT = 0,
        BGFX_NATIVE_WINDOW_HANDLE_TYPE_WAYLAND = 1,
        BGFX_NATIVE_WINDOW_HANDLE_TYPE_COUNT   = 2;

    public static final int
        BGFX_BUFFER_HANDLE_TYPE_DYNAMIC_INDEX_BUFFER  = 0,
        BGFX_BUFFER_HANDLE_TYPE_DYNAMIC_VERTEX_BUFFER = 1,
        BGFX_BUFFER_HANDLE_TYPE_INDEX_BUFFER          = 2,
        BGFX_BUFFER_HANDLE_TYPE_INDIRECT_BUFFER       = 3,
        BGFX_BUFFER_HANDLE_TYPE_VERTEX_BUFFER         = 4,
        BGFX_BUFFER_HANDLE_TYPE_COUNT                 = 5;

    public static final long
        BGFX_STATE_BLEND_ADD         = BGFX_STATE_BLEND_FUNC(BGFX_STATE_BLEND_ONE, BGFX_STATE_BLEND_ONE),
        BGFX_STATE_BLEND_ALPHA       = BGFX_STATE_BLEND_FUNC(BGFX_STATE_BLEND_SRC_ALPHA, BGFX_STATE_BLEND_INV_SRC_ALPHA),
        BGFX_STATE_BLEND_DARKEN      = BGFX_STATE_BLEND_FUNC(BGFX_STATE_BLEND_ONE, BGFX_STATE_BLEND_ONE) | BGFX_STATE_BLEND_EQUATION(BGFX_STATE_BLEND_EQUATION_MIN),
        BGFX_STATE_BLEND_LIGHTEN     = BGFX_STATE_BLEND_FUNC(BGFX_STATE_BLEND_ONE, BGFX_STATE_BLEND_ONE) | BGFX_STATE_BLEND_EQUATION(BGFX_STATE_BLEND_EQUATION_MAX),
        BGFX_STATE_BLEND_MULTIPLY    = BGFX_STATE_BLEND_FUNC(BGFX_STATE_BLEND_DST_COLOR, BGFX_STATE_BLEND_ZERO),
        BGFX_STATE_BLEND_NORMAL      = BGFX_STATE_BLEND_FUNC(BGFX_STATE_BLEND_ONE, BGFX_STATE_BLEND_INV_SRC_ALPHA),
        BGFX_STATE_BLEND_SCREEN      = BGFX_STATE_BLEND_FUNC(BGFX_STATE_BLEND_ONE, BGFX_STATE_BLEND_INV_SRC_COLOR),
        BGFX_STATE_BLEND_LINEAR_BURN = BGFX_STATE_BLEND_FUNC(BGFX_STATE_BLEND_DST_COLOR, BGFX_STATE_BLEND_INV_DST_COLOR) | BGFX_STATE_BLEND_EQUATION(BGFX_STATE_BLEND_EQUATION_SUB);

    protected BGFX() {
        throw new UnsupportedOperationException();
    }

    // --- [ bgfx_job_fn ] ---

    /** {@code void bgfx_job_fn(uint32_t _begin, uint32_t _end, void * _userData, void * __functionAddress)} */
    public static void nbgfx_job_fn(int _begin, int _end, long _userData, long __functionAddress) {
        $.job_fn(MemorySegment.ofAddress(__functionAddress), _begin, _end, _userData);
    }

    /** {@code void bgfx_job_fn(uint32_t _begin, uint32_t _end, void * _userData, void * __functionAddress)} */
    public static void bgfx_job_fn(@NativeType("uint32_t") int _begin, @NativeType("uint32_t") int _end, @NativeType("void *") long _userData, @NativeType("void *") long __functionAddress) {
        nbgfx_job_fn(_begin, _end, _userData, __functionAddress);
    }

    // --- [ bgfx_texture_region_init ] ---

    /** {@code void bgfx_texture_region_init(bgfx_texture_region_t * _this, bgfx_texture_handle_t _handle, uint16_t _x, uint16_t _y, uint16_t _width, uint16_t _height)} */
    public static void bgfx_texture_region_init(@NativeType("bgfx_texture_region_t *") BGFXTextureRegion _this, @NativeType("bgfx_texture_handle_t") short _handle, @NativeType("uint16_t") int _x, @NativeType("uint16_t") int _y, @NativeType("uint16_t") int _width, @NativeType("uint16_t") int _height) {
        $.texture_region_init(_this.address(), _handle, (short)_x, (short)_y, (short)_width, (short)_height);
    }

    // --- [ bgfx_buffer_region_init_texture ] ---

    /** {@code void bgfx_buffer_region_init_texture(bgfx_buffer_region_t * _this, bgfx_texture_region_t const * _texture)} */
    public static void bgfx_buffer_region_init_texture(@NativeType("bgfx_buffer_region_t *") BGFXBufferRegion _this, @NativeType("bgfx_texture_region_t const *") BGFXTextureRegion _texture) {
        $.buffer_region_init_texture(_this.address(), _texture.address());
    }

    // --- [ bgfx_buffer_region_init_buffer ] ---

    /** {@code void bgfx_buffer_region_init_buffer(bgfx_buffer_region_t * _this, bgfx_buffer_handle_t _handle, uint32_t _offset, uint32_t _size)} */
    public static void nbgfx_buffer_region_init_buffer(long _this, long _handle, int _offset, int _size) {
        $.buffer_region_init_buffer(_this, BGFXBufferHandle.$.ofAddress(_handle), _offset, _size);
    }

    /** {@code void bgfx_buffer_region_init_buffer(bgfx_buffer_region_t * _this, bgfx_buffer_handle_t _handle, uint32_t _offset, uint32_t _size)} */
    public static void bgfx_buffer_region_init_buffer(@NativeType("bgfx_buffer_region_t *") BGFXBufferRegion _this, @NativeType("bgfx_buffer_handle_t") BGFXBufferHandle _handle, @NativeType("uint32_t") int _offset, @NativeType("uint32_t") int _size) {
        nbgfx_buffer_region_init_buffer(_this.address(), _handle.address(), _offset, _size);
    }

    // --- [ bgfx_attachment_init ] ---

    /** {@code void bgfx_attachment_init(bgfx_attachment_t * _this, bgfx_texture_handle_t _handle, bgfx_access_t _access, uint16_t _layer, uint16_t _numLayers, uint16_t _mip, uint8_t _flags)} */
    public static void bgfx_attachment_init(@NativeType("bgfx_attachment_t *") BGFXAttachment _this, @NativeType("bgfx_texture_handle_t") short _handle, @NativeType("bgfx_access_t") int _access, @NativeType("uint16_t") int _layer, @NativeType("uint16_t") int _numLayers, @NativeType("uint16_t") int _mip, @NativeType("uint8_t") int _flags) {
        $.attachment_init(_this.address(), _handle, _access, (short)_layer, (short)_numLayers, (short)_mip, (byte)_flags);
    }

    // --- [ bgfx_vertex_layout_begin ] ---

    /** {@code bgfx_vertex_layout_t * bgfx_vertex_layout_begin(bgfx_vertex_layout_t * _this, bgfx_renderer_type_t _renderer)} */
    public static @Nullable @NativeType("bgfx_vertex_layout_t *") BGFXVertexLayout bgfx_vertex_layout_begin(@NativeType("bgfx_vertex_layout_t *") BGFXVertexLayout _this, @NativeType("bgfx_renderer_type_t") int _renderer) {
        var __result = $.vertex_layout_begin(_this.address(), _renderer);
        return BGFXVertexLayout.createSafe(__result);
    }

    // --- [ bgfx_vertex_layout_add ] ---

    /** {@code bgfx_vertex_layout_t * bgfx_vertex_layout_add(bgfx_vertex_layout_t * _this, bgfx_attrib_t _attrib, uint8_t _num, bgfx_attrib_type_t _type, bool _normalized, bool _asInt)} */
    public static @Nullable @NativeType("bgfx_vertex_layout_t *") BGFXVertexLayout bgfx_vertex_layout_add(@NativeType("bgfx_vertex_layout_t *") BGFXVertexLayout _this, @NativeType("bgfx_attrib_t") int _attrib, @NativeType("uint8_t") int _num, @NativeType("bgfx_attrib_type_t") int _type, @NativeType("bool") boolean _normalized, @NativeType("bool") boolean _asInt) {
        var __result = $.vertex_layout_add(_this.address(), _attrib, (byte)_num, _type, _normalized, _asInt);
        return BGFXVertexLayout.createSafe(__result);
    }

    // --- [ bgfx_vertex_layout_decode ] ---

    /** {@code void bgfx_vertex_layout_decode(bgfx_vertex_layout_t const * _this, bgfx_attrib_t _attrib, uint8_t * _num, bgfx_attrib_type_t * _type, bool * _normalized, bool * _asInt)} */
    public static void bgfx_vertex_layout_decode(@NativeType("bgfx_vertex_layout_t const *") BGFXVertexLayout _this, @NativeType("bgfx_attrib_t") int _attrib, @NativeType("uint8_t *") ByteBuffer _num, @NativeType("bgfx_attrib_type_t *") IntBuffer _type, @NativeType("bool *") ByteBuffer _normalized, @NativeType("bool *") ByteBuffer _asInt) {
        if (CHECKS) {
            check(_num, 1);
            check(_type, 1);
            check(_normalized, 1);
            check(_asInt, 1);
        }
        $.vertex_layout_decode(_this.address(), _attrib, memAddress(_num), memAddress(_type), memAddress(_normalized), memAddress(_asInt));
    }

    // --- [ bgfx_vertex_layout_has ] ---

    /** {@code bool bgfx_vertex_layout_has(bgfx_vertex_layout_t const * _this, bgfx_attrib_t _attr)} */
    public static @NativeType("bool") boolean bgfx_vertex_layout_has(@NativeType("bgfx_vertex_layout_t const *") BGFXVertexLayout _this, @NativeType("bgfx_attrib_t") int _attr) {
        return $.vertex_layout_has(_this.address(), _attr);
    }

    // --- [ bgfx_vertex_layout_skip ] ---

    /** {@code bgfx_vertex_layout_t * bgfx_vertex_layout_skip(bgfx_vertex_layout_t * _this, uint8_t _num)} */
    public static @Nullable @NativeType("bgfx_vertex_layout_t *") BGFXVertexLayout bgfx_vertex_layout_skip(@NativeType("bgfx_vertex_layout_t *") BGFXVertexLayout _this, @NativeType("uint8_t") int _num) {
        var __result = $.vertex_layout_skip(_this.address(), (byte)_num);
        return BGFXVertexLayout.createSafe(__result);
    }

    // --- [ bgfx_vertex_layout_end ] ---

    /** {@code void bgfx_vertex_layout_end(bgfx_vertex_layout_t * _this)} */
    public static void bgfx_vertex_layout_end(@NativeType("bgfx_vertex_layout_t *") BGFXVertexLayout _this) {
        $.vertex_layout_end(_this.address());
    }

    // --- [ bgfx_vertex_layout_get_offset ] ---

    /** {@code uint16_t bgfx_vertex_layout_get_offset(bgfx_vertex_layout_t const * _this, bgfx_attrib_t _attrib)} */
    public static @NativeType("uint16_t") short bgfx_vertex_layout_get_offset(@NativeType("bgfx_vertex_layout_t const *") BGFXVertexLayout _this, @NativeType("bgfx_attrib_t") int _attrib) {
        return $.vertex_layout_get_offset(_this.address(), _attrib);
    }

    // --- [ bgfx_vertex_layout_get_stride ] ---

    /** {@code uint16_t bgfx_vertex_layout_get_stride(bgfx_vertex_layout_t const * _this)} */
    public static @NativeType("uint16_t") short bgfx_vertex_layout_get_stride(@NativeType("bgfx_vertex_layout_t const *") BGFXVertexLayout _this) {
        return $.vertex_layout_get_stride(_this.address());
    }

    // --- [ bgfx_vertex_layout_get_size ] ---

    /** {@code uint32_t bgfx_vertex_layout_get_size(bgfx_vertex_layout_t const * _this, uint32_t _num)} */
    public static @NativeType("uint32_t") int bgfx_vertex_layout_get_size(@NativeType("bgfx_vertex_layout_t const *") BGFXVertexLayout _this, @NativeType("uint32_t") int _num) {
        return $.vertex_layout_get_size(_this.address(), _num);
    }

    // --- [ bgfx_vertex_pack ] ---

    /** {@code void bgfx_vertex_pack(float const * _input, bool _inputNormalized, bgfx_attrib_t _attr, bgfx_vertex_layout_t const * _layout, void * _data, uint32_t _index)} */
    public static void bgfx_vertex_pack(@NativeType("float const *") FloatBuffer _input, @NativeType("bool") boolean _inputNormalized, @NativeType("bgfx_attrib_t") int _attr, @NativeType("bgfx_vertex_layout_t const *") BGFXVertexLayout _layout, @NativeType("void *") ByteBuffer _data, @NativeType("uint32_t") int _index) {
        if (CHECKS) {
            check(_input, 4);
        }
        $.vertex_pack(memAddress(_input), _inputNormalized, _attr, _layout.address(), memAddress(_data), _index);
    }

    // --- [ bgfx_vertex_unpack ] ---

    /** {@code void bgfx_vertex_unpack(float * _output, bgfx_attrib_t _attr, bgfx_vertex_layout_t const * _layout, void const * _data, uint32_t _index)} */
    public static void bgfx_vertex_unpack(@NativeType("float *") FloatBuffer _output, @NativeType("bgfx_attrib_t") int _attr, @NativeType("bgfx_vertex_layout_t const *") BGFXVertexLayout _layout, @NativeType("void const *") ByteBuffer _data, @NativeType("uint32_t") int _index) {
        if (CHECKS) {
            check(_output, 4);
        }
        $.vertex_unpack(memAddress(_output), _attr, _layout.address(), memAddress(_data), _index);
    }

    // --- [ bgfx_vertex_convert ] ---

    /** {@code void bgfx_vertex_convert(bgfx_vertex_layout_t const * _dstLayout, void * _dstData, bgfx_vertex_layout_t const * _srcLayout, void const * _srcData, uint32_t _num)} */
    public static void bgfx_vertex_convert(@NativeType("bgfx_vertex_layout_t const *") BGFXVertexLayout _dstLayout, @NativeType("void *") ByteBuffer _dstData, @NativeType("bgfx_vertex_layout_t const *") BGFXVertexLayout _srcLayout, @NativeType("void const *") ByteBuffer _srcData, @NativeType("uint32_t") int _num) {
        $.vertex_convert(_dstLayout.address(), memAddress(_dstData), _srcLayout.address(), memAddress(_srcData), _num);
    }

    // --- [ bgfx_topology_convert ] ---

    /** {@code uint32_t bgfx_topology_convert(bgfx_topology_convert_t _conversion, void * _dst, uint32_t _dstSize, void const * _indices, uint32_t _numIndices, bool _index32)} */
    public static @NativeType("uint32_t") int bgfx_topology_convert(@NativeType("bgfx_topology_convert_t") int _conversion, @Nullable @NativeType("void *") ByteBuffer _dst, @NativeType("void const *") ByteBuffer _indices, @NativeType("bool") boolean _index32) {
        return $.topology_convert(_conversion, memAddressSafe(_dst), remainingSafe(_dst), memAddress(_indices), _indices.remaining() >> (_index32 ? 2 : 1), _index32);
    }

    /** {@code uint32_t bgfx_topology_convert(bgfx_topology_convert_t _conversion, void * _dst, uint32_t _dstSize, void const * _indices, uint32_t _numIndices, bool _index32)} */
    public static @NativeType("uint32_t") int bgfx_topology_convert(@NativeType("bgfx_topology_convert_t") int _conversion, @Nullable @NativeType("void *") ShortBuffer _dst, @NativeType("void const *") ShortBuffer _indices, @NativeType("bool") boolean _index32) {
        return $.topology_convert(_conversion, memAddressSafe(_dst), remainingSafe(_dst) << 1, memAddress(_indices), (int)((long)_indices.remaining() << 1 >> (_index32 ? 2 : 1)), _index32);
    }

    /** {@code uint32_t bgfx_topology_convert(bgfx_topology_convert_t _conversion, void * _dst, uint32_t _dstSize, void const * _indices, uint32_t _numIndices, bool _index32)} */
    public static @NativeType("uint32_t") int bgfx_topology_convert(@NativeType("bgfx_topology_convert_t") int _conversion, @Nullable @NativeType("void *") IntBuffer _dst, @NativeType("void const *") IntBuffer _indices, @NativeType("bool") boolean _index32) {
        return $.topology_convert(_conversion, memAddressSafe(_dst), remainingSafe(_dst) << 2, memAddress(_indices), (int)((long)_indices.remaining() << 2 >> (_index32 ? 2 : 1)), _index32);
    }

    // --- [ bgfx_topology_sort_tri_list ] ---

    /** {@code void bgfx_topology_sort_tri_list(bgfx_topology_sort_t _sort, void * _dst, uint32_t _dstSize, float const * _dir, float const * _pos, void const * _vertices, uint32_t _stride, void const * _indices, uint32_t _numIndices, bool _index32)} */
    public static void bgfx_topology_sort_tri_list(@NativeType("bgfx_topology_sort_t") int _sort, @NativeType("void *") ByteBuffer _dst, @NativeType("float const *") FloatBuffer _dir, @NativeType("float const *") FloatBuffer _pos, @NativeType("void const *") ByteBuffer _vertices, @NativeType("uint32_t") int _stride, @NativeType("void const *") ByteBuffer _indices, @NativeType("bool") boolean _index32) {
        if (CHECKS) {
            check(_dir, 3);
            check(_pos, 3);
        }
        $.topology_sort_tri_list(_sort, memAddress(_dst), _dst.remaining(), memAddress(_dir), memAddress(_pos), memAddress(_vertices), _stride, memAddress(_indices), _indices.remaining() >> (_index32 ? 2 : 1), _index32);
    }

    /** {@code void bgfx_topology_sort_tri_list(bgfx_topology_sort_t _sort, void * _dst, uint32_t _dstSize, float const * _dir, float const * _pos, void const * _vertices, uint32_t _stride, void const * _indices, uint32_t _numIndices, bool _index32)} */
    public static void bgfx_topology_sort_tri_list(@NativeType("bgfx_topology_sort_t") int _sort, @NativeType("void *") ShortBuffer _dst, @NativeType("float const *") FloatBuffer _dir, @NativeType("float const *") FloatBuffer _pos, @NativeType("void const *") ByteBuffer _vertices, @NativeType("uint32_t") int _stride, @NativeType("void const *") ShortBuffer _indices, @NativeType("bool") boolean _index32) {
        if (CHECKS) {
            check(_dir, 3);
            check(_pos, 3);
        }
        $.topology_sort_tri_list(_sort, memAddress(_dst), _dst.remaining() << 1, memAddress(_dir), memAddress(_pos), memAddress(_vertices), _stride, memAddress(_indices), (int)((long)_indices.remaining() << 1 >> (_index32 ? 2 : 1)), _index32);
    }

    /** {@code void bgfx_topology_sort_tri_list(bgfx_topology_sort_t _sort, void * _dst, uint32_t _dstSize, float const * _dir, float const * _pos, void const * _vertices, uint32_t _stride, void const * _indices, uint32_t _numIndices, bool _index32)} */
    public static void bgfx_topology_sort_tri_list(@NativeType("bgfx_topology_sort_t") int _sort, @NativeType("void *") IntBuffer _dst, @NativeType("float const *") FloatBuffer _dir, @NativeType("float const *") FloatBuffer _pos, @NativeType("void const *") ByteBuffer _vertices, @NativeType("uint32_t") int _stride, @NativeType("void const *") IntBuffer _indices, @NativeType("bool") boolean _index32) {
        if (CHECKS) {
            check(_dir, 3);
            check(_pos, 3);
        }
        $.topology_sort_tri_list(_sort, memAddress(_dst), _dst.remaining() << 2, memAddress(_dir), memAddress(_pos), memAddress(_vertices), _stride, memAddress(_indices), (int)((long)_indices.remaining() << 2 >> (_index32 ? 2 : 1)), _index32);
    }

    // --- [ bgfx_get_supported_renderers ] ---

    /** {@code uint8_t bgfx_get_supported_renderers(uint8_t _max, bgfx_renderer_type_t * _enum)} */
    public static @NativeType("uint8_t") byte bgfx_get_supported_renderers(@NativeType("bgfx_renderer_type_t *") IntBuffer _enum) {
        return $.get_supported_renderers((byte)_enum.remaining(), memAddress(_enum));
    }

    // --- [ bgfx_get_renderer_name ] ---

    /** {@code char const * bgfx_get_renderer_name(bgfx_renderer_type_t _type)} */
    public static @Nullable @NativeType("char const *") String bgfx_get_renderer_name(@NativeType("bgfx_renderer_type_t") int _type) {
        var __result = $.get_renderer_name(_type);
        return memASCIISafe(__result);
    }

    // --- [ bgfx_init_ctor ] ---

    /** {@code void bgfx_init_ctor(bgfx_init_t * _init)} */
    public static void bgfx_init_ctor(@NativeType("bgfx_init_t *") BGFXInit _init) {
        $.init_ctor(_init.address());
    }

    // --- [ bgfx_init ] ---

    /** {@code bool bgfx_init(bgfx_init_t const * _init)} */
    public static boolean nbgfx_init(long _init) {
        if (CHECKS) {
            BGFXInit.validate(_init);
        }
        return $.init(_init);
    }

    /** {@code bool bgfx_init(bgfx_init_t const * _init)} */
    public static @NativeType("bool") boolean bgfx_init(@NativeType("bgfx_init_t const *") BGFXInit _init) {
        return nbgfx_init(_init.address());
    }

    // --- [ bgfx_shutdown ] ---

    /** {@code void bgfx_shutdown(void)} */
    public static void bgfx_shutdown() {
        $.shutdown();
    }

    // --- [ bgfx_reset ] ---

    /** {@code void bgfx_reset(uint32_t _flags, bgfx_swap_chain_t const * _swapChain)} */
    public static void bgfx_reset(@NativeType("uint32_t") int _flags, @Nullable @NativeType("bgfx_swap_chain_t const *") BGFXSwapChain _swapChain) {
        $.reset(_flags, memAddressSafe(_swapChain));
    }

    // --- [ bgfx_frame ] ---

    /** {@code uint32_t bgfx_frame(uint8_t _flags)} */
    public static @NativeType("uint32_t") int bgfx_frame(@NativeType("uint8_t") int _flags) {
        return $.frame((byte)_flags);
    }

    // --- [ bgfx_get_renderer_type ] ---

    /** {@code bgfx_renderer_type_t bgfx_get_renderer_type(void)} */
    public static @NativeType("bgfx_renderer_type_t") int bgfx_get_renderer_type() {
        return $.get_renderer_type();
    }

    // --- [ bgfx_get_caps ] ---

    /** {@code bgfx_caps_t const * bgfx_get_caps(void)} */
    public static @Nullable @NativeType("bgfx_caps_t const *") BGFXCaps bgfx_get_caps() {
        var __result = $.get_caps();
        return BGFXCaps.createSafe(__result);
    }

    // --- [ bgfx_get_stats ] ---

    /** {@code bgfx_stats_t const * bgfx_get_stats(void)} */
    public static @Nullable @NativeType("bgfx_stats_t const *") BGFXStats bgfx_get_stats() {
        var __result = $.get_stats();
        return BGFXStats.createSafe(__result);
    }

    // --- [ bgfx_alloc ] ---

    /** {@code bgfx_memory_t const * bgfx_alloc(uint32_t _size)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_alloc(@NativeType("uint32_t") int _size) {
        var __result = $.alloc(_size);
        return BGFXMemory.createSafe(__result);
    }

    // --- [ bgfx_copy ] ---

    /** {@code bgfx_memory_t const * bgfx_copy(void const * _data, uint32_t _size)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_copy(@NativeType("void const *") ByteBuffer _data) {
        var __result = $.copy(memAddress(_data), _data.remaining());
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_copy(void const * _data, uint32_t _size)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_copy(@NativeType("void const *") ShortBuffer _data) {
        var __result = $.copy(memAddress(_data), _data.remaining() << 1);
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_copy(void const * _data, uint32_t _size)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_copy(@NativeType("void const *") IntBuffer _data) {
        var __result = $.copy(memAddress(_data), _data.remaining() << 2);
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_copy(void const * _data, uint32_t _size)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_copy(@NativeType("void const *") LongBuffer _data) {
        var __result = $.copy(memAddress(_data), _data.remaining() << 3);
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_copy(void const * _data, uint32_t _size)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_copy(@NativeType("void const *") FloatBuffer _data) {
        var __result = $.copy(memAddress(_data), _data.remaining() << 2);
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_copy(void const * _data, uint32_t _size)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_copy(@NativeType("void const *") DoubleBuffer _data) {
        var __result = $.copy(memAddress(_data), _data.remaining() << 3);
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_copy(void const * _data, uint32_t _size)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_copy(@NativeType("void const *") PointerBuffer _data) {
        var __result = $.copy(memAddress(_data), _data.remaining() << POINTER_SHIFT);
        return BGFXMemory.createSafe(__result);
    }

    // --- [ bgfx_make_ref ] ---

    /** {@code bgfx_memory_t const * bgfx_make_ref(void const * _data, uint32_t _size)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_make_ref(@NativeType("void const *") ByteBuffer _data) {
        var __result = $.make_ref(memAddress(_data), _data.remaining());
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_make_ref(void const * _data, uint32_t _size)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_make_ref(@NativeType("void const *") ShortBuffer _data) {
        var __result = $.make_ref(memAddress(_data), _data.remaining() << 1);
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_make_ref(void const * _data, uint32_t _size)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_make_ref(@NativeType("void const *") IntBuffer _data) {
        var __result = $.make_ref(memAddress(_data), _data.remaining() << 2);
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_make_ref(void const * _data, uint32_t _size)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_make_ref(@NativeType("void const *") LongBuffer _data) {
        var __result = $.make_ref(memAddress(_data), _data.remaining() << 3);
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_make_ref(void const * _data, uint32_t _size)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_make_ref(@NativeType("void const *") FloatBuffer _data) {
        var __result = $.make_ref(memAddress(_data), _data.remaining() << 2);
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_make_ref(void const * _data, uint32_t _size)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_make_ref(@NativeType("void const *") DoubleBuffer _data) {
        var __result = $.make_ref(memAddress(_data), _data.remaining() << 3);
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_make_ref(void const * _data, uint32_t _size)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_make_ref(@NativeType("void const *") PointerBuffer _data) {
        var __result = $.make_ref(memAddress(_data), _data.remaining() << POINTER_SHIFT);
        return BGFXMemory.createSafe(__result);
    }

    // --- [ bgfx_make_ref_release ] ---

    /** {@code bgfx_memory_t const * bgfx_make_ref_release(void const * _data, uint32_t _size, bgfx_release_fn_t _releaseFn, void * _userData)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_make_ref_release(@NativeType("void const *") ByteBuffer _data, @NativeType("bgfx_release_fn_t") BGFXReleaseFunctionCallback _releaseFn, @NativeType("void *") long _userData) {
        var __result = $.make_ref_release(memAddress(_data), _data.remaining(), _releaseFn.address(), _userData);
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_make_ref_release(void const * _data, uint32_t _size, bgfx_release_fn_t _releaseFn, void * _userData)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_make_ref_release(@NativeType("void const *") ShortBuffer _data, @NativeType("bgfx_release_fn_t") BGFXReleaseFunctionCallback _releaseFn, @NativeType("void *") long _userData) {
        var __result = $.make_ref_release(memAddress(_data), _data.remaining() << 1, _releaseFn.address(), _userData);
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_make_ref_release(void const * _data, uint32_t _size, bgfx_release_fn_t _releaseFn, void * _userData)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_make_ref_release(@NativeType("void const *") IntBuffer _data, @NativeType("bgfx_release_fn_t") BGFXReleaseFunctionCallback _releaseFn, @NativeType("void *") long _userData) {
        var __result = $.make_ref_release(memAddress(_data), _data.remaining() << 2, _releaseFn.address(), _userData);
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_make_ref_release(void const * _data, uint32_t _size, bgfx_release_fn_t _releaseFn, void * _userData)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_make_ref_release(@NativeType("void const *") LongBuffer _data, @NativeType("bgfx_release_fn_t") BGFXReleaseFunctionCallback _releaseFn, @NativeType("void *") long _userData) {
        var __result = $.make_ref_release(memAddress(_data), _data.remaining() << 3, _releaseFn.address(), _userData);
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_make_ref_release(void const * _data, uint32_t _size, bgfx_release_fn_t _releaseFn, void * _userData)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_make_ref_release(@NativeType("void const *") FloatBuffer _data, @NativeType("bgfx_release_fn_t") BGFXReleaseFunctionCallback _releaseFn, @NativeType("void *") long _userData) {
        var __result = $.make_ref_release(memAddress(_data), _data.remaining() << 2, _releaseFn.address(), _userData);
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_make_ref_release(void const * _data, uint32_t _size, bgfx_release_fn_t _releaseFn, void * _userData)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_make_ref_release(@NativeType("void const *") DoubleBuffer _data, @NativeType("bgfx_release_fn_t") BGFXReleaseFunctionCallback _releaseFn, @NativeType("void *") long _userData) {
        var __result = $.make_ref_release(memAddress(_data), _data.remaining() << 3, _releaseFn.address(), _userData);
        return BGFXMemory.createSafe(__result);
    }

    /** {@code bgfx_memory_t const * bgfx_make_ref_release(void const * _data, uint32_t _size, bgfx_release_fn_t _releaseFn, void * _userData)} */
    public static @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory bgfx_make_ref_release(@NativeType("void const *") PointerBuffer _data, @NativeType("bgfx_release_fn_t") BGFXReleaseFunctionCallback _releaseFn, @NativeType("void *") long _userData) {
        var __result = $.make_ref_release(memAddress(_data), _data.remaining() << POINTER_SHIFT, _releaseFn.address(), _userData);
        return BGFXMemory.createSafe(__result);
    }

    // --- [ bgfx_set_debug ] ---

    /** {@code void bgfx_set_debug(uint32_t _debug, bgfx_frame_buffer_handle_t _handle, uint8_t _scale)} */
    public static void bgfx_set_debug(@NativeType("uint32_t") int _debug, @NativeType("bgfx_frame_buffer_handle_t") short _handle, @NativeType("uint8_t") int _scale) {
        $.set_debug(_debug, _handle, (byte)_scale);
    }

    // --- [ bgfx_dbg_text_clear ] ---

    /** {@code void bgfx_dbg_text_clear(uint8_t _attr, bool _small)} */
    public static void bgfx_dbg_text_clear(@NativeType("uint8_t") int _attr, @NativeType("bool") boolean _small) {
        $.dbg_text_clear((byte)_attr, _small);
    }

    // --- [ bgfx_dbg_text_printf ] ---

    /** {@code void bgfx_dbg_text_printf(uint16_t _x, uint16_t _y, uint8_t _attr, char const * _format, ...)} */
    @UnboundVariadic
    public static void bgfx_dbg_text_printf(@NativeType("uint16_t") int _x, @NativeType("uint16_t") int _y, @NativeType("uint8_t") int _attr, @NativeType("char const *") ByteBuffer _format) {
        throw new UnsupportedOperationException();
    }

    // --- [ bgfx_dbg_text_image ] ---

    /** {@code void bgfx_dbg_text_image(uint16_t _x, uint16_t _y, uint16_t _width, uint16_t _height, void const * _data, uint16_t _pitch)} */
    public static void bgfx_dbg_text_image(@NativeType("uint16_t") int _x, @NativeType("uint16_t") int _y, @NativeType("uint16_t") int _width, @NativeType("uint16_t") int _height, @NativeType("void const *") ByteBuffer _data, @NativeType("uint16_t") int _pitch) {
        if (CHECKS) {
            check(_data, _height * _pitch);
        }
        $.dbg_text_image((short)_x, (short)_y, (short)_width, (short)_height, memAddress(_data), (short)_pitch);
    }

    // --- [ bgfx_create_index_buffer ] ---

    /** {@code bgfx_index_buffer_handle_t bgfx_create_index_buffer(bgfx_memory_t const * _mem, uint16_t _flags)} */
    public static short nbgfx_create_index_buffer(long _mem, short _flags) {
        if (CHECKS) {
            BGFXMemory.validate(_mem);
        }
        return $.create_index_buffer(_mem, _flags);
    }

    /** {@code bgfx_index_buffer_handle_t bgfx_create_index_buffer(bgfx_memory_t const * _mem, uint16_t _flags)} */
    public static @NativeType("bgfx_index_buffer_handle_t") short bgfx_create_index_buffer(@NativeType("bgfx_memory_t const *") BGFXMemory _mem, @NativeType("uint16_t") int _flags) {
        return nbgfx_create_index_buffer(_mem.address(), (short)_flags);
    }

    // --- [ bgfx_read_buffer ] ---

    /** {@code uint32_t bgfx_read_buffer(bgfx_buffer_region_t const * _src, void * _data)} */
    public static @NativeType("uint32_t") int bgfx_read_buffer(@NativeType("bgfx_buffer_region_t const *") BGFXBufferRegion _src, @NativeType("void *") ByteBuffer _data) {
        return $.read_buffer(_src.address(), memAddress(_data));
    }

    /** {@code uint32_t bgfx_read_buffer(bgfx_buffer_region_t const * _src, void * _data)} */
    public static @NativeType("uint32_t") int bgfx_read_buffer(@NativeType("bgfx_buffer_region_t const *") BGFXBufferRegion _src, @NativeType("void *") ShortBuffer _data) {
        return $.read_buffer(_src.address(), memAddress(_data));
    }

    /** {@code uint32_t bgfx_read_buffer(bgfx_buffer_region_t const * _src, void * _data)} */
    public static @NativeType("uint32_t") int bgfx_read_buffer(@NativeType("bgfx_buffer_region_t const *") BGFXBufferRegion _src, @NativeType("void *") IntBuffer _data) {
        return $.read_buffer(_src.address(), memAddress(_data));
    }

    /** {@code uint32_t bgfx_read_buffer(bgfx_buffer_region_t const * _src, void * _data)} */
    public static @NativeType("uint32_t") int bgfx_read_buffer(@NativeType("bgfx_buffer_region_t const *") BGFXBufferRegion _src, @NativeType("void *") LongBuffer _data) {
        return $.read_buffer(_src.address(), memAddress(_data));
    }

    /** {@code uint32_t bgfx_read_buffer(bgfx_buffer_region_t const * _src, void * _data)} */
    public static @NativeType("uint32_t") int bgfx_read_buffer(@NativeType("bgfx_buffer_region_t const *") BGFXBufferRegion _src, @NativeType("void *") FloatBuffer _data) {
        return $.read_buffer(_src.address(), memAddress(_data));
    }

    /** {@code uint32_t bgfx_read_buffer(bgfx_buffer_region_t const * _src, void * _data)} */
    public static @NativeType("uint32_t") int bgfx_read_buffer(@NativeType("bgfx_buffer_region_t const *") BGFXBufferRegion _src, @NativeType("void *") DoubleBuffer _data) {
        return $.read_buffer(_src.address(), memAddress(_data));
    }

    /** {@code uint32_t bgfx_read_buffer(bgfx_buffer_region_t const * _src, void * _data)} */
    public static @NativeType("uint32_t") int bgfx_read_buffer(@NativeType("bgfx_buffer_region_t const *") BGFXBufferRegion _src, @NativeType("void *") PointerBuffer _data) {
        return $.read_buffer(_src.address(), memAddress(_data));
    }

    // --- [ bgfx_set_index_buffer_name ] ---

    /** {@code void bgfx_set_index_buffer_name(bgfx_index_buffer_handle_t _handle, char const * _name, int32_t _len)} */
    public static void bgfx_set_index_buffer_name(@NativeType("bgfx_index_buffer_handle_t") short _handle, @NativeType("char const *") ByteBuffer _name) {
        $.set_index_buffer_name(_handle, memAddress(_name), _name.remaining());
    }

    /** {@code void bgfx_set_index_buffer_name(bgfx_index_buffer_handle_t _handle, char const * _name, int32_t _len)} */
    public static void bgfx_set_index_buffer_name(@NativeType("bgfx_index_buffer_handle_t") short _handle, @NativeType("char const *") CharSequence _name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var _nameEncodedLength = stack.nASCII(_name, false);
            var _nameEncoded = stack.getPointerAddress();
            $.set_index_buffer_name(_handle, _nameEncoded, _nameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ bgfx_destroy_index_buffer ] ---

    /** {@code void bgfx_destroy_index_buffer(bgfx_index_buffer_handle_t _handle)} */
    public static void bgfx_destroy_index_buffer(@NativeType("bgfx_index_buffer_handle_t") short _handle) {
        $.destroy_index_buffer(_handle);
    }

    // --- [ bgfx_create_vertex_layout ] ---

    /** {@code bgfx_vertex_layout_handle_t bgfx_create_vertex_layout(bgfx_vertex_layout_t const * _layout)} */
    public static @NativeType("bgfx_vertex_layout_handle_t") short bgfx_create_vertex_layout(@NativeType("bgfx_vertex_layout_t const *") BGFXVertexLayout _layout) {
        return $.create_vertex_layout(_layout.address());
    }

    // --- [ bgfx_destroy_vertex_layout ] ---

    /** {@code void bgfx_destroy_vertex_layout(bgfx_vertex_layout_handle_t _handle)} */
    public static void bgfx_destroy_vertex_layout(@NativeType("bgfx_vertex_layout_handle_t") short _handle) {
        $.destroy_vertex_layout(_handle);
    }

    // --- [ bgfx_create_vertex_buffer ] ---

    /** {@code bgfx_vertex_buffer_handle_t bgfx_create_vertex_buffer(bgfx_memory_t const * _mem, bgfx_vertex_layout_t const * _layout, uint16_t _flags)} */
    public static short nbgfx_create_vertex_buffer(long _mem, long _layout, short _flags) {
        if (CHECKS) {
            BGFXMemory.validate(_mem);
        }
        return $.create_vertex_buffer(_mem, _layout, _flags);
    }

    /** {@code bgfx_vertex_buffer_handle_t bgfx_create_vertex_buffer(bgfx_memory_t const * _mem, bgfx_vertex_layout_t const * _layout, uint16_t _flags)} */
    public static @NativeType("bgfx_vertex_buffer_handle_t") short bgfx_create_vertex_buffer(@NativeType("bgfx_memory_t const *") BGFXMemory _mem, @NativeType("bgfx_vertex_layout_t const *") BGFXVertexLayout _layout, @NativeType("uint16_t") int _flags) {
        return nbgfx_create_vertex_buffer(_mem.address(), _layout.address(), (short)_flags);
    }

    // --- [ bgfx_set_vertex_buffer_name ] ---

    /** {@code void bgfx_set_vertex_buffer_name(bgfx_vertex_buffer_handle_t _handle, char const * _name, int32_t _len)} */
    public static void bgfx_set_vertex_buffer_name(@NativeType("bgfx_vertex_buffer_handle_t") short _handle, @NativeType("char const *") ByteBuffer _name) {
        $.set_vertex_buffer_name(_handle, memAddress(_name), _name.remaining());
    }

    /** {@code void bgfx_set_vertex_buffer_name(bgfx_vertex_buffer_handle_t _handle, char const * _name, int32_t _len)} */
    public static void bgfx_set_vertex_buffer_name(@NativeType("bgfx_vertex_buffer_handle_t") short _handle, @NativeType("char const *") CharSequence _name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var _nameEncodedLength = stack.nASCII(_name, false);
            var _nameEncoded = stack.getPointerAddress();
            $.set_vertex_buffer_name(_handle, _nameEncoded, _nameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ bgfx_destroy_vertex_buffer ] ---

    /** {@code void bgfx_destroy_vertex_buffer(bgfx_vertex_buffer_handle_t _handle)} */
    public static void bgfx_destroy_vertex_buffer(@NativeType("bgfx_vertex_buffer_handle_t") short _handle) {
        $.destroy_vertex_buffer(_handle);
    }

    // --- [ bgfx_create_dynamic_index_buffer ] ---

    /** {@code bgfx_dynamic_index_buffer_handle_t bgfx_create_dynamic_index_buffer(uint32_t _num, uint16_t _flags)} */
    public static @NativeType("bgfx_dynamic_index_buffer_handle_t") short bgfx_create_dynamic_index_buffer(@NativeType("uint32_t") int _num, @NativeType("uint16_t") int _flags) {
        return $.create_dynamic_index_buffer(_num, (short)_flags);
    }

    // --- [ bgfx_create_dynamic_index_buffer_mem ] ---

    /** {@code bgfx_dynamic_index_buffer_handle_t bgfx_create_dynamic_index_buffer_mem(bgfx_memory_t const * _mem, uint16_t _flags)} */
    public static short nbgfx_create_dynamic_index_buffer_mem(long _mem, short _flags) {
        if (CHECKS) {
            BGFXMemory.validate(_mem);
        }
        return $.create_dynamic_index_buffer_mem(_mem, _flags);
    }

    /** {@code bgfx_dynamic_index_buffer_handle_t bgfx_create_dynamic_index_buffer_mem(bgfx_memory_t const * _mem, uint16_t _flags)} */
    public static @NativeType("bgfx_dynamic_index_buffer_handle_t") short bgfx_create_dynamic_index_buffer_mem(@NativeType("bgfx_memory_t const *") BGFXMemory _mem, @NativeType("uint16_t") int _flags) {
        return nbgfx_create_dynamic_index_buffer_mem(_mem.address(), (short)_flags);
    }

    // --- [ bgfx_update_dynamic_index_buffer ] ---

    /** {@code void bgfx_update_dynamic_index_buffer(bgfx_dynamic_index_buffer_handle_t _handle, uint32_t _startIndex, bgfx_memory_t const * _mem)} */
    public static void nbgfx_update_dynamic_index_buffer(short _handle, int _startIndex, long _mem) {
        if (CHECKS) {
            BGFXMemory.validate(_mem);
        }
        $.update_dynamic_index_buffer(_handle, _startIndex, _mem);
    }

    /** {@code void bgfx_update_dynamic_index_buffer(bgfx_dynamic_index_buffer_handle_t _handle, uint32_t _startIndex, bgfx_memory_t const * _mem)} */
    public static void bgfx_update_dynamic_index_buffer(@NativeType("bgfx_dynamic_index_buffer_handle_t") short _handle, @NativeType("uint32_t") int _startIndex, @NativeType("bgfx_memory_t const *") BGFXMemory _mem) {
        nbgfx_update_dynamic_index_buffer(_handle, _startIndex, _mem.address());
    }

    // --- [ bgfx_destroy_dynamic_index_buffer ] ---

    /** {@code void bgfx_destroy_dynamic_index_buffer(bgfx_dynamic_index_buffer_handle_t _handle)} */
    public static void bgfx_destroy_dynamic_index_buffer(@NativeType("bgfx_dynamic_index_buffer_handle_t") short _handle) {
        $.destroy_dynamic_index_buffer(_handle);
    }

    // --- [ bgfx_create_dynamic_vertex_buffer ] ---

    /** {@code bgfx_dynamic_vertex_buffer_handle_t bgfx_create_dynamic_vertex_buffer(uint32_t _num, bgfx_vertex_layout_t const * _layout, uint16_t _flags)} */
    public static @NativeType("bgfx_dynamic_vertex_buffer_handle_t") short bgfx_create_dynamic_vertex_buffer(@NativeType("uint32_t") int _num, @NativeType("bgfx_vertex_layout_t const *") BGFXVertexLayout _layout, @NativeType("uint16_t") int _flags) {
        return $.create_dynamic_vertex_buffer(_num, _layout.address(), (short)_flags);
    }

    // --- [ bgfx_create_dynamic_vertex_buffer_mem ] ---

    /** {@code bgfx_dynamic_vertex_buffer_handle_t bgfx_create_dynamic_vertex_buffer_mem(bgfx_memory_t const * _mem, bgfx_vertex_layout_t const * _layout, uint16_t _flags)} */
    public static short nbgfx_create_dynamic_vertex_buffer_mem(long _mem, long _layout, short _flags) {
        if (CHECKS) {
            BGFXMemory.validate(_mem);
        }
        return $.create_dynamic_vertex_buffer_mem(_mem, _layout, _flags);
    }

    /** {@code bgfx_dynamic_vertex_buffer_handle_t bgfx_create_dynamic_vertex_buffer_mem(bgfx_memory_t const * _mem, bgfx_vertex_layout_t const * _layout, uint16_t _flags)} */
    public static @NativeType("bgfx_dynamic_vertex_buffer_handle_t") short bgfx_create_dynamic_vertex_buffer_mem(@NativeType("bgfx_memory_t const *") BGFXMemory _mem, @NativeType("bgfx_vertex_layout_t const *") BGFXVertexLayout _layout, @NativeType("uint16_t") int _flags) {
        return nbgfx_create_dynamic_vertex_buffer_mem(_mem.address(), _layout.address(), (short)_flags);
    }

    // --- [ bgfx_update_dynamic_vertex_buffer ] ---

    /** {@code void bgfx_update_dynamic_vertex_buffer(bgfx_dynamic_vertex_buffer_handle_t _handle, uint32_t _startVertex, bgfx_memory_t const * _mem)} */
    public static void nbgfx_update_dynamic_vertex_buffer(short _handle, int _startVertex, long _mem) {
        if (CHECKS) {
            BGFXMemory.validate(_mem);
        }
        $.update_dynamic_vertex_buffer(_handle, _startVertex, _mem);
    }

    /** {@code void bgfx_update_dynamic_vertex_buffer(bgfx_dynamic_vertex_buffer_handle_t _handle, uint32_t _startVertex, bgfx_memory_t const * _mem)} */
    public static void bgfx_update_dynamic_vertex_buffer(@NativeType("bgfx_dynamic_vertex_buffer_handle_t") short _handle, @NativeType("uint32_t") int _startVertex, @NativeType("bgfx_memory_t const *") BGFXMemory _mem) {
        nbgfx_update_dynamic_vertex_buffer(_handle, _startVertex, _mem.address());
    }

    // --- [ bgfx_destroy_dynamic_vertex_buffer ] ---

    /** {@code void bgfx_destroy_dynamic_vertex_buffer(bgfx_dynamic_vertex_buffer_handle_t _handle)} */
    public static void bgfx_destroy_dynamic_vertex_buffer(@NativeType("bgfx_dynamic_vertex_buffer_handle_t") short _handle) {
        $.destroy_dynamic_vertex_buffer(_handle);
    }

    // --- [ bgfx_get_avail_transient_index_buffer ] ---

    /** {@code uint32_t bgfx_get_avail_transient_index_buffer(uint32_t _num, bool _index32)} */
    public static @NativeType("uint32_t") int bgfx_get_avail_transient_index_buffer(@NativeType("uint32_t") int _num, @NativeType("bool") boolean _index32) {
        return $.get_avail_transient_index_buffer(_num, _index32);
    }

    // --- [ bgfx_get_avail_transient_vertex_buffer ] ---

    /** {@code uint32_t bgfx_get_avail_transient_vertex_buffer(uint32_t _num, bgfx_vertex_layout_t const * _layout)} */
    public static @NativeType("uint32_t") int bgfx_get_avail_transient_vertex_buffer(@NativeType("uint32_t") int _num, @NativeType("bgfx_vertex_layout_t const *") BGFXVertexLayout _layout) {
        return $.get_avail_transient_vertex_buffer(_num, _layout.address());
    }

    // --- [ bgfx_get_avail_instance_data_buffer ] ---

    /** {@code uint32_t bgfx_get_avail_instance_data_buffer(uint32_t _num, uint16_t _stride)} */
    public static @NativeType("uint32_t") int bgfx_get_avail_instance_data_buffer(@NativeType("uint32_t") int _num, @NativeType("uint16_t") int _stride) {
        return $.get_avail_instance_data_buffer(_num, (short)_stride);
    }

    // --- [ bgfx_alloc_transient_index_buffer ] ---

    /** {@code void bgfx_alloc_transient_index_buffer(bgfx_transient_index_buffer_t * _tib, uint32_t _num, bool _index32)} */
    public static void bgfx_alloc_transient_index_buffer(@NativeType("bgfx_transient_index_buffer_t *") BGFXTransientIndexBuffer _tib, @NativeType("uint32_t") int _num, @NativeType("bool") boolean _index32) {
        $.alloc_transient_index_buffer(_tib.address(), _num, _index32);
    }

    // --- [ bgfx_alloc_transient_vertex_buffer ] ---

    /** {@code void bgfx_alloc_transient_vertex_buffer(bgfx_transient_vertex_buffer_t * _tvb, uint32_t _num, bgfx_vertex_layout_t const * _layout)} */
    public static void bgfx_alloc_transient_vertex_buffer(@NativeType("bgfx_transient_vertex_buffer_t *") BGFXTransientVertexBuffer _tvb, @NativeType("uint32_t") int _num, @NativeType("bgfx_vertex_layout_t const *") BGFXVertexLayout _layout) {
        $.alloc_transient_vertex_buffer(_tvb.address(), _num, _layout.address());
    }

    // --- [ bgfx_alloc_transient_buffers ] ---

    /** {@code bool bgfx_alloc_transient_buffers(bgfx_transient_vertex_buffer_t * _tvb, bgfx_vertex_layout_t const * _layout, uint32_t _numVertices, bgfx_transient_index_buffer_t * _tib, uint32_t _numIndices, bool _index32)} */
    public static @NativeType("bool") boolean bgfx_alloc_transient_buffers(@NativeType("bgfx_transient_vertex_buffer_t *") BGFXTransientVertexBuffer _tvb, @NativeType("bgfx_vertex_layout_t const *") BGFXVertexLayout _layout, @NativeType("uint32_t") int _numVertices, @NativeType("bgfx_transient_index_buffer_t *") BGFXTransientIndexBuffer _tib, @NativeType("uint32_t") int _numIndices, @NativeType("bool") boolean _index32) {
        return $.alloc_transient_buffers(_tvb.address(), _layout.address(), _numVertices, _tib.address(), _numIndices, _index32);
    }

    // --- [ bgfx_alloc_instance_data_buffer ] ---

    /** {@code void bgfx_alloc_instance_data_buffer(bgfx_instance_data_buffer_t * _idb, uint32_t _num, uint16_t _stride)} */
    public static void bgfx_alloc_instance_data_buffer(@NativeType("bgfx_instance_data_buffer_t *") BGFXInstanceDataBuffer _idb, @NativeType("uint32_t") int _num, @NativeType("uint16_t") int _stride) {
        $.alloc_instance_data_buffer(_idb.address(), _num, (short)_stride);
    }

    // --- [ bgfx_create_indirect_buffer ] ---

    /** {@code bgfx_indirect_buffer_handle_t bgfx_create_indirect_buffer(uint32_t _num)} */
    public static @NativeType("bgfx_indirect_buffer_handle_t") short bgfx_create_indirect_buffer(@NativeType("uint32_t") int _num) {
        return $.create_indirect_buffer(_num);
    }

    // --- [ bgfx_destroy_indirect_buffer ] ---

    /** {@code void bgfx_destroy_indirect_buffer(bgfx_indirect_buffer_handle_t _handle)} */
    public static void bgfx_destroy_indirect_buffer(@NativeType("bgfx_indirect_buffer_handle_t") short _handle) {
        $.destroy_indirect_buffer(_handle);
    }

    // --- [ bgfx_create_shader ] ---

    /** {@code bgfx_shader_handle_t bgfx_create_shader(bgfx_memory_t const * _mem)} */
    public static short nbgfx_create_shader(long _mem) {
        if (CHECKS) {
            BGFXMemory.validate(_mem);
        }
        return $.create_shader(_mem);
    }

    /** {@code bgfx_shader_handle_t bgfx_create_shader(bgfx_memory_t const * _mem)} */
    public static @NativeType("bgfx_shader_handle_t") short bgfx_create_shader(@NativeType("bgfx_memory_t const *") BGFXMemory _mem) {
        return nbgfx_create_shader(_mem.address());
    }

    // --- [ bgfx_get_shader_uniforms ] ---

    /** {@code uint16_t bgfx_get_shader_uniforms(bgfx_shader_handle_t _handle, bgfx_uniform_handle_t * _uniforms, uint16_t _max)} */
    public static @NativeType("uint16_t") short bgfx_get_shader_uniforms(@NativeType("bgfx_shader_handle_t") short _handle, @NativeType("bgfx_uniform_handle_t *") ShortBuffer _uniforms) {
        return $.get_shader_uniforms(_handle, memAddress(_uniforms), (short)_uniforms.remaining());
    }

    // --- [ bgfx_set_shader_name ] ---

    /** {@code void bgfx_set_shader_name(bgfx_shader_handle_t _handle, char const * _name, int32_t _len)} */
    public static void bgfx_set_shader_name(@NativeType("bgfx_shader_handle_t") short _handle, @NativeType("char const *") ByteBuffer _name) {
        $.set_shader_name(_handle, memAddress(_name), _name.remaining());
    }

    /** {@code void bgfx_set_shader_name(bgfx_shader_handle_t _handle, char const * _name, int32_t _len)} */
    public static void bgfx_set_shader_name(@NativeType("bgfx_shader_handle_t") short _handle, @NativeType("char const *") CharSequence _name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var _nameEncodedLength = stack.nUTF8(_name, false);
            var _nameEncoded = stack.getPointerAddress();
            $.set_shader_name(_handle, _nameEncoded, _nameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ bgfx_destroy_shader ] ---

    /** {@code void bgfx_destroy_shader(bgfx_shader_handle_t _handle)} */
    public static void bgfx_destroy_shader(@NativeType("bgfx_shader_handle_t") short _handle) {
        $.destroy_shader(_handle);
    }

    // --- [ bgfx_create_program ] ---

    /** {@code bgfx_program_handle_t bgfx_create_program(bgfx_shader_handle_t _vsh, bgfx_shader_handle_t _fsh, bool _destroyShaders)} */
    public static @NativeType("bgfx_program_handle_t") short bgfx_create_program(@NativeType("bgfx_shader_handle_t") short _vsh, @NativeType("bgfx_shader_handle_t") short _fsh, @NativeType("bool") boolean _destroyShaders) {
        return $.create_program(_vsh, _fsh, _destroyShaders);
    }

    // --- [ bgfx_create_compute_program ] ---

    /** {@code bgfx_program_handle_t bgfx_create_compute_program(bgfx_shader_handle_t _csh, bool _destroyShaders)} */
    public static @NativeType("bgfx_program_handle_t") short bgfx_create_compute_program(@NativeType("bgfx_shader_handle_t") short _csh, @NativeType("bool") boolean _destroyShaders) {
        return $.create_compute_program(_csh, _destroyShaders);
    }

    // --- [ bgfx_destroy_program ] ---

    /** {@code void bgfx_destroy_program(bgfx_program_handle_t _handle)} */
    public static void bgfx_destroy_program(@NativeType("bgfx_program_handle_t") short _handle) {
        $.destroy_program(_handle);
    }

    // --- [ bgfx_is_texture_valid ] ---

    /** {@code bool bgfx_is_texture_valid(uint16_t _depth, bool _cubeMap, uint16_t _numLayers, bgfx_texture_format_t _format, uint64_t _flags)} */
    public static @NativeType("bool") boolean bgfx_is_texture_valid(@NativeType("uint16_t") int _depth, @NativeType("bool") boolean _cubeMap, @NativeType("uint16_t") int _numLayers, @NativeType("bgfx_texture_format_t") int _format, @NativeType("uint64_t") long _flags) {
        return $.is_texture_valid((short)_depth, _cubeMap, (short)_numLayers, _format, _flags);
    }

    // --- [ bgfx_is_video_codec_valid ] ---

    /** {@code bool bgfx_is_video_codec_valid(bgfx_video_codec_t _codec, uint8_t _chroma, uint8_t _bitDepth, uint16_t _codedWidth, uint16_t _codedHeight, uint8_t _maxDpbSlots, uint8_t _maxActiveReferences)} */
    public static @NativeType("bool") boolean bgfx_is_video_codec_valid(@NativeType("bgfx_video_codec_t") int _codec, @NativeType("uint8_t") int _chroma, @NativeType("uint8_t") int _bitDepth, @NativeType("uint16_t") int _codedWidth, @NativeType("uint16_t") int _codedHeight, @NativeType("uint8_t") int _maxDpbSlots, @NativeType("uint8_t") int _maxActiveReferences) {
        return $.is_video_codec_valid(_codec, (byte)_chroma, (byte)_bitDepth, (short)_codedWidth, (short)_codedHeight, (byte)_maxDpbSlots, (byte)_maxActiveReferences);
    }

    // --- [ bgfx_is_frame_buffer_valid ] ---

    /** {@code bool bgfx_is_frame_buffer_valid(uint8_t _num, bgfx_attachment_t const * _attachment)} */
    public static @NativeType("bool") boolean bgfx_is_frame_buffer_valid(@NativeType("bgfx_attachment_t const *") BGFXAttachment.Buffer _attachment) {
        return $.is_frame_buffer_valid((byte)_attachment.remaining(), _attachment.address());
    }

    // --- [ bgfx_calc_texture_size ] ---

    /** {@code void bgfx_calc_texture_size(bgfx_texture_info_t * _info, uint16_t _width, uint16_t _height, uint16_t _depth, bool _cubeMap, bool _hasMips, uint16_t _numLayers, bgfx_texture_format_t _format)} */
    public static void bgfx_calc_texture_size(@NativeType("bgfx_texture_info_t *") BGFXTextureInfo _info, @NativeType("uint16_t") int _width, @NativeType("uint16_t") int _height, @NativeType("uint16_t") int _depth, @NativeType("bool") boolean _cubeMap, @NativeType("bool") boolean _hasMips, @NativeType("uint16_t") int _numLayers, @NativeType("bgfx_texture_format_t") int _format) {
        $.calc_texture_size(_info.address(), (short)_width, (short)_height, (short)_depth, _cubeMap, _hasMips, (short)_numLayers, _format);
    }

    // --- [ bgfx_create_texture ] ---

    /** {@code bgfx_texture_handle_t bgfx_create_texture(bgfx_memory_t const * _mem, uint64_t _flags, uint8_t _skip, bgfx_texture_info_t * _info)} */
    public static short nbgfx_create_texture(long _mem, long _flags, byte _skip, long _info) {
        if (CHECKS) {
            BGFXMemory.validate(_mem);
        }
        return $.create_texture(_mem, _flags, _skip, _info);
    }

    /** {@code bgfx_texture_handle_t bgfx_create_texture(bgfx_memory_t const * _mem, uint64_t _flags, uint8_t _skip, bgfx_texture_info_t * _info)} */
    public static @NativeType("bgfx_texture_handle_t") short bgfx_create_texture(@NativeType("bgfx_memory_t const *") BGFXMemory _mem, @NativeType("uint64_t") long _flags, @NativeType("uint8_t") int _skip, @Nullable @NativeType("bgfx_texture_info_t *") BGFXTextureInfo _info) {
        return nbgfx_create_texture(_mem.address(), _flags, (byte)_skip, memAddressSafe(_info));
    }

    // --- [ bgfx_create_texture_2d ] ---

    /** {@code bgfx_texture_handle_t bgfx_create_texture_2d(uint16_t _width, uint16_t _height, bool _hasMips, uint16_t _numLayers, bgfx_texture_format_t _format, uint64_t _flags, bgfx_memory_t const * _mem, uint64_t _external)} */
    public static short nbgfx_create_texture_2d(short _width, short _height, boolean _hasMips, short _numLayers, int _format, long _flags, long _mem, long _external) {
        if (CHECKS) {
            if (_mem != NULL) {
                BGFXMemory.validate(_mem);
            }
        }
        return $.create_texture_2d(_width, _height, _hasMips, _numLayers, _format, _flags, _mem, _external);
    }

    /** {@code bgfx_texture_handle_t bgfx_create_texture_2d(uint16_t _width, uint16_t _height, bool _hasMips, uint16_t _numLayers, bgfx_texture_format_t _format, uint64_t _flags, bgfx_memory_t const * _mem, uint64_t _external)} */
    public static @NativeType("bgfx_texture_handle_t") short bgfx_create_texture_2d(@NativeType("uint16_t") int _width, @NativeType("uint16_t") int _height, @NativeType("bool") boolean _hasMips, @NativeType("uint16_t") int _numLayers, @NativeType("bgfx_texture_format_t") int _format, @NativeType("uint64_t") long _flags, @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory _mem, @NativeType("uint64_t") long _external) {
        return nbgfx_create_texture_2d((short)_width, (short)_height, _hasMips, (short)_numLayers, _format, _flags, memAddressSafe(_mem), _external);
    }

    // --- [ bgfx_create_texture_2d_scaled ] ---

    /** {@code bgfx_texture_handle_t bgfx_create_texture_2d_scaled(bgfx_backbuffer_ratio_t _ratio, bool _hasMips, uint16_t _numLayers, bgfx_texture_format_t _format, uint64_t _flags)} */
    public static @NativeType("bgfx_texture_handle_t") short bgfx_create_texture_2d_scaled(@NativeType("bgfx_backbuffer_ratio_t") int _ratio, @NativeType("bool") boolean _hasMips, @NativeType("uint16_t") int _numLayers, @NativeType("bgfx_texture_format_t") int _format, @NativeType("uint64_t") long _flags) {
        return $.create_texture_2d_scaled(_ratio, _hasMips, (short)_numLayers, _format, _flags);
    }

    // --- [ bgfx_create_texture_3d ] ---

    /** {@code bgfx_texture_handle_t bgfx_create_texture_3d(uint16_t _width, uint16_t _height, uint16_t _depth, bool _hasMips, bgfx_texture_format_t _format, uint64_t _flags, bgfx_memory_t const * _mem, uint64_t _external)} */
    public static short nbgfx_create_texture_3d(short _width, short _height, short _depth, boolean _hasMips, int _format, long _flags, long _mem, long _external) {
        if (CHECKS) {
            if (_mem != NULL) {
                BGFXMemory.validate(_mem);
            }
        }
        return $.create_texture_3d(_width, _height, _depth, _hasMips, _format, _flags, _mem, _external);
    }

    /** {@code bgfx_texture_handle_t bgfx_create_texture_3d(uint16_t _width, uint16_t _height, uint16_t _depth, bool _hasMips, bgfx_texture_format_t _format, uint64_t _flags, bgfx_memory_t const * _mem, uint64_t _external)} */
    public static @NativeType("bgfx_texture_handle_t") short bgfx_create_texture_3d(@NativeType("uint16_t") int _width, @NativeType("uint16_t") int _height, @NativeType("uint16_t") int _depth, @NativeType("bool") boolean _hasMips, @NativeType("bgfx_texture_format_t") int _format, @NativeType("uint64_t") long _flags, @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory _mem, @NativeType("uint64_t") long _external) {
        return nbgfx_create_texture_3d((short)_width, (short)_height, (short)_depth, _hasMips, _format, _flags, memAddressSafe(_mem), _external);
    }

    // --- [ bgfx_create_texture_cube ] ---

    /** {@code bgfx_texture_handle_t bgfx_create_texture_cube(uint16_t _size, bool _hasMips, uint16_t _numLayers, bgfx_texture_format_t _format, uint64_t _flags, bgfx_memory_t const * _mem, uint64_t _external)} */
    public static short nbgfx_create_texture_cube(short _size, boolean _hasMips, short _numLayers, int _format, long _flags, long _mem, long _external) {
        if (CHECKS) {
            if (_mem != NULL) {
                BGFXMemory.validate(_mem);
            }
        }
        return $.create_texture_cube(_size, _hasMips, _numLayers, _format, _flags, _mem, _external);
    }

    /** {@code bgfx_texture_handle_t bgfx_create_texture_cube(uint16_t _size, bool _hasMips, uint16_t _numLayers, bgfx_texture_format_t _format, uint64_t _flags, bgfx_memory_t const * _mem, uint64_t _external)} */
    public static @NativeType("bgfx_texture_handle_t") short bgfx_create_texture_cube(@NativeType("uint16_t") int _size, @NativeType("bool") boolean _hasMips, @NativeType("uint16_t") int _numLayers, @NativeType("bgfx_texture_format_t") int _format, @NativeType("uint64_t") long _flags, @Nullable @NativeType("bgfx_memory_t const *") BGFXMemory _mem, @NativeType("uint64_t") long _external) {
        return nbgfx_create_texture_cube((short)_size, _hasMips, (short)_numLayers, _format, _flags, memAddressSafe(_mem), _external);
    }

    // --- [ bgfx_alloc_transient_texture_2d ] ---

    /** {@code bgfx_texture_handle_t bgfx_alloc_transient_texture_2d(uint16_t _width, uint16_t _height, bool _hasMips, uint16_t _numLayers, bgfx_texture_format_t _format, uint64_t _flags)} */
    public static @NativeType("bgfx_texture_handle_t") short bgfx_alloc_transient_texture_2d(@NativeType("uint16_t") int _width, @NativeType("uint16_t") int _height, @NativeType("bool") boolean _hasMips, @NativeType("uint16_t") int _numLayers, @NativeType("bgfx_texture_format_t") int _format, @NativeType("uint64_t") long _flags) {
        return $.alloc_transient_texture_2d((short)_width, (short)_height, _hasMips, (short)_numLayers, _format, _flags);
    }

    // --- [ bgfx_alloc_transient_texture_3d ] ---

    /** {@code bgfx_texture_handle_t bgfx_alloc_transient_texture_3d(uint16_t _width, uint16_t _height, uint16_t _depth, bool _hasMips, bgfx_texture_format_t _format, uint64_t _flags)} */
    public static @NativeType("bgfx_texture_handle_t") short bgfx_alloc_transient_texture_3d(@NativeType("uint16_t") int _width, @NativeType("uint16_t") int _height, @NativeType("uint16_t") int _depth, @NativeType("bool") boolean _hasMips, @NativeType("bgfx_texture_format_t") int _format, @NativeType("uint64_t") long _flags) {
        return $.alloc_transient_texture_3d((short)_width, (short)_height, (short)_depth, _hasMips, _format, _flags);
    }

    // --- [ bgfx_alloc_transient_texture_cube ] ---

    /** {@code bgfx_texture_handle_t bgfx_alloc_transient_texture_cube(uint16_t _size, bool _hasMips, uint16_t _numLayers, bgfx_texture_format_t _format, uint64_t _flags)} */
    public static @NativeType("bgfx_texture_handle_t") short bgfx_alloc_transient_texture_cube(@NativeType("uint16_t") int _size, @NativeType("bool") boolean _hasMips, @NativeType("uint16_t") int _numLayers, @NativeType("bgfx_texture_format_t") int _format, @NativeType("uint64_t") long _flags) {
        return $.alloc_transient_texture_cube((short)_size, _hasMips, (short)_numLayers, _format, _flags);
    }

    // --- [ bgfx_update_texture_2d ] ---

    /** {@code void bgfx_update_texture_2d(bgfx_texture_handle_t _handle, uint16_t _layer, uint8_t _mip, uint16_t _x, uint16_t _y, uint16_t _width, uint16_t _height, bgfx_memory_t const * _mem, uint16_t _pitch)} */
    public static void nbgfx_update_texture_2d(short _handle, short _layer, byte _mip, short _x, short _y, short _width, short _height, long _mem, short _pitch) {
        if (CHECKS) {
            BGFXMemory.validate(_mem);
        }
        $.update_texture_2d(_handle, _layer, _mip, _x, _y, _width, _height, _mem, _pitch);
    }

    /** {@code void bgfx_update_texture_2d(bgfx_texture_handle_t _handle, uint16_t _layer, uint8_t _mip, uint16_t _x, uint16_t _y, uint16_t _width, uint16_t _height, bgfx_memory_t const * _mem, uint16_t _pitch)} */
    public static void bgfx_update_texture_2d(@NativeType("bgfx_texture_handle_t") short _handle, @NativeType("uint16_t") int _layer, @NativeType("uint8_t") int _mip, @NativeType("uint16_t") int _x, @NativeType("uint16_t") int _y, @NativeType("uint16_t") int _width, @NativeType("uint16_t") int _height, @NativeType("bgfx_memory_t const *") BGFXMemory _mem, @NativeType("uint16_t") int _pitch) {
        nbgfx_update_texture_2d(_handle, (short)_layer, (byte)_mip, (short)_x, (short)_y, (short)_width, (short)_height, _mem.address(), (short)_pitch);
    }

    // --- [ bgfx_update_texture_3d ] ---

    /** {@code void bgfx_update_texture_3d(bgfx_texture_handle_t _handle, uint8_t _mip, uint16_t _x, uint16_t _y, uint16_t _z, uint16_t _width, uint16_t _height, uint16_t _depth, bgfx_memory_t const * _mem)} */
    public static void nbgfx_update_texture_3d(short _handle, byte _mip, short _x, short _y, short _z, short _width, short _height, short _depth, long _mem) {
        if (CHECKS) {
            BGFXMemory.validate(_mem);
        }
        $.update_texture_3d(_handle, _mip, _x, _y, _z, _width, _height, _depth, _mem);
    }

    /** {@code void bgfx_update_texture_3d(bgfx_texture_handle_t _handle, uint8_t _mip, uint16_t _x, uint16_t _y, uint16_t _z, uint16_t _width, uint16_t _height, uint16_t _depth, bgfx_memory_t const * _mem)} */
    public static void bgfx_update_texture_3d(@NativeType("bgfx_texture_handle_t") short _handle, @NativeType("uint8_t") int _mip, @NativeType("uint16_t") int _x, @NativeType("uint16_t") int _y, @NativeType("uint16_t") int _z, @NativeType("uint16_t") int _width, @NativeType("uint16_t") int _height, @NativeType("uint16_t") int _depth, @NativeType("bgfx_memory_t const *") BGFXMemory _mem) {
        nbgfx_update_texture_3d(_handle, (byte)_mip, (short)_x, (short)_y, (short)_z, (short)_width, (short)_height, (short)_depth, _mem.address());
    }

    // --- [ bgfx_update_texture_cube ] ---

    /** {@code void bgfx_update_texture_cube(bgfx_texture_handle_t _handle, uint16_t _layer, uint8_t _side, uint8_t _mip, uint16_t _x, uint16_t _y, uint16_t _width, uint16_t _height, bgfx_memory_t const * _mem, uint16_t _pitch)} */
    public static void nbgfx_update_texture_cube(short _handle, short _layer, byte _side, byte _mip, short _x, short _y, short _width, short _height, long _mem, short _pitch) {
        if (CHECKS) {
            BGFXMemory.validate(_mem);
        }
        $.update_texture_cube(_handle, _layer, _side, _mip, _x, _y, _width, _height, _mem, _pitch);
    }

    /** {@code void bgfx_update_texture_cube(bgfx_texture_handle_t _handle, uint16_t _layer, uint8_t _side, uint8_t _mip, uint16_t _x, uint16_t _y, uint16_t _width, uint16_t _height, bgfx_memory_t const * _mem, uint16_t _pitch)} */
    public static void bgfx_update_texture_cube(@NativeType("bgfx_texture_handle_t") short _handle, @NativeType("uint16_t") int _layer, @NativeType("uint8_t") byte _side, @NativeType("uint8_t") int _mip, @NativeType("uint16_t") int _x, @NativeType("uint16_t") int _y, @NativeType("uint16_t") int _width, @NativeType("uint16_t") int _height, @NativeType("bgfx_memory_t const *") BGFXMemory _mem, @NativeType("uint16_t") int _pitch) {
        nbgfx_update_texture_cube(_handle, (short)_layer, _side, (byte)_mip, (short)_x, (short)_y, (short)_width, (short)_height, _mem.address(), (short)_pitch);
    }

    // --- [ bgfx_clear_texture ] ---

    /** {@code void bgfx_clear_texture(bgfx_texture_handle_t _handle, uint8_t _mip, uint8_t _numMips, uint16_t _layer, uint16_t _numLayers)} */
    public static void bgfx_clear_texture(@NativeType("bgfx_texture_handle_t") short _handle, @NativeType("uint8_t") int _mip, @NativeType("uint8_t") int _numMips, @NativeType("uint16_t") int _layer, @NativeType("uint16_t") int _numLayers) {
        $.clear_texture(_handle, (byte)_mip, (byte)_numMips, (short)_layer, (short)_numLayers);
    }

    // --- [ bgfx_read_texture ] ---

    /** {@code uint32_t bgfx_read_texture(bgfx_texture_region_t const * _src, void * _data)} */
    public static @NativeType("uint32_t") int bgfx_read_texture(@NativeType("bgfx_texture_region_t const *") BGFXTextureRegion _src, @NativeType("void *") ByteBuffer _data) {
        return $.read_texture(_src.address(), memAddress(_data));
    }

    /** {@code uint32_t bgfx_read_texture(bgfx_texture_region_t const * _src, void * _data)} */
    public static @NativeType("uint32_t") int bgfx_read_texture(@NativeType("bgfx_texture_region_t const *") BGFXTextureRegion _src, @NativeType("void *") ShortBuffer _data) {
        return $.read_texture(_src.address(), memAddress(_data));
    }

    /** {@code uint32_t bgfx_read_texture(bgfx_texture_region_t const * _src, void * _data)} */
    public static @NativeType("uint32_t") int bgfx_read_texture(@NativeType("bgfx_texture_region_t const *") BGFXTextureRegion _src, @NativeType("void *") IntBuffer _data) {
        return $.read_texture(_src.address(), memAddress(_data));
    }

    /** {@code uint32_t bgfx_read_texture(bgfx_texture_region_t const * _src, void * _data)} */
    public static @NativeType("uint32_t") int bgfx_read_texture(@NativeType("bgfx_texture_region_t const *") BGFXTextureRegion _src, @NativeType("void *") FloatBuffer _data) {
        return $.read_texture(_src.address(), memAddress(_data));
    }

    // --- [ bgfx_set_texture_name ] ---

    /** {@code void bgfx_set_texture_name(bgfx_texture_handle_t _handle, char const * _name, int32_t _len)} */
    public static void bgfx_set_texture_name(@NativeType("bgfx_texture_handle_t") short _handle, @NativeType("char const *") ByteBuffer _name) {
        $.set_texture_name(_handle, memAddress(_name), _name.remaining());
    }

    /** {@code void bgfx_set_texture_name(bgfx_texture_handle_t _handle, char const * _name, int32_t _len)} */
    public static void bgfx_set_texture_name(@NativeType("bgfx_texture_handle_t") short _handle, @NativeType("char const *") CharSequence _name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var _nameEncodedLength = stack.nUTF8(_name, false);
            var _nameEncoded = stack.getPointerAddress();
            $.set_texture_name(_handle, _nameEncoded, _nameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ bgfx_get_direct_access_ptr ] ---

    /** {@code void * bgfx_get_direct_access_ptr(bgfx_texture_handle_t _handle)} */
    public static @NativeType("void *") long bgfx_get_direct_access_ptr(@NativeType("bgfx_texture_handle_t") short _handle) {
        return $.get_direct_access_ptr(_handle);
    }

    // --- [ bgfx_destroy_texture ] ---

    /** {@code void bgfx_destroy_texture(bgfx_texture_handle_t _handle)} */
    public static void bgfx_destroy_texture(@NativeType("bgfx_texture_handle_t") short _handle) {
        $.destroy_texture(_handle);
    }

    // --- [ bgfx_create_frame_buffer ] ---

    /** {@code bgfx_frame_buffer_handle_t bgfx_create_frame_buffer(uint16_t _width, uint16_t _height, bgfx_texture_format_t _format, uint64_t _textureFlags)} */
    public static @NativeType("bgfx_frame_buffer_handle_t") short bgfx_create_frame_buffer(@NativeType("uint16_t") int _width, @NativeType("uint16_t") int _height, @NativeType("bgfx_texture_format_t") int _format, @NativeType("uint64_t") long _textureFlags) {
        return $.create_frame_buffer((short)_width, (short)_height, _format, _textureFlags);
    }

    // --- [ bgfx_create_frame_buffer_scaled ] ---

    /** {@code bgfx_frame_buffer_handle_t bgfx_create_frame_buffer_scaled(bgfx_backbuffer_ratio_t _ratio, bgfx_texture_format_t _format, uint64_t _textureFlags)} */
    public static @NativeType("bgfx_frame_buffer_handle_t") short bgfx_create_frame_buffer_scaled(@NativeType("bgfx_backbuffer_ratio_t") int _ratio, @NativeType("bgfx_texture_format_t") int _format, @NativeType("uint64_t") long _textureFlags) {
        return $.create_frame_buffer_scaled(_ratio, _format, _textureFlags);
    }

    // --- [ bgfx_create_frame_buffer_from_handles ] ---

    /** {@code bgfx_frame_buffer_handle_t bgfx_create_frame_buffer_from_handles(uint8_t _num, bgfx_texture_handle_t const * _handles, bool _destroyTextures)} */
    public static @NativeType("bgfx_frame_buffer_handle_t") short bgfx_create_frame_buffer_from_handles(@NativeType("bgfx_texture_handle_t const *") ShortBuffer _handles, @NativeType("bool") boolean _destroyTextures) {
        return $.create_frame_buffer_from_handles((byte)_handles.remaining(), memAddress(_handles), _destroyTextures);
    }

    // --- [ bgfx_create_frame_buffer_from_attachment ] ---

    /** {@code bgfx_frame_buffer_handle_t bgfx_create_frame_buffer_from_attachment(uint8_t _num, bgfx_attachment_t const * _attachment, bool _destroyTextures)} */
    public static @NativeType("bgfx_frame_buffer_handle_t") short bgfx_create_frame_buffer_from_attachment(@NativeType("bgfx_attachment_t const *") BGFXAttachment.Buffer _attachment, @NativeType("bool") boolean _destroyTextures) {
        return $.create_frame_buffer_from_attachment((byte)_attachment.remaining(), _attachment.address(), _destroyTextures);
    }

    // --- [ bgfx_alloc_transient_frame_buffer_from_handles ] ---

    /** {@code bgfx_frame_buffer_handle_t bgfx_alloc_transient_frame_buffer_from_handles(uint8_t _num, bgfx_texture_handle_t const * _handles)} */
    public static @NativeType("bgfx_frame_buffer_handle_t") short bgfx_alloc_transient_frame_buffer_from_handles(@NativeType("bgfx_texture_handle_t const *") ShortBuffer _handles) {
        return $.alloc_transient_frame_buffer_from_handles((byte)_handles.remaining(), memAddress(_handles));
    }

    // --- [ bgfx_alloc_transient_frame_buffer_from_attachment ] ---

    /** {@code bgfx_frame_buffer_handle_t bgfx_alloc_transient_frame_buffer_from_attachment(uint8_t _num, bgfx_attachment_t const * _attachment)} */
    public static @NativeType("bgfx_frame_buffer_handle_t") short bgfx_alloc_transient_frame_buffer_from_attachment(@NativeType("bgfx_attachment_t const *") BGFXAttachment.Buffer _attachment) {
        return $.alloc_transient_frame_buffer_from_attachment((byte)_attachment.remaining(), _attachment.address());
    }

    // --- [ bgfx_create_frame_buffer_from_swap_chain ] ---

    /** {@code bgfx_frame_buffer_handle_t bgfx_create_frame_buffer_from_swap_chain(bgfx_swap_chain_t const * _desc)} */
    public static @NativeType("bgfx_frame_buffer_handle_t") short bgfx_create_frame_buffer_from_swap_chain(@NativeType("bgfx_swap_chain_t const *") BGFXSwapChain _desc) {
        return $.create_frame_buffer_from_swap_chain(_desc.address());
    }

    // --- [ bgfx_update_swap_chain ] ---

    /** {@code void bgfx_update_swap_chain(bgfx_frame_buffer_handle_t _handle, bgfx_swap_chain_t const * _desc)} */
    public static void bgfx_update_swap_chain(@NativeType("bgfx_frame_buffer_handle_t") short _handle, @NativeType("bgfx_swap_chain_t const *") BGFXSwapChain _desc) {
        $.update_swap_chain(_handle, _desc.address());
    }

    // --- [ bgfx_set_frame_buffer_name ] ---

    /** {@code void bgfx_set_frame_buffer_name(bgfx_frame_buffer_handle_t _handle, char const * _name, int32_t _len)} */
    public static void bgfx_set_frame_buffer_name(@NativeType("bgfx_frame_buffer_handle_t") short _handle, @NativeType("char const *") ByteBuffer _name) {
        $.set_frame_buffer_name(_handle, memAddress(_name), _name.remaining());
    }

    /** {@code void bgfx_set_frame_buffer_name(bgfx_frame_buffer_handle_t _handle, char const * _name, int32_t _len)} */
    public static void bgfx_set_frame_buffer_name(@NativeType("bgfx_frame_buffer_handle_t") short _handle, @NativeType("char const *") CharSequence _name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var _nameEncodedLength = stack.nASCII(_name, false);
            var _nameEncoded = stack.getPointerAddress();
            $.set_frame_buffer_name(_handle, _nameEncoded, _nameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ bgfx_get_texture ] ---

    /** {@code bgfx_texture_handle_t bgfx_get_texture(bgfx_frame_buffer_handle_t _handle, uint8_t _attachment)} */
    public static @NativeType("bgfx_texture_handle_t") short bgfx_get_texture(@NativeType("bgfx_frame_buffer_handle_t") short _handle, @NativeType("uint8_t") int _attachment) {
        return $.get_texture(_handle, (byte)_attachment);
    }

    // --- [ bgfx_destroy_frame_buffer ] ---

    /** {@code void bgfx_destroy_frame_buffer(bgfx_frame_buffer_handle_t _handle)} */
    public static void bgfx_destroy_frame_buffer(@NativeType("bgfx_frame_buffer_handle_t") short _handle) {
        $.destroy_frame_buffer(_handle);
    }

    // --- [ bgfx_create_uniform ] ---

    /** {@code bgfx_uniform_handle_t bgfx_create_uniform(char const * _name, bgfx_uniform_type_t _type, uint16_t _num)} */
    public static @NativeType("bgfx_uniform_handle_t") short bgfx_create_uniform(@NativeType("char const *") ByteBuffer _name, @NativeType("bgfx_uniform_type_t") int _type, @NativeType("uint16_t") int _num) {
        if (CHECKS) {
            checkNT1(_name);
        }
        return $.create_uniform(memAddress(_name), _type, (short)_num);
    }

    /** {@code bgfx_uniform_handle_t bgfx_create_uniform(char const * _name, bgfx_uniform_type_t _type, uint16_t _num)} */
    public static @NativeType("bgfx_uniform_handle_t") short bgfx_create_uniform(@NativeType("char const *") CharSequence _name, @NativeType("bgfx_uniform_type_t") int _type, @NativeType("uint16_t") int _num) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(_name, true);
            var _nameEncoded = stack.getPointerAddress();
            return $.create_uniform(_nameEncoded, _type, (short)_num);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ bgfx_create_uniform_with_freq ] ---

    /** {@code bgfx_uniform_handle_t bgfx_create_uniform_with_freq(char const * _name, bgfx_uniform_freq_t _freq, bgfx_uniform_type_t _type, uint16_t _num)} */
    public static @NativeType("bgfx_uniform_handle_t") short bgfx_create_uniform_with_freq(@NativeType("char const *") ByteBuffer _name, @NativeType("bgfx_uniform_freq_t") int _freq, @NativeType("bgfx_uniform_type_t") int _type, @NativeType("uint16_t") int _num) {
        if (CHECKS) {
            checkNT1(_name);
        }
        return $.create_uniform_with_freq(memAddress(_name), _freq, _type, (short)_num);
    }

    /** {@code bgfx_uniform_handle_t bgfx_create_uniform_with_freq(char const * _name, bgfx_uniform_freq_t _freq, bgfx_uniform_type_t _type, uint16_t _num)} */
    public static @NativeType("bgfx_uniform_handle_t") short bgfx_create_uniform_with_freq(@NativeType("char const *") CharSequence _name, @NativeType("bgfx_uniform_freq_t") int _freq, @NativeType("bgfx_uniform_type_t") int _type, @NativeType("uint16_t") int _num) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(_name, true);
            var _nameEncoded = stack.getPointerAddress();
            return $.create_uniform_with_freq(_nameEncoded, _freq, _type, (short)_num);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ bgfx_get_uniform_info ] ---

    /** {@code void bgfx_get_uniform_info(bgfx_uniform_handle_t _handle, bgfx_uniform_info_t * _info)} */
    public static void bgfx_get_uniform_info(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("bgfx_uniform_info_t *") BGFXUniformInfo _info) {
        $.get_uniform_info(_handle, _info.address());
    }

    // --- [ bgfx_destroy_uniform ] ---

    /** {@code void bgfx_destroy_uniform(bgfx_uniform_handle_t _handle)} */
    public static void bgfx_destroy_uniform(@NativeType("bgfx_uniform_handle_t") short _handle) {
        $.destroy_uniform(_handle);
    }

    // --- [ bgfx_create_occlusion_query ] ---

    /** {@code bgfx_occlusion_query_handle_t bgfx_create_occlusion_query(void)} */
    public static @NativeType("bgfx_occlusion_query_handle_t") short bgfx_create_occlusion_query() {
        return $.create_occlusion_query();
    }

    // --- [ bgfx_get_result ] ---

    /** {@code bgfx_occlusion_query_result_t bgfx_get_result(bgfx_occlusion_query_handle_t _handle, int32_t * _result)} */
    public static @NativeType("bgfx_occlusion_query_result_t") int bgfx_get_result(@NativeType("bgfx_occlusion_query_handle_t") short _handle, @Nullable @NativeType("int32_t *") IntBuffer _result) {
        if (CHECKS) {
            checkSafe(_result, 1);
        }
        return $.get_result(_handle, memAddressSafe(_result));
    }

    // --- [ bgfx_destroy_occlusion_query ] ---

    /** {@code void bgfx_destroy_occlusion_query(bgfx_occlusion_query_handle_t _handle)} */
    public static void bgfx_destroy_occlusion_query(@NativeType("bgfx_occlusion_query_handle_t") short _handle) {
        $.destroy_occlusion_query(_handle);
    }

    // --- [ bgfx_set_palette_color ] ---

    /** {@code void bgfx_set_palette_color(uint8_t _index, float const * _rgba)} */
    public static void bgfx_set_palette_color(@NativeType("uint8_t") int _index, @NativeType("float const *") FloatBuffer _rgba) {
        if (CHECKS) {
            check(_rgba, 4);
        }
        $.set_palette_color((byte)_index, memAddress(_rgba));
    }

    // --- [ bgfx_set_palette_color_rgba32f ] ---

    /** {@code void bgfx_set_palette_color_rgba32f(uint8_t _index, float _r, float _g, float _b, float _a)} */
    public static void bgfx_set_palette_color_rgba32f(@NativeType("uint8_t") int _index, float _r, float _g, float _b, float _a) {
        $.set_palette_color_rgba32f((byte)_index, _r, _g, _b, _a);
    }

    // --- [ bgfx_set_palette_color_rgba8 ] ---

    /** {@code void bgfx_set_palette_color_rgba8(uint8_t _index, uint32_t _rgba)} */
    public static void bgfx_set_palette_color_rgba8(@NativeType("uint8_t") int _index, @NativeType("uint32_t") int _rgba) {
        $.set_palette_color_rgba8((byte)_index, _rgba);
    }

    // --- [ bgfx_set_view_name ] ---

    /** {@code void bgfx_set_view_name(bgfx_view_id_t _id, char const * _name, int32_t _len)} */
    public static void bgfx_set_view_name(@NativeType("bgfx_view_id_t") int _id, @NativeType("char const *") ByteBuffer _name) {
        $.set_view_name((short)_id, memAddress(_name), _name.remaining());
    }

    /** {@code void bgfx_set_view_name(bgfx_view_id_t _id, char const * _name, int32_t _len)} */
    public static void bgfx_set_view_name(@NativeType("bgfx_view_id_t") int _id, @NativeType("char const *") CharSequence _name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var _nameEncodedLength = stack.nASCII(_name, false);
            var _nameEncoded = stack.getPointerAddress();
            $.set_view_name((short)_id, _nameEncoded, _nameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ bgfx_set_view_rect ] ---

    /** {@code void bgfx_set_view_rect(bgfx_view_id_t _id, int16_t _x, int16_t _y, uint16_t _width, uint16_t _height, float _minDepth, float _maxDepth)} */
    public static void bgfx_set_view_rect(@NativeType("bgfx_view_id_t") int _id, @NativeType("int16_t") int _x, @NativeType("int16_t") int _y, @NativeType("uint16_t") int _width, @NativeType("uint16_t") int _height, float _minDepth, float _maxDepth) {
        $.set_view_rect((short)_id, (short)_x, (short)_y, (short)_width, (short)_height, _minDepth, _maxDepth);
    }

    // --- [ bgfx_set_view_rect_ratio ] ---

    /** {@code void bgfx_set_view_rect_ratio(bgfx_view_id_t _id, int16_t _x, int16_t _y, bgfx_backbuffer_ratio_t _ratio)} */
    public static void bgfx_set_view_rect_ratio(@NativeType("bgfx_view_id_t") int _id, @NativeType("int16_t") int _x, @NativeType("int16_t") int _y, @NativeType("bgfx_backbuffer_ratio_t") int _ratio) {
        $.set_view_rect_ratio((short)_id, (short)_x, (short)_y, _ratio);
    }

    // --- [ bgfx_set_view_scissor ] ---

    /** {@code void bgfx_set_view_scissor(bgfx_view_id_t _id, uint16_t _x, uint16_t _y, uint16_t _width, uint16_t _height)} */
    public static void bgfx_set_view_scissor(@NativeType("bgfx_view_id_t") int _id, @NativeType("uint16_t") int _x, @NativeType("uint16_t") int _y, @NativeType("uint16_t") int _width, @NativeType("uint16_t") int _height) {
        $.set_view_scissor((short)_id, (short)_x, (short)_y, (short)_width, (short)_height);
    }

    // --- [ bgfx_set_view_depth_bias ] ---

    /** {@code void bgfx_set_view_depth_bias(bgfx_view_id_t _id, int32_t _constant, float _slopeScale, float _clamp)} */
    public static void bgfx_set_view_depth_bias(@NativeType("bgfx_view_id_t") int _id, @NativeType("int32_t") int _constant, float _slopeScale, float _clamp) {
        $.set_view_depth_bias((short)_id, _constant, _slopeScale, _clamp);
    }

    // --- [ bgfx_set_view_sample_mask ] ---

    /** {@code void bgfx_set_view_sample_mask(bgfx_view_id_t _id, uint32_t _mask)} */
    public static void bgfx_set_view_sample_mask(@NativeType("bgfx_view_id_t") int _id, @NativeType("uint32_t") int _mask) {
        $.set_view_sample_mask((short)_id, _mask);
    }

    // --- [ bgfx_set_view_clear ] ---

    /** {@code void bgfx_set_view_clear(bgfx_view_id_t _id, uint16_t _flags, uint32_t _rgba, float _depth, uint8_t _stencil)} */
    public static void bgfx_set_view_clear(@NativeType("bgfx_view_id_t") int _id, @NativeType("uint16_t") int _flags, @NativeType("uint32_t") int _rgba, float _depth, @NativeType("uint8_t") int _stencil) {
        $.set_view_clear((short)_id, (short)_flags, _rgba, _depth, (byte)_stencil);
    }

    // --- [ bgfx_set_view_clear_mrt ] ---

    /** {@code void bgfx_set_view_clear_mrt(bgfx_view_id_t _id, uint16_t _flags, float _depth, uint8_t _stencil, uint8_t _0, uint8_t _1, uint8_t _2, uint8_t _3, uint8_t _4, uint8_t _5, uint8_t _6, uint8_t _7)} */
    public static void bgfx_set_view_clear_mrt(@NativeType("bgfx_view_id_t") int _id, @NativeType("uint16_t") int _flags, float _depth, @NativeType("uint8_t") int _stencil, @NativeType("uint8_t") byte _0, @NativeType("uint8_t") byte _1, @NativeType("uint8_t") byte _2, @NativeType("uint8_t") byte _3, @NativeType("uint8_t") byte _4, @NativeType("uint8_t") byte _5, @NativeType("uint8_t") byte _6, @NativeType("uint8_t") byte _7) {
        $.set_view_clear_mrt((short)_id, (short)_flags, _depth, (byte)_stencil, _0, _1, _2, _3, _4, _5, _6, _7);
    }

    // --- [ bgfx_set_view_mode ] ---

    /** {@code void bgfx_set_view_mode(bgfx_view_id_t _id, bgfx_view_mode_t _mode)} */
    public static void bgfx_set_view_mode(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_view_mode_t") int _mode) {
        $.set_view_mode((short)_id, _mode);
    }

    // --- [ bgfx_set_view_frame_buffer ] ---

    /** {@code void bgfx_set_view_frame_buffer(bgfx_view_id_t _id, bgfx_frame_buffer_handle_t _handle)} */
    public static void bgfx_set_view_frame_buffer(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_frame_buffer_handle_t") short _handle) {
        $.set_view_frame_buffer((short)_id, _handle);
    }

    // --- [ bgfx_set_view_transform ] ---

    /** {@code void bgfx_set_view_transform(bgfx_view_id_t _id, void const * _view, void const * _proj)} */
    public static void bgfx_set_view_transform(@NativeType("bgfx_view_id_t") int _id, @Nullable @NativeType("void const *") ByteBuffer _view, @Nullable @NativeType("void const *") ByteBuffer _proj) {
        if (CHECKS) {
            checkSafe(_view, 64);
            checkSafe(_proj, 64);
        }
        $.set_view_transform((short)_id, memAddressSafe(_view), memAddressSafe(_proj));
    }

    /** {@code void bgfx_set_view_transform(bgfx_view_id_t _id, void const * _view, void const * _proj)} */
    public static void bgfx_set_view_transform(@NativeType("bgfx_view_id_t") int _id, @Nullable @NativeType("void const *") FloatBuffer _view, @Nullable @NativeType("void const *") FloatBuffer _proj) {
        if (CHECKS) {
            checkSafe(_view, 64 >> 2);
            checkSafe(_proj, 64 >> 2);
        }
        $.set_view_transform((short)_id, memAddressSafe(_view), memAddressSafe(_proj));
    }

    // --- [ bgfx_set_view_order ] ---

    /** {@code void bgfx_set_view_order(bgfx_view_id_t _id, uint16_t _num, bgfx_view_id_t const * _order)} */
    public static void bgfx_set_view_order(@NativeType("bgfx_view_id_t") int _id, @NativeType("uint16_t") int _num, @Nullable @NativeType("bgfx_view_id_t const *") ShortBuffer _order) {
        if (CHECKS) {
            checkSafe(_order, _num);
        }
        $.set_view_order((short)_id, (short)_num, memAddressSafe(_order));
    }

    // --- [ bgfx_set_view_shading_rate ] ---

    /** {@code void bgfx_set_view_shading_rate(bgfx_view_id_t _id, bgfx_shading_rate_t _shadingRate)} */
    public static void bgfx_set_view_shading_rate(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_shading_rate_t") int _shadingRate) {
        $.set_view_shading_rate((short)_id, _shadingRate);
    }

    // --- [ bgfx_reset_view ] ---

    /** {@code void bgfx_reset_view(bgfx_view_id_t _id)} */
    public static void bgfx_reset_view(@NativeType("bgfx_view_id_t") int _id) {
        $.reset_view((short)_id);
    }

    // --- [ bgfx_encoder_begin ] ---

    /** {@code bgfx_encoder_t * bgfx_encoder_begin(bool _forceNewEncoder)} */
    public static @NativeType("bgfx_encoder_t *") long bgfx_encoder_begin(@NativeType("bool") boolean _forceNewEncoder) {
        return $.encoder_begin(_forceNewEncoder);
    }

    // --- [ bgfx_encoder_end ] ---

    /** {@code void bgfx_encoder_end(bgfx_encoder_t * _encoder)} */
    public static void bgfx_encoder_end(@NativeType("bgfx_encoder_t *") long _encoder) {
        $.encoder_end(_encoder);
    }

    // --- [ bgfx_encoder_set_marker ] ---

    /** {@code void bgfx_encoder_set_marker(bgfx_encoder_t * _this, char const * _name, int32_t _len)} */
    public static void bgfx_encoder_set_marker(@NativeType("bgfx_encoder_t *") long _this, @NativeType("char const *") ByteBuffer _name) {
        $.encoder_set_marker(_this, memAddress(_name), _name.remaining());
    }

    /** {@code void bgfx_encoder_set_marker(bgfx_encoder_t * _this, char const * _name, int32_t _len)} */
    public static void bgfx_encoder_set_marker(@NativeType("bgfx_encoder_t *") long _this, @NativeType("char const *") CharSequence _name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var _nameEncodedLength = stack.nASCII(_name, false);
            var _nameEncoded = stack.getPointerAddress();
            $.encoder_set_marker(_this, _nameEncoded, _nameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ bgfx_encoder_set_state ] ---

    /** {@code void bgfx_encoder_set_state(bgfx_encoder_t * _this, uint64_t _state, uint32_t _rgba)} */
    public static void bgfx_encoder_set_state(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint64_t") long _state, @NativeType("uint32_t") int _rgba) {
        $.encoder_set_state(_this, _state, _rgba);
    }

    // --- [ bgfx_encoder_set_condition ] ---

    /** {@code void bgfx_encoder_set_condition(bgfx_encoder_t * _this, bgfx_occlusion_query_handle_t _handle, bool _visible)} */
    public static void bgfx_encoder_set_condition(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_occlusion_query_handle_t") short _handle, @NativeType("bool") boolean _visible) {
        $.encoder_set_condition(_this, _handle, _visible);
    }

    // --- [ bgfx_encoder_set_stencil ] ---

    /** {@code void bgfx_encoder_set_stencil(bgfx_encoder_t * _this, uint32_t _fstencil, uint32_t _bstencil)} */
    public static void bgfx_encoder_set_stencil(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint32_t") int _fstencil, @NativeType("uint32_t") int _bstencil) {
        $.encoder_set_stencil(_this, _fstencil, _bstencil);
    }

    // --- [ bgfx_encoder_set_sample_mask ] ---

    /** {@code void bgfx_encoder_set_sample_mask(bgfx_encoder_t * _this, uint32_t _mask)} */
    public static void bgfx_encoder_set_sample_mask(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint32_t") int _mask) {
        $.encoder_set_sample_mask(_this, _mask);
    }

    // --- [ bgfx_encoder_set_scissor ] ---

    /** {@code uint16_t bgfx_encoder_set_scissor(bgfx_encoder_t * _this, uint16_t _x, uint16_t _y, uint16_t _width, uint16_t _height)} */
    public static @NativeType("uint16_t") short bgfx_encoder_set_scissor(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint16_t") int _x, @NativeType("uint16_t") int _y, @NativeType("uint16_t") int _width, @NativeType("uint16_t") int _height) {
        return $.encoder_set_scissor(_this, (short)_x, (short)_y, (short)_width, (short)_height);
    }

    // --- [ bgfx_encoder_set_scissor_cached ] ---

    /** {@code void bgfx_encoder_set_scissor_cached(bgfx_encoder_t * _this, uint16_t _cache)} */
    public static void bgfx_encoder_set_scissor_cached(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint16_t") int _cache) {
        $.encoder_set_scissor_cached(_this, (short)_cache);
    }

    // --- [ bgfx_encoder_set_depth_control ] ---

    /** {@code uint16_t bgfx_encoder_set_depth_control(bgfx_encoder_t * _this, int32_t _constant, float _slopeScale, float _clamp, bool _depthClamp)} */
    public static @NativeType("uint16_t") short bgfx_encoder_set_depth_control(@NativeType("bgfx_encoder_t *") long _this, @NativeType("int32_t") int _constant, float _slopeScale, float _clamp, @NativeType("bool") boolean _depthClamp) {
        return $.encoder_set_depth_control(_this, _constant, _slopeScale, _clamp, _depthClamp);
    }

    // --- [ bgfx_encoder_set_depth_control_cached ] ---

    /** {@code void bgfx_encoder_set_depth_control_cached(bgfx_encoder_t * _this, uint16_t _cache)} */
    public static void bgfx_encoder_set_depth_control_cached(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint16_t") int _cache) {
        $.encoder_set_depth_control_cached(_this, (short)_cache);
    }

    // --- [ bgfx_encoder_set_transform ] ---

    /** {@code uint32_t bgfx_encoder_set_transform(bgfx_encoder_t * _this, void const * _mtx, uint16_t _num)} */
    public static @NativeType("uint32_t") int bgfx_encoder_set_transform(@NativeType("bgfx_encoder_t *") long _this, @NativeType("void const *") ByteBuffer _mtx) {
        return $.encoder_set_transform(_this, memAddress(_mtx), (short)(_mtx.remaining() >> 6));
    }

    /** {@code uint32_t bgfx_encoder_set_transform(bgfx_encoder_t * _this, void const * _mtx, uint16_t _num)} */
    public static @NativeType("uint32_t") int bgfx_encoder_set_transform(@NativeType("bgfx_encoder_t *") long _this, @NativeType("void const *") FloatBuffer _mtx) {
        return $.encoder_set_transform(_this, memAddress(_mtx), (short)(_mtx.remaining() >> 4));
    }

    // --- [ bgfx_encoder_set_transform_cached ] ---

    /** {@code void bgfx_encoder_set_transform_cached(bgfx_encoder_t * _this, uint32_t _cache, uint16_t _num)} */
    public static void bgfx_encoder_set_transform_cached(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint32_t") int _cache, @NativeType("uint16_t") int _num) {
        $.encoder_set_transform_cached(_this, _cache, (short)_num);
    }

    // --- [ bgfx_encoder_alloc_transform ] ---

    /** {@code uint32_t bgfx_encoder_alloc_transform(bgfx_encoder_t * _this, bgfx_transform_t * _transform, uint16_t _num)} */
    public static @NativeType("uint32_t") int bgfx_encoder_alloc_transform(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_transform_t *") BGFXTransform _transform, @NativeType("uint16_t") int _num) {
        return $.encoder_alloc_transform(_this, _transform.address(), (short)_num);
    }

    // --- [ bgfx_encoder_set_uniform ] ---

    /** {@code void bgfx_encoder_set_uniform(bgfx_encoder_t * _this, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_encoder_set_uniform(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") ByteBuffer _value, @NativeType("uint16_t") int _num) {
        $.encoder_set_uniform(_this, _handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_encoder_set_uniform(bgfx_encoder_t * _this, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_encoder_set_uniform(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") ShortBuffer _value, @NativeType("uint16_t") int _num) {
        $.encoder_set_uniform(_this, _handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_encoder_set_uniform(bgfx_encoder_t * _this, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_encoder_set_uniform(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") IntBuffer _value, @NativeType("uint16_t") int _num) {
        $.encoder_set_uniform(_this, _handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_encoder_set_uniform(bgfx_encoder_t * _this, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_encoder_set_uniform(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") LongBuffer _value, @NativeType("uint16_t") int _num) {
        $.encoder_set_uniform(_this, _handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_encoder_set_uniform(bgfx_encoder_t * _this, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_encoder_set_uniform(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") FloatBuffer _value, @NativeType("uint16_t") int _num) {
        $.encoder_set_uniform(_this, _handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_encoder_set_uniform(bgfx_encoder_t * _this, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_encoder_set_uniform(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") DoubleBuffer _value, @NativeType("uint16_t") int _num) {
        $.encoder_set_uniform(_this, _handle, memAddress(_value), (short)_num);
    }

    // --- [ bgfx_encoder_set_uniform_ref ] ---

    /** {@code void bgfx_encoder_set_uniform_ref(bgfx_encoder_t * _this, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_encoder_set_uniform_ref(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") ByteBuffer _value, @NativeType("uint16_t") int _num) {
        $.encoder_set_uniform_ref(_this, _handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_encoder_set_uniform_ref(bgfx_encoder_t * _this, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_encoder_set_uniform_ref(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") ShortBuffer _value, @NativeType("uint16_t") int _num) {
        $.encoder_set_uniform_ref(_this, _handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_encoder_set_uniform_ref(bgfx_encoder_t * _this, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_encoder_set_uniform_ref(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") IntBuffer _value, @NativeType("uint16_t") int _num) {
        $.encoder_set_uniform_ref(_this, _handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_encoder_set_uniform_ref(bgfx_encoder_t * _this, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_encoder_set_uniform_ref(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") LongBuffer _value, @NativeType("uint16_t") int _num) {
        $.encoder_set_uniform_ref(_this, _handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_encoder_set_uniform_ref(bgfx_encoder_t * _this, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_encoder_set_uniform_ref(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") FloatBuffer _value, @NativeType("uint16_t") int _num) {
        $.encoder_set_uniform_ref(_this, _handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_encoder_set_uniform_ref(bgfx_encoder_t * _this, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_encoder_set_uniform_ref(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") DoubleBuffer _value, @NativeType("uint16_t") int _num) {
        $.encoder_set_uniform_ref(_this, _handle, memAddress(_value), (short)_num);
    }

    // --- [ bgfx_set_view_uniform ] ---

    /** {@code void bgfx_set_view_uniform(bgfx_view_id_t _id, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_view_uniform(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") ByteBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_view_uniform((short)_id, _handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_view_uniform(bgfx_view_id_t _id, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_view_uniform(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") ShortBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_view_uniform((short)_id, _handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_view_uniform(bgfx_view_id_t _id, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_view_uniform(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") IntBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_view_uniform((short)_id, _handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_view_uniform(bgfx_view_id_t _id, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_view_uniform(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") LongBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_view_uniform((short)_id, _handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_view_uniform(bgfx_view_id_t _id, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_view_uniform(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") FloatBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_view_uniform((short)_id, _handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_view_uniform(bgfx_view_id_t _id, bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_view_uniform(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") DoubleBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_view_uniform((short)_id, _handle, memAddress(_value), (short)_num);
    }

    // --- [ bgfx_set_frame_uniform ] ---

    /** {@code void bgfx_set_frame_uniform(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_frame_uniform(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") ByteBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_frame_uniform(_handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_frame_uniform(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_frame_uniform(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") ShortBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_frame_uniform(_handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_frame_uniform(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_frame_uniform(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") IntBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_frame_uniform(_handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_frame_uniform(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_frame_uniform(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") LongBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_frame_uniform(_handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_frame_uniform(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_frame_uniform(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") FloatBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_frame_uniform(_handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_frame_uniform(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_frame_uniform(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") DoubleBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_frame_uniform(_handle, memAddress(_value), (short)_num);
    }

    // --- [ bgfx_encoder_set_index_buffer ] ---

    /** {@code void bgfx_encoder_set_index_buffer(bgfx_encoder_t * _this, bgfx_index_buffer_handle_t _handle, uint32_t _firstIndex, uint32_t _numIndices)} */
    public static void bgfx_encoder_set_index_buffer(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_index_buffer_handle_t") short _handle, @NativeType("uint32_t") int _firstIndex, @NativeType("uint32_t") int _numIndices) {
        $.encoder_set_index_buffer(_this, _handle, _firstIndex, _numIndices);
    }

    // --- [ bgfx_encoder_set_dynamic_index_buffer ] ---

    /** {@code void bgfx_encoder_set_dynamic_index_buffer(bgfx_encoder_t * _this, bgfx_dynamic_index_buffer_handle_t _handle, uint32_t _firstIndex, uint32_t _numIndices)} */
    public static void bgfx_encoder_set_dynamic_index_buffer(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_dynamic_index_buffer_handle_t") short _handle, @NativeType("uint32_t") int _firstIndex, @NativeType("uint32_t") int _numIndices) {
        $.encoder_set_dynamic_index_buffer(_this, _handle, _firstIndex, _numIndices);
    }

    // --- [ bgfx_encoder_set_transient_index_buffer ] ---

    /** {@code void bgfx_encoder_set_transient_index_buffer(bgfx_encoder_t * _this, bgfx_transient_index_buffer_t const * _tib, uint32_t _firstIndex, uint32_t _numIndices)} */
    public static void nbgfx_encoder_set_transient_index_buffer(long _this, long _tib, int _firstIndex, int _numIndices) {
        if (CHECKS) {
            BGFXTransientIndexBuffer.validate(_tib);
        }
        $.encoder_set_transient_index_buffer(_this, _tib, _firstIndex, _numIndices);
    }

    /** {@code void bgfx_encoder_set_transient_index_buffer(bgfx_encoder_t * _this, bgfx_transient_index_buffer_t const * _tib, uint32_t _firstIndex, uint32_t _numIndices)} */
    public static void bgfx_encoder_set_transient_index_buffer(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_transient_index_buffer_t const *") BGFXTransientIndexBuffer _tib, @NativeType("uint32_t") int _firstIndex, @NativeType("uint32_t") int _numIndices) {
        nbgfx_encoder_set_transient_index_buffer(_this, _tib.address(), _firstIndex, _numIndices);
    }

    // --- [ bgfx_encoder_set_vertex_buffer ] ---

    /** {@code void bgfx_encoder_set_vertex_buffer(bgfx_encoder_t * _this, uint8_t _stream, bgfx_vertex_buffer_handle_t _handle, uint32_t _startVertex, uint32_t _numVertices)} */
    public static void bgfx_encoder_set_vertex_buffer(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint8_t") int _stream, @NativeType("bgfx_vertex_buffer_handle_t") short _handle, @NativeType("uint32_t") int _startVertex, @NativeType("uint32_t") int _numVertices) {
        $.encoder_set_vertex_buffer(_this, (byte)_stream, _handle, _startVertex, _numVertices);
    }

    // --- [ bgfx_encoder_set_vertex_buffer_with_layout ] ---

    /** {@code void bgfx_encoder_set_vertex_buffer_with_layout(bgfx_encoder_t * _this, uint8_t _stream, bgfx_vertex_buffer_handle_t _handle, uint32_t _startVertex, uint32_t _numVertices, bgfx_vertex_layout_handle_t _layoutHandle)} */
    public static void bgfx_encoder_set_vertex_buffer_with_layout(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint8_t") int _stream, @NativeType("bgfx_vertex_buffer_handle_t") short _handle, @NativeType("uint32_t") int _startVertex, @NativeType("uint32_t") int _numVertices, @NativeType("bgfx_vertex_layout_handle_t") short _layoutHandle) {
        $.encoder_set_vertex_buffer_with_layout(_this, (byte)_stream, _handle, _startVertex, _numVertices, _layoutHandle);
    }

    // --- [ bgfx_encoder_set_dynamic_vertex_buffer ] ---

    /** {@code void bgfx_encoder_set_dynamic_vertex_buffer(bgfx_encoder_t * _this, uint8_t _stream, bgfx_dynamic_vertex_buffer_handle_t _handle, uint32_t _startVertex, uint32_t _numVertices)} */
    public static void bgfx_encoder_set_dynamic_vertex_buffer(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint8_t") int _stream, @NativeType("bgfx_dynamic_vertex_buffer_handle_t") short _handle, @NativeType("uint32_t") int _startVertex, @NativeType("uint32_t") int _numVertices) {
        $.encoder_set_dynamic_vertex_buffer(_this, (byte)_stream, _handle, _startVertex, _numVertices);
    }

    // --- [ bgfx_encoder_set_dynamic_vertex_buffer_with_layout ] ---

    /** {@code void bgfx_encoder_set_dynamic_vertex_buffer_with_layout(bgfx_encoder_t * _this, uint8_t _stream, bgfx_dynamic_vertex_buffer_handle_t _handle, uint32_t _startVertex, uint32_t _numVertices, bgfx_vertex_layout_handle_t _layoutHandle)} */
    public static void bgfx_encoder_set_dynamic_vertex_buffer_with_layout(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint8_t") int _stream, @NativeType("bgfx_dynamic_vertex_buffer_handle_t") short _handle, @NativeType("uint32_t") int _startVertex, @NativeType("uint32_t") int _numVertices, @NativeType("bgfx_vertex_layout_handle_t") short _layoutHandle) {
        $.encoder_set_dynamic_vertex_buffer_with_layout(_this, (byte)_stream, _handle, _startVertex, _numVertices, _layoutHandle);
    }

    // --- [ bgfx_encoder_set_transient_vertex_buffer ] ---

    /** {@code void bgfx_encoder_set_transient_vertex_buffer(bgfx_encoder_t * _this, uint8_t _stream, bgfx_transient_vertex_buffer_t const * _tvb, uint32_t _startVertex, uint32_t _numVertices)} */
    public static void nbgfx_encoder_set_transient_vertex_buffer(long _this, byte _stream, long _tvb, int _startVertex, int _numVertices) {
        if (CHECKS) {
            BGFXTransientVertexBuffer.validate(_tvb);
        }
        $.encoder_set_transient_vertex_buffer(_this, _stream, _tvb, _startVertex, _numVertices);
    }

    /** {@code void bgfx_encoder_set_transient_vertex_buffer(bgfx_encoder_t * _this, uint8_t _stream, bgfx_transient_vertex_buffer_t const * _tvb, uint32_t _startVertex, uint32_t _numVertices)} */
    public static void bgfx_encoder_set_transient_vertex_buffer(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint8_t") int _stream, @NativeType("bgfx_transient_vertex_buffer_t const *") BGFXTransientVertexBuffer _tvb, @NativeType("uint32_t") int _startVertex, @NativeType("uint32_t") int _numVertices) {
        nbgfx_encoder_set_transient_vertex_buffer(_this, (byte)_stream, _tvb.address(), _startVertex, _numVertices);
    }

    // --- [ bgfx_encoder_set_transient_vertex_buffer_with_layout ] ---

    /** {@code void bgfx_encoder_set_transient_vertex_buffer_with_layout(bgfx_encoder_t * _this, uint8_t _stream, bgfx_transient_vertex_buffer_t const * _tvb, uint32_t _startVertex, uint32_t _numVertices, bgfx_vertex_layout_handle_t _layoutHandle)} */
    public static void nbgfx_encoder_set_transient_vertex_buffer_with_layout(long _this, byte _stream, long _tvb, int _startVertex, int _numVertices, short _layoutHandle) {
        if (CHECKS) {
            BGFXTransientVertexBuffer.validate(_tvb);
        }
        $.encoder_set_transient_vertex_buffer_with_layout(_this, _stream, _tvb, _startVertex, _numVertices, _layoutHandle);
    }

    /** {@code void bgfx_encoder_set_transient_vertex_buffer_with_layout(bgfx_encoder_t * _this, uint8_t _stream, bgfx_transient_vertex_buffer_t const * _tvb, uint32_t _startVertex, uint32_t _numVertices, bgfx_vertex_layout_handle_t _layoutHandle)} */
    public static void bgfx_encoder_set_transient_vertex_buffer_with_layout(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint8_t") int _stream, @NativeType("bgfx_transient_vertex_buffer_t const *") BGFXTransientVertexBuffer _tvb, @NativeType("uint32_t") int _startVertex, @NativeType("uint32_t") int _numVertices, @NativeType("bgfx_vertex_layout_handle_t") short _layoutHandle) {
        nbgfx_encoder_set_transient_vertex_buffer_with_layout(_this, (byte)_stream, _tvb.address(), _startVertex, _numVertices, _layoutHandle);
    }

    // --- [ bgfx_encoder_set_vertex_count ] ---

    /** {@code void bgfx_encoder_set_vertex_count(bgfx_encoder_t * _this, uint32_t _numVertices)} */
    public static void bgfx_encoder_set_vertex_count(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint32_t") int _numVertices) {
        $.encoder_set_vertex_count(_this, _numVertices);
    }

    // --- [ bgfx_encoder_set_instance_data_buffer ] ---

    /** {@code void bgfx_encoder_set_instance_data_buffer(bgfx_encoder_t * _this, bgfx_instance_data_buffer_t const * _idb, uint32_t _start, uint32_t _num)} */
    public static void nbgfx_encoder_set_instance_data_buffer(long _this, long _idb, int _start, int _num) {
        if (CHECKS) {
            BGFXInstanceDataBuffer.validate(_idb);
        }
        $.encoder_set_instance_data_buffer(_this, _idb, _start, _num);
    }

    /** {@code void bgfx_encoder_set_instance_data_buffer(bgfx_encoder_t * _this, bgfx_instance_data_buffer_t const * _idb, uint32_t _start, uint32_t _num)} */
    public static void bgfx_encoder_set_instance_data_buffer(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_instance_data_buffer_t const *") BGFXInstanceDataBuffer _idb, @NativeType("uint32_t") int _start, @NativeType("uint32_t") int _num) {
        nbgfx_encoder_set_instance_data_buffer(_this, _idb.address(), _start, _num);
    }

    // --- [ bgfx_encoder_set_instance_data_from_vertex_buffer ] ---

    /** {@code void bgfx_encoder_set_instance_data_from_vertex_buffer(bgfx_encoder_t * _this, bgfx_vertex_buffer_handle_t _handle, uint32_t _start, uint32_t _num)} */
    public static void bgfx_encoder_set_instance_data_from_vertex_buffer(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_vertex_buffer_handle_t") short _handle, @NativeType("uint32_t") int _start, @NativeType("uint32_t") int _num) {
        $.encoder_set_instance_data_from_vertex_buffer(_this, _handle, _start, _num);
    }

    // --- [ bgfx_encoder_set_instance_data_from_dynamic_vertex_buffer ] ---

    /** {@code void bgfx_encoder_set_instance_data_from_dynamic_vertex_buffer(bgfx_encoder_t * _this, bgfx_dynamic_vertex_buffer_handle_t _handle, uint32_t _start, uint32_t _num)} */
    public static void bgfx_encoder_set_instance_data_from_dynamic_vertex_buffer(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_dynamic_vertex_buffer_handle_t") short _handle, @NativeType("uint32_t") int _start, @NativeType("uint32_t") int _num) {
        $.encoder_set_instance_data_from_dynamic_vertex_buffer(_this, _handle, _start, _num);
    }

    // --- [ bgfx_encoder_set_instance_count ] ---

    /** {@code void bgfx_encoder_set_instance_count(bgfx_encoder_t * _this, uint32_t _numInstances)} */
    public static void bgfx_encoder_set_instance_count(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint32_t") int _numInstances) {
        $.encoder_set_instance_count(_this, _numInstances);
    }

    // --- [ bgfx_encoder_set_texture ] ---

    /** {@code void bgfx_encoder_set_texture(bgfx_encoder_t * _this, uint8_t _stage, bgfx_uniform_handle_t _sampler, bgfx_texture_handle_t _handle, uint32_t _flags)} */
    public static void bgfx_encoder_set_texture(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint8_t") int _stage, @NativeType("bgfx_uniform_handle_t") short _sampler, @NativeType("bgfx_texture_handle_t") short _handle, @NativeType("uint32_t") int _flags) {
        $.encoder_set_texture(_this, (byte)_stage, _sampler, _handle, _flags);
    }

    // --- [ bgfx_encoder_set_texture_view ] ---

    /** {@code void bgfx_encoder_set_texture_view(bgfx_encoder_t * _this, uint8_t _stage, bgfx_uniform_handle_t _sampler, bgfx_texture_handle_t _handle, uint16_t _firstLayer, uint16_t _numLayers, uint8_t _firstMip, uint8_t _numMips, uint32_t _flags, uint8_t _lodMin, uint8_t _lodMax)} */
    public static void bgfx_encoder_set_texture_view(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint8_t") int _stage, @NativeType("bgfx_uniform_handle_t") short _sampler, @NativeType("bgfx_texture_handle_t") short _handle, @NativeType("uint16_t") int _firstLayer, @NativeType("uint16_t") int _numLayers, @NativeType("uint8_t") int _firstMip, @NativeType("uint8_t") int _numMips, @NativeType("uint32_t") int _flags, @NativeType("uint8_t") int _lodMin, @NativeType("uint8_t") int _lodMax) {
        $.encoder_set_texture_view(_this, (byte)_stage, _sampler, _handle, (short)_firstLayer, (short)_numLayers, (byte)_firstMip, (byte)_numMips, _flags, (byte)_lodMin, (byte)_lodMax);
    }

    // --- [ bgfx_encoder_touch ] ---

    /** {@code void bgfx_encoder_touch(bgfx_encoder_t * _this, bgfx_view_id_t _id)} */
    public static void bgfx_encoder_touch(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_view_id_t") int _id) {
        $.encoder_touch(_this, (short)_id);
    }

    // --- [ bgfx_encoder_submit ] ---

    /** {@code void bgfx_encoder_submit(bgfx_encoder_t * _this, bgfx_view_id_t _id, bgfx_program_handle_t _handle, uint32_t _depth, uint8_t _flags)} */
    public static void bgfx_encoder_submit(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_program_handle_t") short _handle, @NativeType("uint32_t") int _depth, @NativeType("uint8_t") int _flags) {
        $.encoder_submit(_this, (short)_id, _handle, _depth, (byte)_flags);
    }

    // --- [ bgfx_encoder_submit_occlusion_query ] ---

    /** {@code void bgfx_encoder_submit_occlusion_query(bgfx_encoder_t * _this, bgfx_view_id_t _id, bgfx_program_handle_t _program, bgfx_occlusion_query_handle_t _occlusionQuery, uint32_t _depth, uint8_t _flags)} */
    public static void bgfx_encoder_submit_occlusion_query(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_program_handle_t") short _program, @NativeType("bgfx_occlusion_query_handle_t") short _occlusionQuery, @NativeType("uint32_t") int _depth, @NativeType("uint8_t") int _flags) {
        $.encoder_submit_occlusion_query(_this, (short)_id, _program, _occlusionQuery, _depth, (byte)_flags);
    }

    // --- [ bgfx_encoder_submit_indirect ] ---

    /** {@code void bgfx_encoder_submit_indirect(bgfx_encoder_t * _this, bgfx_view_id_t _id, bgfx_program_handle_t _handle, bgfx_indirect_buffer_handle_t _indirectHandle, uint32_t _start, uint32_t _num, uint32_t _depth, uint8_t _flags)} */
    public static void bgfx_encoder_submit_indirect(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_program_handle_t") short _handle, @NativeType("bgfx_indirect_buffer_handle_t") short _indirectHandle, @NativeType("uint32_t") int _start, @NativeType("uint32_t") int _num, @NativeType("uint32_t") int _depth, @NativeType("uint8_t") int _flags) {
        $.encoder_submit_indirect(_this, (short)_id, _handle, _indirectHandle, _start, _num, _depth, (byte)_flags);
    }

    // --- [ bgfx_encoder_submit_indirect_count ] ---

    /** {@code void bgfx_encoder_submit_indirect_count(bgfx_encoder_t * _this, bgfx_view_id_t _id, bgfx_program_handle_t _program, bgfx_indirect_buffer_handle_t _indirectHandle, uint32_t _start, bgfx_index_buffer_handle_t _numHandle, uint32_t _numIndex, uint32_t _numMax, uint32_t _depth, uint8_t _flags)} */
    public static void bgfx_encoder_submit_indirect_count(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_program_handle_t") short _program, @NativeType("bgfx_indirect_buffer_handle_t") short _indirectHandle, @NativeType("uint32_t") int _start, @NativeType("bgfx_index_buffer_handle_t") short _numHandle, @NativeType("uint32_t") int _numIndex, @NativeType("uint32_t") int _numMax, @NativeType("uint32_t") int _depth, @NativeType("uint8_t") int _flags) {
        $.encoder_submit_indirect_count(_this, (short)_id, _program, _indirectHandle, _start, _numHandle, _numIndex, _numMax, _depth, (byte)_flags);
    }

    // --- [ bgfx_encoder_set_compute_index_buffer ] ---

    /** {@code void bgfx_encoder_set_compute_index_buffer(bgfx_encoder_t * _this, uint8_t _stage, bgfx_index_buffer_handle_t _handle, bgfx_access_t _access, uint32_t _offset, uint32_t _size)} */
    public static void bgfx_encoder_set_compute_index_buffer(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint8_t") int _stage, @NativeType("bgfx_index_buffer_handle_t") short _handle, @NativeType("bgfx_access_t") int _access, @NativeType("uint32_t") int _offset, @NativeType("uint32_t") int _size) {
        $.encoder_set_compute_index_buffer(_this, (byte)_stage, _handle, _access, _offset, _size);
    }

    // --- [ bgfx_encoder_set_compute_vertex_buffer ] ---

    /** {@code void bgfx_encoder_set_compute_vertex_buffer(bgfx_encoder_t * _this, uint8_t _stage, bgfx_vertex_buffer_handle_t _handle, bgfx_access_t _access, uint32_t _offset, uint32_t _size)} */
    public static void bgfx_encoder_set_compute_vertex_buffer(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint8_t") int _stage, @NativeType("bgfx_vertex_buffer_handle_t") short _handle, @NativeType("bgfx_access_t") int _access, @NativeType("uint32_t") int _offset, @NativeType("uint32_t") int _size) {
        $.encoder_set_compute_vertex_buffer(_this, (byte)_stage, _handle, _access, _offset, _size);
    }

    // --- [ bgfx_encoder_set_compute_dynamic_index_buffer ] ---

    /** {@code void bgfx_encoder_set_compute_dynamic_index_buffer(bgfx_encoder_t * _this, uint8_t _stage, bgfx_dynamic_index_buffer_handle_t _handle, bgfx_access_t _access, uint32_t _offset, uint32_t _size)} */
    public static void bgfx_encoder_set_compute_dynamic_index_buffer(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint8_t") int _stage, @NativeType("bgfx_dynamic_index_buffer_handle_t") short _handle, @NativeType("bgfx_access_t") int _access, @NativeType("uint32_t") int _offset, @NativeType("uint32_t") int _size) {
        $.encoder_set_compute_dynamic_index_buffer(_this, (byte)_stage, _handle, _access, _offset, _size);
    }

    // --- [ bgfx_encoder_set_compute_dynamic_vertex_buffer ] ---

    /** {@code void bgfx_encoder_set_compute_dynamic_vertex_buffer(bgfx_encoder_t * _this, uint8_t _stage, bgfx_dynamic_vertex_buffer_handle_t _handle, bgfx_access_t _access, uint32_t _offset, uint32_t _size)} */
    public static void bgfx_encoder_set_compute_dynamic_vertex_buffer(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint8_t") int _stage, @NativeType("bgfx_dynamic_vertex_buffer_handle_t") short _handle, @NativeType("bgfx_access_t") int _access, @NativeType("uint32_t") int _offset, @NativeType("uint32_t") int _size) {
        $.encoder_set_compute_dynamic_vertex_buffer(_this, (byte)_stage, _handle, _access, _offset, _size);
    }

    // --- [ bgfx_encoder_set_compute_indirect_buffer ] ---

    /** {@code void bgfx_encoder_set_compute_indirect_buffer(bgfx_encoder_t * _this, uint8_t _stage, bgfx_indirect_buffer_handle_t _handle, bgfx_access_t _access)} */
    public static void bgfx_encoder_set_compute_indirect_buffer(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint8_t") int _stage, @NativeType("bgfx_indirect_buffer_handle_t") short _handle, @NativeType("bgfx_access_t") int _access) {
        $.encoder_set_compute_indirect_buffer(_this, (byte)_stage, _handle, _access);
    }

    // --- [ bgfx_encoder_set_image ] ---

    /** {@code void bgfx_encoder_set_image(bgfx_encoder_t * _this, uint8_t _stage, bgfx_texture_handle_t _handle, uint8_t _mip, bgfx_access_t _access, bgfx_texture_format_t _format)} */
    public static void bgfx_encoder_set_image(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint8_t") int _stage, @NativeType("bgfx_texture_handle_t") short _handle, @NativeType("uint8_t") int _mip, @NativeType("bgfx_access_t") int _access, @NativeType("bgfx_texture_format_t") int _format) {
        $.encoder_set_image(_this, (byte)_stage, _handle, (byte)_mip, _access, _format);
    }

    // --- [ bgfx_encoder_set_image_view ] ---

    /** {@code void bgfx_encoder_set_image_view(bgfx_encoder_t * _this, uint8_t _stage, bgfx_texture_handle_t _handle, uint16_t _firstLayer, uint16_t _numLayers, uint8_t _mip, bgfx_access_t _access, bgfx_texture_format_t _format)} */
    public static void bgfx_encoder_set_image_view(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint8_t") int _stage, @NativeType("bgfx_texture_handle_t") short _handle, @NativeType("uint16_t") int _firstLayer, @NativeType("uint16_t") int _numLayers, @NativeType("uint8_t") int _mip, @NativeType("bgfx_access_t") int _access, @NativeType("bgfx_texture_format_t") int _format) {
        $.encoder_set_image_view(_this, (byte)_stage, _handle, (short)_firstLayer, (short)_numLayers, (byte)_mip, _access, _format);
    }

    // --- [ bgfx_encoder_dispatch ] ---

    /** {@code void bgfx_encoder_dispatch(bgfx_encoder_t * _this, bgfx_view_id_t _id, bgfx_program_handle_t _handle, uint32_t _numX, uint32_t _numY, uint32_t _numZ, uint8_t _flags)} */
    public static void bgfx_encoder_dispatch(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_program_handle_t") short _handle, @NativeType("uint32_t") int _numX, @NativeType("uint32_t") int _numY, @NativeType("uint32_t") int _numZ, @NativeType("uint8_t") int _flags) {
        $.encoder_dispatch(_this, (short)_id, _handle, _numX, _numY, _numZ, (byte)_flags);
    }

    // --- [ bgfx_encoder_dispatch_indirect ] ---

    /** {@code void bgfx_encoder_dispatch_indirect(bgfx_encoder_t * _this, bgfx_view_id_t _id, bgfx_program_handle_t _handle, bgfx_indirect_buffer_handle_t _indirectHandle, uint32_t _start, uint32_t _num, uint8_t _flags)} */
    public static void bgfx_encoder_dispatch_indirect(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_program_handle_t") short _handle, @NativeType("bgfx_indirect_buffer_handle_t") short _indirectHandle, @NativeType("uint32_t") int _start, @NativeType("uint32_t") int _num, @NativeType("uint8_t") int _flags) {
        $.encoder_dispatch_indirect(_this, (short)_id, _handle, _indirectHandle, _start, _num, (byte)_flags);
    }

    // --- [ bgfx_encoder_discard ] ---

    /** {@code void bgfx_encoder_discard(bgfx_encoder_t * _this, uint8_t _flags)} */
    public static void bgfx_encoder_discard(@NativeType("bgfx_encoder_t *") long _this, @NativeType("uint8_t") int _flags) {
        $.encoder_discard(_this, (byte)_flags);
    }

    // --- [ bgfx_encoder_blit ] ---

    /** {@code void bgfx_encoder_blit(bgfx_encoder_t * _this, bgfx_view_id_t _id, bgfx_texture_region_t const * _dst, bgfx_texture_region_t const * _src)} */
    public static void bgfx_encoder_blit(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_texture_region_t const *") BGFXTextureRegion _dst, @NativeType("bgfx_texture_region_t const *") BGFXTextureRegion _src) {
        $.encoder_blit(_this, (short)_id, _dst.address(), _src.address());
    }

    // --- [ bgfx_encoder_blit_buffer ] ---

    /** {@code void bgfx_encoder_blit_buffer(bgfx_encoder_t * _this, bgfx_view_id_t _id, bgfx_buffer_region_t const * _dst, bgfx_buffer_region_t const * _src)} */
    public static void bgfx_encoder_blit_buffer(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_buffer_region_t const *") BGFXBufferRegion _dst, @NativeType("bgfx_buffer_region_t const *") BGFXBufferRegion _src) {
        $.encoder_blit_buffer(_this, (short)_id, _dst.address(), _src.address());
    }

    // --- [ bgfx_encoder_blit_to_buffer ] ---

    /** {@code void bgfx_encoder_blit_to_buffer(bgfx_encoder_t * _this, bgfx_view_id_t _id, bgfx_buffer_region_t const * _dst, bgfx_texture_region_t const * _src)} */
    public static void bgfx_encoder_blit_to_buffer(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_buffer_region_t const *") BGFXBufferRegion _dst, @NativeType("bgfx_texture_region_t const *") BGFXTextureRegion _src) {
        $.encoder_blit_to_buffer(_this, (short)_id, _dst.address(), _src.address());
    }

    // --- [ bgfx_encoder_blit_from_buffer ] ---

    /** {@code void bgfx_encoder_blit_from_buffer(bgfx_encoder_t * _this, bgfx_view_id_t _id, bgfx_texture_region_t const * _dst, bgfx_buffer_region_t const * _src)} */
    public static void bgfx_encoder_blit_from_buffer(@NativeType("bgfx_encoder_t *") long _this, @NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_texture_region_t const *") BGFXTextureRegion _dst, @NativeType("bgfx_buffer_region_t const *") BGFXBufferRegion _src) {
        $.encoder_blit_from_buffer(_this, (short)_id, _dst.address(), _src.address());
    }

    // --- [ bgfx_request_screen_shot ] ---

    /** {@code void bgfx_request_screen_shot(bgfx_frame_buffer_handle_t _handle, char const * _filePath)} */
    public static void bgfx_request_screen_shot(@NativeType("bgfx_frame_buffer_handle_t") short _handle, @NativeType("char const *") ByteBuffer _filePath) {
        if (CHECKS) {
            checkNT1(_filePath);
        }
        $.request_screen_shot(_handle, memAddress(_filePath));
    }

    /** {@code void bgfx_request_screen_shot(bgfx_frame_buffer_handle_t _handle, char const * _filePath)} */
    public static void bgfx_request_screen_shot(@NativeType("bgfx_frame_buffer_handle_t") short _handle, @NativeType("char const *") CharSequence _filePath) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(_filePath, true);
            var _filePathEncoded = stack.getPointerAddress();
            $.request_screen_shot(_handle, _filePathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ bgfx_set_marker ] ---

    /** {@code void bgfx_set_marker(char const * _name, int32_t _len)} */
    public static void bgfx_set_marker(@NativeType("char const *") ByteBuffer _name) {
        $.set_marker(memAddress(_name), _name.remaining());
    }

    /** {@code void bgfx_set_marker(char const * _name, int32_t _len)} */
    public static void bgfx_set_marker(@NativeType("char const *") CharSequence _name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var _nameEncodedLength = stack.nASCII(_name, false);
            var _nameEncoded = stack.getPointerAddress();
            $.set_marker(_nameEncoded, _nameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ bgfx_set_state ] ---

    /** {@code void bgfx_set_state(uint64_t _state, uint32_t _rgba)} */
    public static void bgfx_set_state(@NativeType("uint64_t") long _state, @NativeType("uint32_t") int _rgba) {
        $.set_state(_state, _rgba);
    }

    // --- [ bgfx_set_condition ] ---

    /** {@code void bgfx_set_condition(bgfx_occlusion_query_handle_t _handle, bool _visible)} */
    public static void bgfx_set_condition(@NativeType("bgfx_occlusion_query_handle_t") short _handle, @NativeType("bool") boolean _visible) {
        $.set_condition(_handle, _visible);
    }

    // --- [ bgfx_set_stencil ] ---

    /** {@code void bgfx_set_stencil(uint32_t _fstencil, uint32_t _bstencil)} */
    public static void bgfx_set_stencil(@NativeType("uint32_t") int _fstencil, @NativeType("uint32_t") int _bstencil) {
        $.set_stencil(_fstencil, _bstencil);
    }

    // --- [ bgfx_set_sample_mask ] ---

    /** {@code void bgfx_set_sample_mask(uint32_t _mask)} */
    public static void bgfx_set_sample_mask(@NativeType("uint32_t") int _mask) {
        $.set_sample_mask(_mask);
    }

    // --- [ bgfx_set_scissor ] ---

    /** {@code uint16_t bgfx_set_scissor(uint16_t _x, uint16_t _y, uint16_t _width, uint16_t _height)} */
    public static @NativeType("uint16_t") short bgfx_set_scissor(@NativeType("uint16_t") int _x, @NativeType("uint16_t") int _y, @NativeType("uint16_t") int _width, @NativeType("uint16_t") int _height) {
        return $.set_scissor((short)_x, (short)_y, (short)_width, (short)_height);
    }

    // --- [ bgfx_set_scissor_cached ] ---

    /** {@code void bgfx_set_scissor_cached(uint16_t _cache)} */
    public static void bgfx_set_scissor_cached(@NativeType("uint16_t") int _cache) {
        $.set_scissor_cached((short)_cache);
    }

    // --- [ bgfx_set_depth_control ] ---

    /** {@code uint16_t bgfx_set_depth_control(int32_t _constant, float _slopeScale, float _clamp, bool _depthClamp)} */
    public static @NativeType("uint16_t") short bgfx_set_depth_control(@NativeType("int32_t") int _constant, float _slopeScale, float _clamp, @NativeType("bool") boolean _depthClamp) {
        return $.set_depth_control(_constant, _slopeScale, _clamp, _depthClamp);
    }

    // --- [ bgfx_set_depth_control_cached ] ---

    /** {@code void bgfx_set_depth_control_cached(uint16_t _cache)} */
    public static void bgfx_set_depth_control_cached(@NativeType("uint16_t") int _cache) {
        $.set_depth_control_cached((short)_cache);
    }

    // --- [ bgfx_set_transform ] ---

    /** {@code uint32_t bgfx_set_transform(void const * _mtx, uint16_t _num)} */
    public static @NativeType("uint32_t") int bgfx_set_transform(@NativeType("void const *") ByteBuffer _mtx) {
        return $.set_transform(memAddress(_mtx), (short)(_mtx.remaining() >> 6));
    }

    /** {@code uint32_t bgfx_set_transform(void const * _mtx, uint16_t _num)} */
    public static @NativeType("uint32_t") int bgfx_set_transform(@NativeType("void const *") FloatBuffer _mtx) {
        return $.set_transform(memAddress(_mtx), (short)(_mtx.remaining() >> 4));
    }

    // --- [ bgfx_set_transform_cached ] ---

    /** {@code void bgfx_set_transform_cached(uint32_t _cache, uint16_t _num)} */
    public static void bgfx_set_transform_cached(@NativeType("uint32_t") int _cache, @NativeType("uint16_t") int _num) {
        $.set_transform_cached(_cache, (short)_num);
    }

    // --- [ bgfx_alloc_transform ] ---

    /** {@code uint32_t bgfx_alloc_transform(bgfx_transform_t * _transform, uint16_t _num)} */
    public static @NativeType("uint32_t") int bgfx_alloc_transform(@NativeType("bgfx_transform_t *") BGFXTransform _transform, @NativeType("uint16_t") int _num) {
        return $.alloc_transform(_transform.address(), (short)_num);
    }

    // --- [ bgfx_set_uniform ] ---

    /** {@code void bgfx_set_uniform(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_uniform(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") ByteBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_uniform(_handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_uniform(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_uniform(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") ShortBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_uniform(_handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_uniform(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_uniform(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") IntBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_uniform(_handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_uniform(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_uniform(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") LongBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_uniform(_handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_uniform(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_uniform(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") FloatBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_uniform(_handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_uniform(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_uniform(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") DoubleBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_uniform(_handle, memAddress(_value), (short)_num);
    }

    // --- [ bgfx_set_uniform_ref ] ---

    /** {@code void bgfx_set_uniform_ref(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_uniform_ref(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") ByteBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_uniform_ref(_handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_uniform_ref(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_uniform_ref(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") ShortBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_uniform_ref(_handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_uniform_ref(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_uniform_ref(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") IntBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_uniform_ref(_handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_uniform_ref(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_uniform_ref(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") LongBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_uniform_ref(_handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_uniform_ref(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_uniform_ref(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") FloatBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_uniform_ref(_handle, memAddress(_value), (short)_num);
    }

    /** {@code void bgfx_set_uniform_ref(bgfx_uniform_handle_t _handle, void const * _value, uint16_t _num)} */
    public static void bgfx_set_uniform_ref(@NativeType("bgfx_uniform_handle_t") short _handle, @NativeType("void const *") DoubleBuffer _value, @NativeType("uint16_t") int _num) {
        $.set_uniform_ref(_handle, memAddress(_value), (short)_num);
    }

    // --- [ bgfx_set_index_buffer ] ---

    /** {@code void bgfx_set_index_buffer(bgfx_index_buffer_handle_t _handle, uint32_t _firstIndex, uint32_t _numIndices)} */
    public static void bgfx_set_index_buffer(@NativeType("bgfx_index_buffer_handle_t") short _handle, @NativeType("uint32_t") int _firstIndex, @NativeType("uint32_t") int _numIndices) {
        $.set_index_buffer(_handle, _firstIndex, _numIndices);
    }

    // --- [ bgfx_set_dynamic_index_buffer ] ---

    /** {@code void bgfx_set_dynamic_index_buffer(bgfx_dynamic_index_buffer_handle_t _handle, uint32_t _firstIndex, uint32_t _numIndices)} */
    public static void bgfx_set_dynamic_index_buffer(@NativeType("bgfx_dynamic_index_buffer_handle_t") short _handle, @NativeType("uint32_t") int _firstIndex, @NativeType("uint32_t") int _numIndices) {
        $.set_dynamic_index_buffer(_handle, _firstIndex, _numIndices);
    }

    // --- [ bgfx_set_transient_index_buffer ] ---

    /** {@code void bgfx_set_transient_index_buffer(bgfx_transient_index_buffer_t const * _tib, uint32_t _firstIndex, uint32_t _numIndices)} */
    public static void nbgfx_set_transient_index_buffer(long _tib, int _firstIndex, int _numIndices) {
        if (CHECKS) {
            BGFXTransientIndexBuffer.validate(_tib);
        }
        $.set_transient_index_buffer(_tib, _firstIndex, _numIndices);
    }

    /** {@code void bgfx_set_transient_index_buffer(bgfx_transient_index_buffer_t const * _tib, uint32_t _firstIndex, uint32_t _numIndices)} */
    public static void bgfx_set_transient_index_buffer(@NativeType("bgfx_transient_index_buffer_t const *") BGFXTransientIndexBuffer _tib, @NativeType("uint32_t") int _firstIndex, @NativeType("uint32_t") int _numIndices) {
        nbgfx_set_transient_index_buffer(_tib.address(), _firstIndex, _numIndices);
    }

    // --- [ bgfx_set_vertex_buffer ] ---

    /** {@code void bgfx_set_vertex_buffer(uint8_t _stream, bgfx_vertex_buffer_handle_t _handle, uint32_t _startVertex, uint32_t _numVertices)} */
    public static void bgfx_set_vertex_buffer(@NativeType("uint8_t") int _stream, @NativeType("bgfx_vertex_buffer_handle_t") short _handle, @NativeType("uint32_t") int _startVertex, @NativeType("uint32_t") int _numVertices) {
        $.set_vertex_buffer((byte)_stream, _handle, _startVertex, _numVertices);
    }

    // --- [ bgfx_set_vertex_buffer_with_layout ] ---

    /** {@code void bgfx_set_vertex_buffer_with_layout(uint8_t _stream, bgfx_vertex_buffer_handle_t _handle, uint32_t _startVertex, uint32_t _numVertices, bgfx_vertex_layout_handle_t _layoutHandle)} */
    public static void bgfx_set_vertex_buffer_with_layout(@NativeType("uint8_t") int _stream, @NativeType("bgfx_vertex_buffer_handle_t") short _handle, @NativeType("uint32_t") int _startVertex, @NativeType("uint32_t") int _numVertices, @NativeType("bgfx_vertex_layout_handle_t") short _layoutHandle) {
        $.set_vertex_buffer_with_layout((byte)_stream, _handle, _startVertex, _numVertices, _layoutHandle);
    }

    // --- [ bgfx_set_dynamic_vertex_buffer ] ---

    /** {@code void bgfx_set_dynamic_vertex_buffer(uint8_t _stream, bgfx_dynamic_vertex_buffer_handle_t _handle, uint32_t _startVertex, uint32_t _numVertices)} */
    public static void bgfx_set_dynamic_vertex_buffer(@NativeType("uint8_t") int _stream, @NativeType("bgfx_dynamic_vertex_buffer_handle_t") short _handle, @NativeType("uint32_t") int _startVertex, @NativeType("uint32_t") int _numVertices) {
        $.set_dynamic_vertex_buffer((byte)_stream, _handle, _startVertex, _numVertices);
    }

    // --- [ bgfx_set_dynamic_vertex_buffer_with_layout ] ---

    /** {@code void bgfx_set_dynamic_vertex_buffer_with_layout(uint8_t _stream, bgfx_dynamic_vertex_buffer_handle_t _handle, uint32_t _startVertex, uint32_t _numVertices, bgfx_vertex_layout_handle_t _layoutHandle)} */
    public static void bgfx_set_dynamic_vertex_buffer_with_layout(@NativeType("uint8_t") int _stream, @NativeType("bgfx_dynamic_vertex_buffer_handle_t") short _handle, @NativeType("uint32_t") int _startVertex, @NativeType("uint32_t") int _numVertices, @NativeType("bgfx_vertex_layout_handle_t") short _layoutHandle) {
        $.set_dynamic_vertex_buffer_with_layout((byte)_stream, _handle, _startVertex, _numVertices, _layoutHandle);
    }

    // --- [ bgfx_set_transient_vertex_buffer ] ---

    /** {@code void bgfx_set_transient_vertex_buffer(uint8_t _stream, bgfx_transient_vertex_buffer_t const * _tvb, uint32_t _startVertex, uint32_t _numVertices)} */
    public static void nbgfx_set_transient_vertex_buffer(byte _stream, long _tvb, int _startVertex, int _numVertices) {
        if (CHECKS) {
            BGFXTransientVertexBuffer.validate(_tvb);
        }
        $.set_transient_vertex_buffer(_stream, _tvb, _startVertex, _numVertices);
    }

    /** {@code void bgfx_set_transient_vertex_buffer(uint8_t _stream, bgfx_transient_vertex_buffer_t const * _tvb, uint32_t _startVertex, uint32_t _numVertices)} */
    public static void bgfx_set_transient_vertex_buffer(@NativeType("uint8_t") int _stream, @NativeType("bgfx_transient_vertex_buffer_t const *") BGFXTransientVertexBuffer _tvb, @NativeType("uint32_t") int _startVertex, @NativeType("uint32_t") int _numVertices) {
        nbgfx_set_transient_vertex_buffer((byte)_stream, _tvb.address(), _startVertex, _numVertices);
    }

    // --- [ bgfx_set_transient_vertex_buffer_with_layout ] ---

    /** {@code void bgfx_set_transient_vertex_buffer_with_layout(uint8_t _stream, bgfx_transient_vertex_buffer_t const * _tvb, uint32_t _startVertex, uint32_t _numVertices, bgfx_vertex_layout_handle_t _layoutHandle)} */
    public static void nbgfx_set_transient_vertex_buffer_with_layout(byte _stream, long _tvb, int _startVertex, int _numVertices, short _layoutHandle) {
        if (CHECKS) {
            BGFXTransientVertexBuffer.validate(_tvb);
        }
        $.set_transient_vertex_buffer_with_layout(_stream, _tvb, _startVertex, _numVertices, _layoutHandle);
    }

    /** {@code void bgfx_set_transient_vertex_buffer_with_layout(uint8_t _stream, bgfx_transient_vertex_buffer_t const * _tvb, uint32_t _startVertex, uint32_t _numVertices, bgfx_vertex_layout_handle_t _layoutHandle)} */
    public static void bgfx_set_transient_vertex_buffer_with_layout(@NativeType("uint8_t") int _stream, @NativeType("bgfx_transient_vertex_buffer_t const *") BGFXTransientVertexBuffer _tvb, @NativeType("uint32_t") int _startVertex, @NativeType("uint32_t") int _numVertices, @NativeType("bgfx_vertex_layout_handle_t") short _layoutHandle) {
        nbgfx_set_transient_vertex_buffer_with_layout((byte)_stream, _tvb.address(), _startVertex, _numVertices, _layoutHandle);
    }

    // --- [ bgfx_set_vertex_count ] ---

    /** {@code void bgfx_set_vertex_count(uint32_t _numVertices)} */
    public static void bgfx_set_vertex_count(@NativeType("uint32_t") int _numVertices) {
        $.set_vertex_count(_numVertices);
    }

    // --- [ bgfx_set_instance_data_buffer ] ---

    /** {@code void bgfx_set_instance_data_buffer(bgfx_instance_data_buffer_t const * _idb, uint32_t _start, uint32_t _num)} */
    public static void nbgfx_set_instance_data_buffer(long _idb, int _start, int _num) {
        if (CHECKS) {
            BGFXInstanceDataBuffer.validate(_idb);
        }
        $.set_instance_data_buffer(_idb, _start, _num);
    }

    /** {@code void bgfx_set_instance_data_buffer(bgfx_instance_data_buffer_t const * _idb, uint32_t _start, uint32_t _num)} */
    public static void bgfx_set_instance_data_buffer(@NativeType("bgfx_instance_data_buffer_t const *") BGFXInstanceDataBuffer _idb, @NativeType("uint32_t") int _start, @NativeType("uint32_t") int _num) {
        nbgfx_set_instance_data_buffer(_idb.address(), _start, _num);
    }

    // --- [ bgfx_set_instance_data_from_vertex_buffer ] ---

    /** {@code void bgfx_set_instance_data_from_vertex_buffer(bgfx_vertex_buffer_handle_t _handle, uint32_t _start, uint32_t _num)} */
    public static void bgfx_set_instance_data_from_vertex_buffer(@NativeType("bgfx_vertex_buffer_handle_t") short _handle, @NativeType("uint32_t") int _start, @NativeType("uint32_t") int _num) {
        $.set_instance_data_from_vertex_buffer(_handle, _start, _num);
    }

    // --- [ bgfx_set_instance_data_from_dynamic_vertex_buffer ] ---

    /** {@code void bgfx_set_instance_data_from_dynamic_vertex_buffer(bgfx_dynamic_vertex_buffer_handle_t _handle, uint32_t _start, uint32_t _num)} */
    public static void bgfx_set_instance_data_from_dynamic_vertex_buffer(@NativeType("bgfx_dynamic_vertex_buffer_handle_t") short _handle, @NativeType("uint32_t") int _start, @NativeType("uint32_t") int _num) {
        $.set_instance_data_from_dynamic_vertex_buffer(_handle, _start, _num);
    }

    // --- [ bgfx_set_instance_count ] ---

    /** {@code void bgfx_set_instance_count(uint32_t _numInstances)} */
    public static void bgfx_set_instance_count(@NativeType("uint32_t") int _numInstances) {
        $.set_instance_count(_numInstances);
    }

    // --- [ bgfx_set_texture ] ---

    /** {@code void bgfx_set_texture(uint8_t _stage, bgfx_uniform_handle_t _sampler, bgfx_texture_handle_t _handle, uint32_t _flags)} */
    public static void bgfx_set_texture(@NativeType("uint8_t") int _stage, @NativeType("bgfx_uniform_handle_t") short _sampler, @NativeType("bgfx_texture_handle_t") short _handle, @NativeType("uint32_t") int _flags) {
        $.set_texture((byte)_stage, _sampler, _handle, _flags);
    }

    // --- [ bgfx_set_texture_view ] ---

    /** {@code void bgfx_set_texture_view(uint8_t _stage, bgfx_uniform_handle_t _sampler, bgfx_texture_handle_t _handle, uint16_t _firstLayer, uint16_t _numLayers, uint8_t _firstMip, uint8_t _numMips, uint32_t _flags, uint8_t _lodMin, uint8_t _lodMax)} */
    public static void bgfx_set_texture_view(@NativeType("uint8_t") int _stage, @NativeType("bgfx_uniform_handle_t") short _sampler, @NativeType("bgfx_texture_handle_t") short _handle, @NativeType("uint16_t") int _firstLayer, @NativeType("uint16_t") int _numLayers, @NativeType("uint8_t") int _firstMip, @NativeType("uint8_t") int _numMips, @NativeType("uint32_t") int _flags, @NativeType("uint8_t") int _lodMin, @NativeType("uint8_t") int _lodMax) {
        $.set_texture_view((byte)_stage, _sampler, _handle, (short)_firstLayer, (short)_numLayers, (byte)_firstMip, (byte)_numMips, _flags, (byte)_lodMin, (byte)_lodMax);
    }

    // --- [ bgfx_touch ] ---

    /** {@code void bgfx_touch(bgfx_view_id_t _id)} */
    public static void bgfx_touch(@NativeType("bgfx_view_id_t") int _id) {
        $.touch((short)_id);
    }

    // --- [ bgfx_submit ] ---

    /** {@code void bgfx_submit(bgfx_view_id_t _id, bgfx_program_handle_t _program, uint32_t _depth, uint8_t _flags)} */
    public static void bgfx_submit(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_program_handle_t") short _program, @NativeType("uint32_t") int _depth, @NativeType("uint8_t") int _flags) {
        $.submit((short)_id, _program, _depth, (byte)_flags);
    }

    // --- [ bgfx_submit_occlusion_query ] ---

    /** {@code void bgfx_submit_occlusion_query(bgfx_view_id_t _id, bgfx_program_handle_t _program, bgfx_occlusion_query_handle_t _occlusionQuery, uint32_t _depth, uint8_t _flags)} */
    public static void bgfx_submit_occlusion_query(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_program_handle_t") short _program, @NativeType("bgfx_occlusion_query_handle_t") short _occlusionQuery, @NativeType("uint32_t") int _depth, @NativeType("uint8_t") int _flags) {
        $.submit_occlusion_query((short)_id, _program, _occlusionQuery, _depth, (byte)_flags);
    }

    // --- [ bgfx_submit_indirect ] ---

    /** {@code void bgfx_submit_indirect(bgfx_view_id_t _id, bgfx_program_handle_t _program, bgfx_indirect_buffer_handle_t _indirectHandle, uint32_t _start, uint32_t _num, uint32_t _depth, uint8_t _flags)} */
    public static void bgfx_submit_indirect(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_program_handle_t") short _program, @NativeType("bgfx_indirect_buffer_handle_t") short _indirectHandle, @NativeType("uint32_t") int _start, @NativeType("uint32_t") int _num, @NativeType("uint32_t") int _depth, @NativeType("uint8_t") int _flags) {
        $.submit_indirect((short)_id, _program, _indirectHandle, _start, _num, _depth, (byte)_flags);
    }

    // --- [ bgfx_submit_indirect_count ] ---

    /** {@code void bgfx_submit_indirect_count(bgfx_view_id_t _id, bgfx_program_handle_t _program, bgfx_indirect_buffer_handle_t _indirectHandle, uint32_t _start, bgfx_index_buffer_handle_t _numHandle, uint32_t _numIndex, uint32_t _numMax, uint32_t _depth, uint8_t _flags)} */
    public static void bgfx_submit_indirect_count(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_program_handle_t") short _program, @NativeType("bgfx_indirect_buffer_handle_t") short _indirectHandle, @NativeType("uint32_t") int _start, @NativeType("bgfx_index_buffer_handle_t") short _numHandle, @NativeType("uint32_t") int _numIndex, @NativeType("uint32_t") int _numMax, @NativeType("uint32_t") int _depth, @NativeType("uint8_t") int _flags) {
        $.submit_indirect_count((short)_id, _program, _indirectHandle, _start, _numHandle, _numIndex, _numMax, _depth, (byte)_flags);
    }

    // --- [ bgfx_set_compute_index_buffer ] ---

    /** {@code void bgfx_set_compute_index_buffer(uint8_t _stage, bgfx_index_buffer_handle_t _handle, bgfx_access_t _access, uint32_t _offset, uint32_t _size)} */
    public static void bgfx_set_compute_index_buffer(@NativeType("uint8_t") int _stage, @NativeType("bgfx_index_buffer_handle_t") short _handle, @NativeType("bgfx_access_t") int _access, @NativeType("uint32_t") int _offset, @NativeType("uint32_t") int _size) {
        $.set_compute_index_buffer((byte)_stage, _handle, _access, _offset, _size);
    }

    // --- [ bgfx_set_compute_vertex_buffer ] ---

    /** {@code void bgfx_set_compute_vertex_buffer(uint8_t _stage, bgfx_vertex_buffer_handle_t _handle, bgfx_access_t _access, uint32_t _offset, uint32_t _size)} */
    public static void bgfx_set_compute_vertex_buffer(@NativeType("uint8_t") int _stage, @NativeType("bgfx_vertex_buffer_handle_t") short _handle, @NativeType("bgfx_access_t") int _access, @NativeType("uint32_t") int _offset, @NativeType("uint32_t") int _size) {
        $.set_compute_vertex_buffer((byte)_stage, _handle, _access, _offset, _size);
    }

    // --- [ bgfx_set_compute_dynamic_index_buffer ] ---

    /** {@code void bgfx_set_compute_dynamic_index_buffer(uint8_t _stage, bgfx_dynamic_index_buffer_handle_t _handle, bgfx_access_t _access, uint32_t _offset, uint32_t _size)} */
    public static void bgfx_set_compute_dynamic_index_buffer(@NativeType("uint8_t") int _stage, @NativeType("bgfx_dynamic_index_buffer_handle_t") short _handle, @NativeType("bgfx_access_t") int _access, @NativeType("uint32_t") int _offset, @NativeType("uint32_t") int _size) {
        $.set_compute_dynamic_index_buffer((byte)_stage, _handle, _access, _offset, _size);
    }

    // --- [ bgfx_set_compute_dynamic_vertex_buffer ] ---

    /** {@code void bgfx_set_compute_dynamic_vertex_buffer(uint8_t _stage, bgfx_dynamic_vertex_buffer_handle_t _handle, bgfx_access_t _access, uint32_t _offset, uint32_t _size)} */
    public static void bgfx_set_compute_dynamic_vertex_buffer(@NativeType("uint8_t") int _stage, @NativeType("bgfx_dynamic_vertex_buffer_handle_t") short _handle, @NativeType("bgfx_access_t") int _access, @NativeType("uint32_t") int _offset, @NativeType("uint32_t") int _size) {
        $.set_compute_dynamic_vertex_buffer((byte)_stage, _handle, _access, _offset, _size);
    }

    // --- [ bgfx_set_compute_indirect_buffer ] ---

    /** {@code void bgfx_set_compute_indirect_buffer(uint8_t _stage, bgfx_indirect_buffer_handle_t _handle, bgfx_access_t _access)} */
    public static void bgfx_set_compute_indirect_buffer(@NativeType("uint8_t") int _stage, @NativeType("bgfx_indirect_buffer_handle_t") short _handle, @NativeType("bgfx_access_t") int _access) {
        $.set_compute_indirect_buffer((byte)_stage, _handle, _access);
    }

    // --- [ bgfx_set_image ] ---

    /** {@code void bgfx_set_image(uint8_t _stage, bgfx_texture_handle_t _handle, uint8_t _mip, bgfx_access_t _access, bgfx_texture_format_t _format)} */
    public static void bgfx_set_image(@NativeType("uint8_t") int _stage, @NativeType("bgfx_texture_handle_t") short _handle, @NativeType("uint8_t") int _mip, @NativeType("bgfx_access_t") int _access, @NativeType("bgfx_texture_format_t") int _format) {
        $.set_image((byte)_stage, _handle, (byte)_mip, _access, _format);
    }

    // --- [ bgfx_set_image_view ] ---

    /** {@code void bgfx_set_image_view(uint8_t _stage, bgfx_texture_handle_t _handle, uint16_t _firstLayer, uint16_t _numLayers, uint8_t _mip, bgfx_access_t _access, bgfx_texture_format_t _format)} */
    public static void bgfx_set_image_view(@NativeType("uint8_t") int _stage, @NativeType("bgfx_texture_handle_t") short _handle, @NativeType("uint16_t") int _firstLayer, @NativeType("uint16_t") int _numLayers, @NativeType("uint8_t") int _mip, @NativeType("bgfx_access_t") int _access, @NativeType("bgfx_texture_format_t") int _format) {
        $.set_image_view((byte)_stage, _handle, (short)_firstLayer, (short)_numLayers, (byte)_mip, _access, _format);
    }

    // --- [ bgfx_dispatch ] ---

    /** {@code void bgfx_dispatch(bgfx_view_id_t _id, bgfx_program_handle_t _program, uint32_t _numX, uint32_t _numY, uint32_t _numZ, uint8_t _flags)} */
    public static void bgfx_dispatch(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_program_handle_t") short _program, @NativeType("uint32_t") int _numX, @NativeType("uint32_t") int _numY, @NativeType("uint32_t") int _numZ, @NativeType("uint8_t") int _flags) {
        $.dispatch((short)_id, _program, _numX, _numY, _numZ, (byte)_flags);
    }

    // --- [ bgfx_dispatch_indirect ] ---

    /** {@code void bgfx_dispatch_indirect(bgfx_view_id_t _id, bgfx_program_handle_t _program, bgfx_indirect_buffer_handle_t _indirectHandle, uint32_t _start, uint32_t _num, uint8_t _flags)} */
    public static void bgfx_dispatch_indirect(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_program_handle_t") short _program, @NativeType("bgfx_indirect_buffer_handle_t") short _indirectHandle, @NativeType("uint32_t") int _start, @NativeType("uint32_t") int _num, @NativeType("uint8_t") int _flags) {
        $.dispatch_indirect((short)_id, _program, _indirectHandle, _start, _num, (byte)_flags);
    }

    // --- [ bgfx_discard ] ---

    /** {@code void bgfx_discard(uint8_t _flags)} */
    public static void bgfx_discard(@NativeType("uint8_t") int _flags) {
        $.discard((byte)_flags);
    }

    // --- [ bgfx_blit ] ---

    /** {@code void bgfx_blit(bgfx_view_id_t _id, bgfx_texture_region_t const * _dst, bgfx_texture_region_t const * _src)} */
    public static void bgfx_blit(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_texture_region_t const *") BGFXTextureRegion _dst, @NativeType("bgfx_texture_region_t const *") BGFXTextureRegion _src) {
        $.blit((short)_id, _dst.address(), _src.address());
    }

    // --- [ bgfx_blit_buffer ] ---

    /** {@code void bgfx_blit_buffer(bgfx_view_id_t _id, bgfx_buffer_region_t const * _dst, bgfx_buffer_region_t const * _src)} */
    public static void bgfx_blit_buffer(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_buffer_region_t const *") BGFXBufferRegion _dst, @NativeType("bgfx_buffer_region_t const *") BGFXBufferRegion _src) {
        $.blit_buffer((short)_id, _dst.address(), _src.address());
    }

    // --- [ bgfx_blit_to_buffer ] ---

    /** {@code void bgfx_blit_to_buffer(bgfx_view_id_t _id, bgfx_buffer_region_t const * _dst, bgfx_texture_region_t const * _src)} */
    public static void bgfx_blit_to_buffer(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_buffer_region_t const *") BGFXBufferRegion _dst, @NativeType("bgfx_texture_region_t const *") BGFXTextureRegion _src) {
        $.blit_to_buffer((short)_id, _dst.address(), _src.address());
    }

    // --- [ bgfx_blit_from_buffer ] ---

    /** {@code void bgfx_blit_from_buffer(bgfx_view_id_t _id, bgfx_texture_region_t const * _dst, bgfx_buffer_region_t const * _src)} */
    public static void bgfx_blit_from_buffer(@NativeType("bgfx_view_id_t") int _id, @NativeType("bgfx_texture_region_t const *") BGFXTextureRegion _dst, @NativeType("bgfx_buffer_region_t const *") BGFXBufferRegion _src) {
        $.blit_from_buffer((short)_id, _dst.address(), _src.address());
    }

    // --- [ BGFX_STATE_ALPHA_REF ] ---

    /** {@code uint64_t BGFX_STATE_ALPHA_REF(uint64_t _ref)} */
    public static @NativeType("uint64_t") long BGFX_STATE_ALPHA_REF(@NativeType("uint64_t") long _ref) {
        return (_ref << BGFX_STATE_ALPHA_REF_SHIFT) & BGFX_STATE_ALPHA_REF_MASK;
    }

    // --- [ BGFX_STATE_POINT_SIZE ] ---

    /** {@code uint64_t BGFX_STATE_POINT_SIZE(uint64_t _size)} */
    public static @NativeType("uint64_t") long BGFX_STATE_POINT_SIZE(@NativeType("uint64_t") long _size) {
        return (_size << BGFX_STATE_POINT_SIZE_SHIFT) & BGFX_STATE_POINT_SIZE_MASK;
    }

    // --- [ BGFX_STATE_BLEND_FUNC_SEPARATE ] ---

    /** {@code uint64_t BGFX_STATE_BLEND_FUNC_SEPARATE(uint64_t _srcRGB, uint64_t _dstRGB, uint64_t _srcA, uint64_t _dstA)} */
    public static @NativeType("uint64_t") long BGFX_STATE_BLEND_FUNC_SEPARATE(@NativeType("uint64_t") long _srcRGB, @NativeType("uint64_t") long _dstRGB, @NativeType("uint64_t") long _srcA, @NativeType("uint64_t") long _dstA) {
        return ((_srcRGB | (_dstRGB << 4))) | ((_srcA | (_dstA << 4)) << 8);
    }

    // --- [ BGFX_STATE_BLEND_EQUATION_SEPARATE ] ---

    /** {@code uint64_t BGFX_STATE_BLEND_EQUATION_SEPARATE(uint64_t _rgb, uint64_t _a)} */
    public static @NativeType("uint64_t") long BGFX_STATE_BLEND_EQUATION_SEPARATE(@NativeType("uint64_t") long _rgb, @NativeType("uint64_t") long _a) {
        return _rgb | (_a << 3);
    }

    // --- [ BGFX_STATE_BLEND_FUNC ] ---

    /** {@code uint64_t BGFX_STATE_BLEND_FUNC(uint64_t _src, uint64_t _dst)} */
    public static @NativeType("uint64_t") long BGFX_STATE_BLEND_FUNC(@NativeType("uint64_t") long _src, @NativeType("uint64_t") long _dst) {
        return BGFX_STATE_BLEND_FUNC_SEPARATE(_src, _dst, _src, _dst);
    }

    // --- [ BGFX_STATE_BLEND_EQUATION ] ---

    /** {@code uint64_t BGFX_STATE_BLEND_EQUATION(uint64_t _equation)} */
    public static @NativeType("uint64_t") long BGFX_STATE_BLEND_EQUATION(@NativeType("uint64_t") long _equation) {
        return BGFX_STATE_BLEND_EQUATION_SEPARATE(_equation, _equation);
    }

    // --- [ BGFX_STATE_BLEND_FUNC_RT_x ] ---

    /** {@code uint64_t BGFX_STATE_BLEND_FUNC_RT_x(uint64_t _src, uint64_t _dst)} */
    public static @NativeType("uint64_t") long BGFX_STATE_BLEND_FUNC_RT_x(@NativeType("uint64_t") long _src, @NativeType("uint64_t") long _dst) {
        return (_src >> BGFX_STATE_BLEND_SHIFT) | ((_dst >> BGFX_STATE_BLEND_SHIFT) << 4);
    }

    // --- [ BGFX_STATE_BLEND_FUNC_RT_xE ] ---

    /** {@code uint64_t BGFX_STATE_BLEND_FUNC_RT_xE(uint64_t _src, uint64_t _dst, uint64_t _equation)} */
    public static @NativeType("uint64_t") long BGFX_STATE_BLEND_FUNC_RT_xE(@NativeType("uint64_t") long _src, @NativeType("uint64_t") long _dst, @NativeType("uint64_t") long _equation) {
        return BGFX_STATE_BLEND_FUNC_RT_x(_src, _dst) | ((_equation >> BGFX_STATE_BLEND_EQUATION_SHIFT) << 8);
    }

    // --- [ BGFX_STATE_BLEND_FUNC_RT_1 ] ---

    /** {@code uint64_t BGFX_STATE_BLEND_FUNC_RT_1(uint64_t _src, uint64_t _dst)} */
    public static @NativeType("uint64_t") long BGFX_STATE_BLEND_FUNC_RT_1(@NativeType("uint64_t") long _src, @NativeType("uint64_t") long _dst) {
        return BGFX_STATE_BLEND_FUNC_RT_x(_src, _dst) << 0;
    }

    // --- [ BGFX_STATE_BLEND_FUNC_RT_2 ] ---

    /** {@code uint64_t BGFX_STATE_BLEND_FUNC_RT_2(uint64_t _src, uint64_t _dst)} */
    public static @NativeType("uint64_t") long BGFX_STATE_BLEND_FUNC_RT_2(@NativeType("uint64_t") long _src, @NativeType("uint64_t") long _dst) {
        return BGFX_STATE_BLEND_FUNC_RT_x(_src, _dst) << 11;
    }

    // --- [ BGFX_STATE_BLEND_FUNC_RT_3 ] ---

    /** {@code uint64_t BGFX_STATE_BLEND_FUNC_RT_3(uint64_t _src, uint64_t _dst)} */
    public static @NativeType("uint64_t") long BGFX_STATE_BLEND_FUNC_RT_3(@NativeType("uint64_t") long _src, @NativeType("uint64_t") long _dst) {
        return BGFX_STATE_BLEND_FUNC_RT_x(_src, _dst) << 22;
    }

    // --- [ BGFX_STATE_BLEND_FUNC_RT_1E ] ---

    /** {@code uint64_t BGFX_STATE_BLEND_FUNC_RT_1E(uint64_t _src, uint64_t _dst, uint64_t _equation)} */
    public static @NativeType("uint64_t") long BGFX_STATE_BLEND_FUNC_RT_1E(@NativeType("uint64_t") long _src, @NativeType("uint64_t") long _dst, @NativeType("uint64_t") long _equation) {
        return BGFX_STATE_BLEND_FUNC_RT_xE(_src, _dst, _equation) << 0;
    }

    // --- [ BGFX_STATE_BLEND_FUNC_RT_2E ] ---

    /** {@code uint64_t BGFX_STATE_BLEND_FUNC_RT_2E(uint64_t _src, uint64_t _dst, uint64_t _equation)} */
    public static @NativeType("uint64_t") long BGFX_STATE_BLEND_FUNC_RT_2E(@NativeType("uint64_t") long _src, @NativeType("uint64_t") long _dst, @NativeType("uint64_t") long _equation) {
        return BGFX_STATE_BLEND_FUNC_RT_xE(_src, _dst, _equation) << 11;
    }

    // --- [ BGFX_STATE_BLEND_FUNC_RT_3E ] ---

    /** {@code uint64_t BGFX_STATE_BLEND_FUNC_RT_3E(uint64_t _src, uint64_t _dst, uint64_t _equation)} */
    public static @NativeType("uint64_t") long BGFX_STATE_BLEND_FUNC_RT_3E(@NativeType("uint64_t") long _src, @NativeType("uint64_t") long _dst, @NativeType("uint64_t") long _equation) {
        return BGFX_STATE_BLEND_FUNC_RT_xE(_src, _dst, _equation) << 22;
    }

    // --- [ BGFX_STENCIL_FUNC_REF ] ---

    /** {@code uint32_t BGFX_STENCIL_FUNC_REF(uint32_t _ref)} */
    public static @NativeType("uint32_t") int BGFX_STENCIL_FUNC_REF(@NativeType("uint32_t") int _ref) {
        return (_ref << BGFX_STENCIL_FUNC_REF_SHIFT) & BGFX_STENCIL_FUNC_REF_MASK;
    }

    // --- [ BGFX_STENCIL_FUNC_RMASK ] ---

    /** {@code uint32_t BGFX_STENCIL_FUNC_RMASK(uint32_t _mask)} */
    public static @NativeType("uint32_t") int BGFX_STENCIL_FUNC_RMASK(@NativeType("uint32_t") int _mask) {
        return (_mask << BGFX_STENCIL_FUNC_RMASK_SHIFT) & BGFX_STENCIL_FUNC_RMASK_MASK;
    }

    // --- [ BGFX_TEXTURE_MIP_COUNT ] ---

    /** {@code uint64_t BGFX_TEXTURE_MIP_COUNT(uint32_t _count)} */
    public static @NativeType("uint64_t") long BGFX_TEXTURE_MIP_COUNT(@NativeType("uint32_t") int _count) {
        return ((long)_count << BGFX_TEXTURE_MIP_COUNT_SHIFT) & BGFX_TEXTURE_MIP_COUNT_MASK;
    }

    // --- [ BGFX_SAMPLER_BORDER_COLOR ] ---

    /** {@code uint32_t BGFX_SAMPLER_BORDER_COLOR(uint32_t _index)} */
    public static @NativeType("uint32_t") int BGFX_SAMPLER_BORDER_COLOR(@NativeType("uint32_t") int _index) {
        return (_index << BGFX_SAMPLER_BORDER_COLOR_SHIFT) & BGFX_SAMPLER_BORDER_COLOR_MASK;
    }

    // --- [ BGFX_HANDLE_IS_VALID ] ---

    /** {@code bool BGFX_HANDLE_IS_VALID(uint16_t h)} */
    public static @NativeType("bool") boolean BGFX_HANDLE_IS_VALID(@NativeType("uint16_t") short h) {
        return Short.toUnsignedInt(h) != 0xFFFF;
    }

}