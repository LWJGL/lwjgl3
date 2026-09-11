/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre>{@code
 * struct IndexerCallbacks {
 *     int (* abortQuery) (CXClientData client_data, void * reserved);
 *     void (* diagnostic) (CXClientData client_data, CXDiagnosticSet diagnosticSet, void * reserved);
 *     CXIdxClientFile (* enteredMainFile) (CXClientData client_data, CXFile mainFile, void * reserved);
 *     CXIdxClientFile (* ppIncludedFile) (CXClientData client_data, CXIdxIncludedFileInfo const * info);
 *     CXIdxClientASTFile (* importedASTFile) (CXClientData client_data, CXIdxImportedASTFileInfo const * info);
 *     CXIdxClientContainer (* startedTranslationUnit) (CXClientData client_data, void * reserved);
 *     void (* indexDeclaration) (CXClientData client_data, CXIdxDeclInfo const * info);
 *     void (* indexEntityReference) (CXClientData client_data, CXIdxEntityRefInfo const * info);
 * }}</pre>
 */
public class IndexerCallbacks extends Struct<IndexerCallbacks> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        ABORTQUERY,
        DIAGNOSTIC,
        ENTEREDMAINFILE,
        PPINCLUDEDFILE,
        IMPORTEDASTFILE,
        STARTEDTRANSLATIONUNIT,
        INDEXDECLARATION,
        INDEXENTITYREFERENCE;

    static {
        java.util.Objects.requireNonNull(IndexerAbortQuery.$);
        java.util.Objects.requireNonNull(IndexerDiagnostic.$);
        java.util.Objects.requireNonNull(IndexerEnteredMainFile.$);
        java.util.Objects.requireNonNull(IndexerIncludedFile.$);
        java.util.Objects.requireNonNull(IndexerImportedASTFile.$);
        java.util.Objects.requireNonNull(IndexerStartedTranslationUnit.$);
        java.util.Objects.requireNonNull(IndexerIndexDeclaration.$);
        java.util.Objects.requireNonNull(IndexerIndexEntityReference.$);

        var layout = __struct(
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

        ABORTQUERY = layout.offsetof(0);
        DIAGNOSTIC = layout.offsetof(1);
        ENTEREDMAINFILE = layout.offsetof(2);
        PPINCLUDEDFILE = layout.offsetof(3);
        IMPORTEDASTFILE = layout.offsetof(4);
        STARTEDTRANSLATIONUNIT = layout.offsetof(5);
        INDEXDECLARATION = layout.offsetof(6);
        INDEXENTITYREFERENCE = layout.offsetof(7);
    }

    protected IndexerCallbacks(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected IndexerCallbacks create(long address, @Nullable ByteBuffer container) {
        return new IndexerCallbacks(address, container);
    }

    /**
     * Creates a {@code IndexerCallbacks} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public IndexerCallbacks(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code abortQuery} field. */
    public @NativeType("int (*) (CXClientData, void *)") IndexerAbortQuery abortQuery() { return nabortQuery(address()); }
    /** @return the value of the {@code diagnostic} field. */
    public @NativeType("void (*) (CXClientData, CXDiagnosticSet, void *)") IndexerDiagnostic diagnostic() { return ndiagnostic(address()); }
    /** @return the value of the {@code enteredMainFile} field. */
    public @NativeType("CXIdxClientFile (*) (CXClientData, CXFile, void *)") IndexerEnteredMainFile enteredMainFile() { return nenteredMainFile(address()); }
    /** @return the value of the {@code ppIncludedFile} field. */
    public @NativeType("CXIdxClientFile (*) (CXClientData, CXIdxIncludedFileInfo const *)") IndexerIncludedFile ppIncludedFile() { return nppIncludedFile(address()); }
    /** @return the value of the {@code importedASTFile} field. */
    public @NativeType("CXIdxClientASTFile (*) (CXClientData, CXIdxImportedASTFileInfo const *)") IndexerImportedASTFile importedASTFile() { return nimportedASTFile(address()); }
    /** @return the value of the {@code startedTranslationUnit} field. */
    public @NativeType("CXIdxClientContainer (*) (CXClientData, void *)") IndexerStartedTranslationUnit startedTranslationUnit() { return nstartedTranslationUnit(address()); }
    /** @return the value of the {@code indexDeclaration} field. */
    public @NativeType("void (*) (CXClientData, CXIdxDeclInfo const *)") IndexerIndexDeclaration indexDeclaration() { return nindexDeclaration(address()); }
    /** @return the value of the {@code indexEntityReference} field. */
    public @NativeType("void (*) (CXClientData, CXIdxEntityRefInfo const *)") IndexerIndexEntityReference indexEntityReference() { return nindexEntityReference(address()); }

    // -----------------------------------

    /** Returns a new {@code IndexerCallbacks} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static IndexerCallbacks malloc() {
        return new IndexerCallbacks(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code IndexerCallbacks} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static IndexerCallbacks calloc() {
        return new IndexerCallbacks(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code IndexerCallbacks} instance allocated with {@link BufferUtils}. */
    public static IndexerCallbacks create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new IndexerCallbacks(memAddress(container), container);
    }

    /** Returns a new {@code IndexerCallbacks} instance for the specified memory address. */
    public static IndexerCallbacks create(long address) {
        return new IndexerCallbacks(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable IndexerCallbacks createSafe(long address) {
        return address == NULL ? null : new IndexerCallbacks(address, null);
    }

    /**
     * Returns a new {@link IndexerCallbacks.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static IndexerCallbacks.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link IndexerCallbacks.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static IndexerCallbacks.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link IndexerCallbacks.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static IndexerCallbacks.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link IndexerCallbacks.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static IndexerCallbacks.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static IndexerCallbacks.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code IndexerCallbacks} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static IndexerCallbacks malloc(MemoryStack stack) {
        return new IndexerCallbacks(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code IndexerCallbacks} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static IndexerCallbacks calloc(MemoryStack stack) {
        return new IndexerCallbacks(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link IndexerCallbacks.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static IndexerCallbacks.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link IndexerCallbacks.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static IndexerCallbacks.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #abortQuery() abortQuery}. */
    public static IndexerAbortQuery nabortQuery(long struct) { return IndexerAbortQuery.create(memGetAddress(struct + IndexerCallbacks.ABORTQUERY)); }
    /** Unsafe version of {@link #diagnostic() diagnostic}. */
    public static IndexerDiagnostic ndiagnostic(long struct) { return IndexerDiagnostic.create(memGetAddress(struct + IndexerCallbacks.DIAGNOSTIC)); }
    /** Unsafe version of {@link #enteredMainFile() enteredMainFile}. */
    public static IndexerEnteredMainFile nenteredMainFile(long struct) { return IndexerEnteredMainFile.create(memGetAddress(struct + IndexerCallbacks.ENTEREDMAINFILE)); }
    /** Unsafe version of {@link #ppIncludedFile() ppIncludedFile}. */
    public static IndexerIncludedFile nppIncludedFile(long struct) { return IndexerIncludedFile.create(memGetAddress(struct + IndexerCallbacks.PPINCLUDEDFILE)); }
    /** Unsafe version of {@link #importedASTFile() importedASTFile}. */
    public static IndexerImportedASTFile nimportedASTFile(long struct) { return IndexerImportedASTFile.create(memGetAddress(struct + IndexerCallbacks.IMPORTEDASTFILE)); }
    /** Unsafe version of {@link #startedTranslationUnit() startedTranslationUnit}. */
    public static IndexerStartedTranslationUnit nstartedTranslationUnit(long struct) { return IndexerStartedTranslationUnit.create(memGetAddress(struct + IndexerCallbacks.STARTEDTRANSLATIONUNIT)); }
    /** Unsafe version of {@link #indexDeclaration() indexDeclaration}. */
    public static IndexerIndexDeclaration nindexDeclaration(long struct) { return IndexerIndexDeclaration.create(memGetAddress(struct + IndexerCallbacks.INDEXDECLARATION)); }
    /** Unsafe version of {@link #indexEntityReference() indexEntityReference}. */
    public static IndexerIndexEntityReference nindexEntityReference(long struct) { return IndexerIndexEntityReference.create(memGetAddress(struct + IndexerCallbacks.INDEXENTITYREFERENCE)); }

    // -----------------------------------

    /** An array of {@link IndexerCallbacks} structs. */
    public static class Buffer extends StructBuffer<IndexerCallbacks, Buffer> implements NativeResource {

        private static final IndexerCallbacks ELEMENT_FACTORY = IndexerCallbacks.create(-1L);

        /**
         * Creates a new {@code IndexerCallbacks.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link IndexerCallbacks#SIZEOF}, and its mark will be undefined.</p>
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
        protected IndexerCallbacks getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code abortQuery} field. */
        public @NativeType("int (*) (CXClientData, void *)") IndexerAbortQuery abortQuery() { return IndexerCallbacks.nabortQuery(address()); }
        /** @return the value of the {@code diagnostic} field. */
        public @NativeType("void (*) (CXClientData, CXDiagnosticSet, void *)") IndexerDiagnostic diagnostic() { return IndexerCallbacks.ndiagnostic(address()); }
        /** @return the value of the {@code enteredMainFile} field. */
        public @NativeType("CXIdxClientFile (*) (CXClientData, CXFile, void *)") IndexerEnteredMainFile enteredMainFile() { return IndexerCallbacks.nenteredMainFile(address()); }
        /** @return the value of the {@code ppIncludedFile} field. */
        public @NativeType("CXIdxClientFile (*) (CXClientData, CXIdxIncludedFileInfo const *)") IndexerIncludedFile ppIncludedFile() { return IndexerCallbacks.nppIncludedFile(address()); }
        /** @return the value of the {@code importedASTFile} field. */
        public @NativeType("CXIdxClientASTFile (*) (CXClientData, CXIdxImportedASTFileInfo const *)") IndexerImportedASTFile importedASTFile() { return IndexerCallbacks.nimportedASTFile(address()); }
        /** @return the value of the {@code startedTranslationUnit} field. */
        public @NativeType("CXIdxClientContainer (*) (CXClientData, void *)") IndexerStartedTranslationUnit startedTranslationUnit() { return IndexerCallbacks.nstartedTranslationUnit(address()); }
        /** @return the value of the {@code indexDeclaration} field. */
        public @NativeType("void (*) (CXClientData, CXIdxDeclInfo const *)") IndexerIndexDeclaration indexDeclaration() { return IndexerCallbacks.nindexDeclaration(address()); }
        /** @return the value of the {@code indexEntityReference} field. */
        public @NativeType("void (*) (CXClientData, CXIdxEntityRefInfo const *)") IndexerIndexEntityReference indexEntityReference() { return IndexerCallbacks.nindexEntityReference(address()); }

    }

}