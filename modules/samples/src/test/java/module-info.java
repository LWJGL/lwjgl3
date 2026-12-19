/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
@SuppressWarnings("requires-automatic") // JMH and TestNG
open module org.lwjgl.samples {
    requires java.desktop;
    requires jdk.unsupported;

    requires jmh.core;
    requires org.joml2;
    requires org.testng;

    requires static org.jspecify;

    requires org.lwjgl;
    requires org.lwjgl.assimp;
    requires org.lwjgl.bgfx;
    requires org.lwjgl.egl;
    requires org.lwjgl.fmod;
    requires org.lwjgl.freetype;
    requires org.lwjgl.glfw;
    requires org.lwjgl.harfbuzz;
    requires org.lwjgl.hwloc;
    requires org.lwjgl.jawt;
    requires org.lwjgl.jemalloc;
    requires org.lwjgl.ktx;
    requires org.lwjgl.llvm;
    requires org.lwjgl.lmdb;
    requires org.lwjgl.lz4;
    requires org.lwjgl.meshoptimizer;
    requires org.lwjgl.mimalloc;
    requires org.lwjgl.msdfgen;
    requires org.lwjgl.nanovg;
    requires org.lwjgl.nfd;
    requires org.lwjgl.nuklear;
    requires org.lwjgl.odbc;
    requires org.lwjgl.openal;
    requires org.lwjgl.opencl;
    requires org.lwjgl.opengl;
    requires org.lwjgl.opengles;
    requires org.lwjgl.openxr;
    requires org.lwjgl.opus;
    requires org.lwjgl.par;
    requires org.lwjgl.remotery;
    requires org.lwjgl.renderdoc;
    requires org.lwjgl.rpmalloc;
    requires org.lwjgl.sdl;
    requires org.lwjgl.shaderc;
    requires org.lwjgl.spng;
    requires org.lwjgl.spvc;
    requires org.lwjgl.stb;
    requires org.lwjgl.tinyexr;
    requires org.lwjgl.tinyfd;
    requires org.lwjgl.vma;
    requires org.lwjgl.vulkan;
    requires org.lwjgl.xxhash;
    requires org.lwjgl.yoga;
    requires org.lwjgl.zstd;
}
