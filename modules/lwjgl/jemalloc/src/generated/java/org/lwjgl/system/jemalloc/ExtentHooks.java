/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.jemalloc;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct extent_hooks_t {
 *     {@link ExtentAlloc extent_alloc_t} alloc;
 *     {@link ExtentDalloc extent_dalloc_t} dalloc;
 *     {@link ExtentDestroy extent_destroy_t} destroy;
 *     {@link ExtentCommit extent_commit_t} commit;
 *     {@link ExtentDecommit extent_decommit_t} decommit;
 *     {@link ExtentPurge extent_purge_t} purge_lazy;
 *     {@link ExtentPurge extent_purge_t} purge_forced;
 *     {@link ExtentSplit extent_split_t} split;
 *     {@link ExtentMerge extent_merge_t} merge;
 * }</code></pre>
 */
@NativeType("struct extent_hooks_t")
public class ExtentHooks extends Struct<ExtentHooks> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        ALLOC,
        DALLOC,
        DESTROY,
        COMMIT,
        DECOMMIT,
        PURGE_LAZY,
        PURGE_FORCED,
        SPLIT,
        MERGE;

    static {
        java.util.Objects.requireNonNull(ExtentAlloc.$);
        java.util.Objects.requireNonNull(ExtentDalloc.$);
        java.util.Objects.requireNonNull(ExtentDestroy.$);
        java.util.Objects.requireNonNull(ExtentCommit.$);
        java.util.Objects.requireNonNull(ExtentDecommit.$);
        java.util.Objects.requireNonNull(ExtentPurge.$);
        java.util.Objects.requireNonNull(ExtentSplit.$);
        java.util.Objects.requireNonNull(ExtentMerge.$);

        var layout = __struct(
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

        ALLOC = layout.offsetof(0);
        DALLOC = layout.offsetof(1);
        DESTROY = layout.offsetof(2);
        COMMIT = layout.offsetof(3);
        DECOMMIT = layout.offsetof(4);
        PURGE_LAZY = layout.offsetof(5);
        PURGE_FORCED = layout.offsetof(6);
        SPLIT = layout.offsetof(7);
        MERGE = layout.offsetof(8);
    }

    protected ExtentHooks(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected ExtentHooks create(long address, @Nullable ByteBuffer container) {
        return new ExtentHooks(address, container);
    }

    /**
     * Creates a {@code ExtentHooks} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public ExtentHooks(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code alloc} field. */
    public @NativeType("extent_alloc_t") ExtentAlloc alloc() { return nalloc(address()); }
    /** @return the value of the {@code dalloc} field. */
    public @Nullable @NativeType("extent_dalloc_t") ExtentDalloc dalloc() { return ndalloc(address()); }
    /** @return the value of the {@code destroy} field. */
    public @Nullable @NativeType("extent_destroy_t") ExtentDestroy destroy() { return ndestroy(address()); }
    /** @return the value of the {@code commit} field. */
    public @Nullable @NativeType("extent_commit_t") ExtentCommit commit() { return ncommit(address()); }
    /** @return the value of the {@code decommit} field. */
    public @Nullable @NativeType("extent_decommit_t") ExtentDecommit decommit() { return ndecommit(address()); }
    /** @return the value of the {@code purge_lazy} field. */
    public @Nullable @NativeType("extent_purge_t") ExtentPurge purge_lazy() { return npurge_lazy(address()); }
    /** @return the value of the {@code purge_forced} field. */
    public @Nullable @NativeType("extent_purge_t") ExtentPurge purge_forced() { return npurge_forced(address()); }
    /** @return the value of the {@code split} field. */
    public @Nullable @NativeType("extent_split_t") ExtentSplit split() { return nsplit(address()); }
    /** @return the value of the {@code merge} field. */
    public @Nullable @NativeType("extent_merge_t") ExtentMerge merge() { return nmerge(address()); }

    /** Sets the specified value to the {@code alloc} field. */
    public ExtentHooks alloc(@NativeType("extent_alloc_t") ExtentAlloc value) { nalloc(address(), value); return this; }
    /** Sets the specified value to the {@code dalloc} field. */
    public ExtentHooks dalloc(@Nullable @NativeType("extent_dalloc_t") ExtentDalloc value) { ndalloc(address(), value); return this; }
    /** Sets the specified value to the {@code destroy} field. */
    public ExtentHooks destroy(@Nullable @NativeType("extent_destroy_t") ExtentDestroy value) { ndestroy(address(), value); return this; }
    /** Sets the specified value to the {@code commit} field. */
    public ExtentHooks commit(@Nullable @NativeType("extent_commit_t") ExtentCommit value) { ncommit(address(), value); return this; }
    /** Sets the specified value to the {@code decommit} field. */
    public ExtentHooks decommit(@Nullable @NativeType("extent_decommit_t") ExtentDecommit value) { ndecommit(address(), value); return this; }
    /** Sets the specified value to the {@code purge_lazy} field. */
    public ExtentHooks purge_lazy(@Nullable @NativeType("extent_purge_t") ExtentPurge value) { npurge_lazy(address(), value); return this; }
    /** Sets the specified value to the {@code purge_forced} field. */
    public ExtentHooks purge_forced(@Nullable @NativeType("extent_purge_t") ExtentPurge value) { npurge_forced(address(), value); return this; }
    /** Sets the specified value to the {@code split} field. */
    public ExtentHooks split(@Nullable @NativeType("extent_split_t") ExtentSplit value) { nsplit(address(), value); return this; }
    /** Sets the specified value to the {@code merge} field. */
    public ExtentHooks merge(@Nullable @NativeType("extent_merge_t") ExtentMerge value) { nmerge(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public ExtentHooks set(
        ExtentAlloc alloc,
        @Nullable ExtentDalloc dalloc,
        @Nullable ExtentDestroy destroy,
        @Nullable ExtentCommit commit,
        @Nullable ExtentDecommit decommit,
        @Nullable ExtentPurge purge_lazy,
        @Nullable ExtentPurge purge_forced,
        @Nullable ExtentSplit split,
        @Nullable ExtentMerge merge
    ) {
        alloc(alloc);
        dalloc(dalloc);
        destroy(destroy);
        commit(commit);
        decommit(decommit);
        purge_lazy(purge_lazy);
        purge_forced(purge_forced);
        split(split);
        merge(merge);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public ExtentHooks set(ExtentHooks src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code ExtentHooks} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static ExtentHooks malloc() {
        return new ExtentHooks(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code ExtentHooks} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static ExtentHooks calloc() {
        return new ExtentHooks(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code ExtentHooks} instance allocated with {@link BufferUtils}. */
    public static ExtentHooks create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new ExtentHooks(memAddress(container), container);
    }

    /** Returns a new {@code ExtentHooks} instance for the specified memory address. */
    public static ExtentHooks create(long address) {
        return new ExtentHooks(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable ExtentHooks createSafe(long address) {
        return address == NULL ? null : new ExtentHooks(address, null);
    }

    /**
     * Returns a new {@code ExtentHooks} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static ExtentHooks malloc(MemoryStack stack) {
        return new ExtentHooks(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code ExtentHooks} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static ExtentHooks calloc(MemoryStack stack) {
        return new ExtentHooks(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    // -----------------------------------

    /** Unsafe version of {@link #alloc() alloc}. */
    public static ExtentAlloc nalloc(long struct) { return ExtentAlloc.create(memGetAddress(struct + ExtentHooks.ALLOC)); }
    /** Unsafe version of {@link #dalloc() dalloc}. */
    public static @Nullable ExtentDalloc ndalloc(long struct) { return ExtentDalloc.createSafe(memGetAddress(struct + ExtentHooks.DALLOC)); }
    /** Unsafe version of {@link #destroy() destroy}. */
    public static @Nullable ExtentDestroy ndestroy(long struct) { return ExtentDestroy.createSafe(memGetAddress(struct + ExtentHooks.DESTROY)); }
    /** Unsafe version of {@link #commit() commit}. */
    public static @Nullable ExtentCommit ncommit(long struct) { return ExtentCommit.createSafe(memGetAddress(struct + ExtentHooks.COMMIT)); }
    /** Unsafe version of {@link #decommit() decommit}. */
    public static @Nullable ExtentDecommit ndecommit(long struct) { return ExtentDecommit.createSafe(memGetAddress(struct + ExtentHooks.DECOMMIT)); }
    /** Unsafe version of {@link #purge_lazy() purge_lazy}. */
    public static @Nullable ExtentPurge npurge_lazy(long struct) { return ExtentPurge.createSafe(memGetAddress(struct + ExtentHooks.PURGE_LAZY)); }
    /** Unsafe version of {@link #purge_forced() purge_forced}. */
    public static @Nullable ExtentPurge npurge_forced(long struct) { return ExtentPurge.createSafe(memGetAddress(struct + ExtentHooks.PURGE_FORCED)); }
    /** Unsafe version of {@link #split() split}. */
    public static @Nullable ExtentSplit nsplit(long struct) { return ExtentSplit.createSafe(memGetAddress(struct + ExtentHooks.SPLIT)); }
    /** Unsafe version of {@link #merge() merge}. */
    public static @Nullable ExtentMerge nmerge(long struct) { return ExtentMerge.createSafe(memGetAddress(struct + ExtentHooks.MERGE)); }

    /** Unsafe version of {@link #alloc(ExtentAlloc) alloc}. */
    public static void nalloc(long struct, ExtentAlloc value) { memPutAddress(struct + ExtentHooks.ALLOC, value.address()); }
    /** Unsafe version of {@link #dalloc(ExtentDalloc) dalloc}. */
    public static void ndalloc(long struct, @Nullable ExtentDalloc value) { memPutAddress(struct + ExtentHooks.DALLOC, memAddressSafe(value)); }
    /** Unsafe version of {@link #destroy(ExtentDestroy) destroy}. */
    public static void ndestroy(long struct, @Nullable ExtentDestroy value) { memPutAddress(struct + ExtentHooks.DESTROY, memAddressSafe(value)); }
    /** Unsafe version of {@link #commit(ExtentCommit) commit}. */
    public static void ncommit(long struct, @Nullable ExtentCommit value) { memPutAddress(struct + ExtentHooks.COMMIT, memAddressSafe(value)); }
    /** Unsafe version of {@link #decommit(ExtentDecommit) decommit}. */
    public static void ndecommit(long struct, @Nullable ExtentDecommit value) { memPutAddress(struct + ExtentHooks.DECOMMIT, memAddressSafe(value)); }
    /** Unsafe version of {@link #purge_lazy(ExtentPurge) purge_lazy}. */
    public static void npurge_lazy(long struct, @Nullable ExtentPurge value) { memPutAddress(struct + ExtentHooks.PURGE_LAZY, memAddressSafe(value)); }
    /** Unsafe version of {@link #purge_forced(ExtentPurge) purge_forced}. */
    public static void npurge_forced(long struct, @Nullable ExtentPurge value) { memPutAddress(struct + ExtentHooks.PURGE_FORCED, memAddressSafe(value)); }
    /** Unsafe version of {@link #split(ExtentSplit) split}. */
    public static void nsplit(long struct, @Nullable ExtentSplit value) { memPutAddress(struct + ExtentHooks.SPLIT, memAddressSafe(value)); }
    /** Unsafe version of {@link #merge(ExtentMerge) merge}. */
    public static void nmerge(long struct, @Nullable ExtentMerge value) { memPutAddress(struct + ExtentHooks.MERGE, memAddressSafe(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + ExtentHooks.ALLOC));
    }

}