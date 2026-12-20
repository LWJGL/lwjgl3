/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.nfd;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct nfdsavedialogu8args_t {
 *     {@link NFDFilterItem nfdfilteritem_t} const * filterList;
 *     nfdfiltersize_t filterCount;
 *     nfdchar_t const * defaultPath;
 *     nfdchar_t const * defaultName;
 *     {@link NFDWindowHandle nfdwindowhandle_t} parentWindow;
 *     nfdchar_t const * title;
 *     nfdchar_t const * acceptLabel;
 *     nfdchar_t const * cancelLabel;
 * }</code></pre>
 */
@NativeType("struct nfdsavedialogu8args_t")
public class NFDSaveDialogArgs extends Struct<NFDSaveDialogArgs> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        FILTERLIST,
        FILTERCOUNT,
        DEFAULTPATH,
        DEFAULTNAME,
        PARENTWINDOW,
        TITLE,
        ACCEPTLABEL,
        CANCELLABEL;

    static {
        NFDWindowHandle.createSafe(NULL);

        var layout = __struct(
            __member(POINTER_SIZE),
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(NFDWindowHandle.SIZEOF, NFDWindowHandle.ALIGNOF),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        FILTERLIST = layout.offsetof(0);
        FILTERCOUNT = layout.offsetof(1);
        DEFAULTPATH = layout.offsetof(2);
        DEFAULTNAME = layout.offsetof(3);
        PARENTWINDOW = layout.offsetof(4);
        TITLE = layout.offsetof(5);
        ACCEPTLABEL = layout.offsetof(6);
        CANCELLABEL = layout.offsetof(7);
    }

    protected NFDSaveDialogArgs(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected NFDSaveDialogArgs create(long address, @Nullable ByteBuffer container) {
        return new NFDSaveDialogArgs(address, container);
    }

    /**
     * Creates a {@code NFDSaveDialogArgs} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public NFDSaveDialogArgs(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link NFDFilterItem.Buffer} view of the struct array pointed to by the {@code filterList} field. */
    public @NativeType("nfdfilteritem_t const *") NFDFilterItem.@Nullable Buffer filterList() { return nfilterList(address()); }
    /** @return the value of the {@code filterCount} field. */
    public @NativeType("nfdfiltersize_t") int filterCount() { return nfilterCount(address()); }
    /** @return a {@link ByteBuffer} view of the null-terminated string pointed to by the {@code defaultPath} field. */
    public @Nullable @NativeType("nfdchar_t const *") ByteBuffer defaultPath() { return ndefaultPath(address()); }
    /** @return the null-terminated string pointed to by the {@code defaultPath} field. */
    public @Nullable @NativeType("nfdchar_t const *") String defaultPathString() { return ndefaultPathString(address()); }
    /** @return a {@link ByteBuffer} view of the null-terminated string pointed to by the {@code defaultName} field. */
    public @Nullable @NativeType("nfdchar_t const *") ByteBuffer defaultName() { return ndefaultName(address()); }
    /** @return the null-terminated string pointed to by the {@code defaultName} field. */
    public @Nullable @NativeType("nfdchar_t const *") String defaultNameString() { return ndefaultNameString(address()); }
    /** @return a {@link NFDWindowHandle} view of the {@code parentWindow} field. */
    public @NativeType("nfdwindowhandle_t") NFDWindowHandle parentWindow() { return nparentWindow(address()); }
    /** @return a {@link ByteBuffer} view of the null-terminated string pointed to by the {@code title} field. */
    public @Nullable @NativeType("nfdchar_t const *") ByteBuffer title() { return ntitle(address()); }
    /** @return the null-terminated string pointed to by the {@code title} field. */
    public @Nullable @NativeType("nfdchar_t const *") String titleString() { return ntitleString(address()); }
    /** @return a {@link ByteBuffer} view of the null-terminated string pointed to by the {@code acceptLabel} field. */
    public @Nullable @NativeType("nfdchar_t const *") ByteBuffer acceptLabel() { return nacceptLabel(address()); }
    /** @return the null-terminated string pointed to by the {@code acceptLabel} field. */
    public @Nullable @NativeType("nfdchar_t const *") String acceptLabelString() { return nacceptLabelString(address()); }
    /** @return a {@link ByteBuffer} view of the null-terminated string pointed to by the {@code cancelLabel} field. */
    public @Nullable @NativeType("nfdchar_t const *") ByteBuffer cancelLabel() { return ncancelLabel(address()); }
    /** @return the null-terminated string pointed to by the {@code cancelLabel} field. */
    public @Nullable @NativeType("nfdchar_t const *") String cancelLabelString() { return ncancelLabelString(address()); }

    /** Sets the address of the specified {@link NFDFilterItem.Buffer} to the {@code filterList} field. */
    public NFDSaveDialogArgs filterList(@NativeType("nfdfilteritem_t const *") NFDFilterItem.@Nullable Buffer value) { nfilterList(address(), value); return this; }
    /** Sets the address of the specified encoded string to the {@code defaultPath} field. */
    public NFDSaveDialogArgs defaultPath(@Nullable @NativeType("nfdchar_t const *") ByteBuffer value) { ndefaultPath(address(), value); return this; }
    /** Sets the address of the specified encoded string to the {@code defaultName} field. */
    public NFDSaveDialogArgs defaultName(@Nullable @NativeType("nfdchar_t const *") ByteBuffer value) { ndefaultName(address(), value); return this; }
    /** Copies the specified {@link NFDWindowHandle} to the {@code parentWindow} field. */
    public NFDSaveDialogArgs parentWindow(@NativeType("nfdwindowhandle_t") NFDWindowHandle value) { nparentWindow(address(), value); return this; }
    /** Passes the {@code parentWindow} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NFDSaveDialogArgs parentWindow(java.util.function.Consumer<NFDWindowHandle> consumer) { consumer.accept(parentWindow()); return this; }
    /** Sets the address of the specified encoded string to the {@code title} field. */
    public NFDSaveDialogArgs title(@Nullable @NativeType("nfdchar_t const *") ByteBuffer value) { ntitle(address(), value); return this; }
    /** Sets the address of the specified encoded string to the {@code acceptLabel} field. */
    public NFDSaveDialogArgs acceptLabel(@Nullable @NativeType("nfdchar_t const *") ByteBuffer value) { nacceptLabel(address(), value); return this; }
    /** Sets the address of the specified encoded string to the {@code cancelLabel} field. */
    public NFDSaveDialogArgs cancelLabel(@Nullable @NativeType("nfdchar_t const *") ByteBuffer value) { ncancelLabel(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public NFDSaveDialogArgs set(
        NFDFilterItem.@Nullable Buffer filterList,
        @Nullable ByteBuffer defaultPath,
        @Nullable ByteBuffer defaultName,
        NFDWindowHandle parentWindow,
        @Nullable ByteBuffer title,
        @Nullable ByteBuffer acceptLabel,
        @Nullable ByteBuffer cancelLabel
    ) {
        filterList(filterList);
        defaultPath(defaultPath);
        defaultName(defaultName);
        parentWindow(parentWindow);
        title(title);
        acceptLabel(acceptLabel);
        cancelLabel(cancelLabel);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public NFDSaveDialogArgs set(NFDSaveDialogArgs src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code NFDSaveDialogArgs} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static NFDSaveDialogArgs malloc() {
        return new NFDSaveDialogArgs(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code NFDSaveDialogArgs} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static NFDSaveDialogArgs calloc() {
        return new NFDSaveDialogArgs(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code NFDSaveDialogArgs} instance allocated with {@link BufferUtils}. */
    public static NFDSaveDialogArgs create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new NFDSaveDialogArgs(memAddress(container), container);
    }

    /** Returns a new {@code NFDSaveDialogArgs} instance for the specified memory address. */
    public static NFDSaveDialogArgs create(long address) {
        return new NFDSaveDialogArgs(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable NFDSaveDialogArgs createSafe(long address) {
        return address == NULL ? null : new NFDSaveDialogArgs(address, null);
    }

    /**
     * Returns a new {@link NFDSaveDialogArgs.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static NFDSaveDialogArgs.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link NFDSaveDialogArgs.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static NFDSaveDialogArgs.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link NFDSaveDialogArgs.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static NFDSaveDialogArgs.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link NFDSaveDialogArgs.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static NFDSaveDialogArgs.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static NFDSaveDialogArgs.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code NFDSaveDialogArgs} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static NFDSaveDialogArgs malloc(MemoryStack stack) {
        return new NFDSaveDialogArgs(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code NFDSaveDialogArgs} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static NFDSaveDialogArgs calloc(MemoryStack stack) {
        return new NFDSaveDialogArgs(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link NFDSaveDialogArgs.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static NFDSaveDialogArgs.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link NFDSaveDialogArgs.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static NFDSaveDialogArgs.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #filterList() filterList}. */
    public static NFDFilterItem.@Nullable Buffer nfilterList(long struct) { return NFDFilterItem.createSafe(memGetAddress(struct + NFDSaveDialogArgs.FILTERLIST), nfilterCount(struct)); }
    /** Unsafe version of {@link #filterCount() filterCount}. */
    public static int nfilterCount(long struct) { return memGetInt(struct + NFDSaveDialogArgs.FILTERCOUNT); }
    /** Unsafe version of {@link #defaultPath() defaultPath}. */
    public static @Nullable ByteBuffer ndefaultPath(long struct) { return memByteBufferNT1Safe(memGetAddress(struct + NFDSaveDialogArgs.DEFAULTPATH)); }
    /** Unsafe version of {@link #defaultPathString() defaultPathString}. */
    public static @Nullable String ndefaultPathString(long struct) { return memUTF8Safe(memGetAddress(struct + NFDSaveDialogArgs.DEFAULTPATH)); }
    /** Unsafe version of {@link #defaultName() defaultName}. */
    public static @Nullable ByteBuffer ndefaultName(long struct) { return memByteBufferNT1Safe(memGetAddress(struct + NFDSaveDialogArgs.DEFAULTNAME)); }
    /** Unsafe version of {@link #defaultNameString() defaultNameString}. */
    public static @Nullable String ndefaultNameString(long struct) { return memUTF8Safe(memGetAddress(struct + NFDSaveDialogArgs.DEFAULTNAME)); }
    /** Unsafe version of {@link #parentWindow() parentWindow}. */
    public static NFDWindowHandle nparentWindow(long struct) { return NFDWindowHandle.create(struct + NFDSaveDialogArgs.PARENTWINDOW); }
    /** Unsafe version of {@link #title() title}. */
    public static @Nullable ByteBuffer ntitle(long struct) { return memByteBufferNT1Safe(memGetAddress(struct + NFDSaveDialogArgs.TITLE)); }
    /** Unsafe version of {@link #titleString() titleString}. */
    public static @Nullable String ntitleString(long struct) { return memUTF8Safe(memGetAddress(struct + NFDSaveDialogArgs.TITLE)); }
    /** Unsafe version of {@link #acceptLabel() acceptLabel}. */
    public static @Nullable ByteBuffer nacceptLabel(long struct) { return memByteBufferNT1Safe(memGetAddress(struct + NFDSaveDialogArgs.ACCEPTLABEL)); }
    /** Unsafe version of {@link #acceptLabelString() acceptLabelString}. */
    public static @Nullable String nacceptLabelString(long struct) { return memUTF8Safe(memGetAddress(struct + NFDSaveDialogArgs.ACCEPTLABEL)); }
    /** Unsafe version of {@link #cancelLabel() cancelLabel}. */
    public static @Nullable ByteBuffer ncancelLabel(long struct) { return memByteBufferNT1Safe(memGetAddress(struct + NFDSaveDialogArgs.CANCELLABEL)); }
    /** Unsafe version of {@link #cancelLabelString() cancelLabelString}. */
    public static @Nullable String ncancelLabelString(long struct) { return memUTF8Safe(memGetAddress(struct + NFDSaveDialogArgs.CANCELLABEL)); }

    /** Unsafe version of {@link #filterList(NFDFilterItem.Buffer) filterList}. */
    public static void nfilterList(long struct, NFDFilterItem.@Nullable Buffer value) {
        memPutAddress(struct + NFDSaveDialogArgs.FILTERLIST, memAddressSafe(value));
        nfilterCount(struct, value == null ? 0 : value.remaining());
    }
    /** Sets the specified value to the {@code filterCount} field of the specified {@code struct}. */
    public static void nfilterCount(long struct, int value) { memPutInt(struct + NFDSaveDialogArgs.FILTERCOUNT, value); }
    /** Unsafe version of {@link #defaultPath(ByteBuffer) defaultPath}. */
    public static void ndefaultPath(long struct, @Nullable ByteBuffer value) {
        if (CHECKS) {
            checkNT1Safe(value);
        }
        memPutAddress(struct + NFDSaveDialogArgs.DEFAULTPATH, memAddressSafe(value));
    }
    /** Unsafe version of {@link #defaultName(ByteBuffer) defaultName}. */
    public static void ndefaultName(long struct, @Nullable ByteBuffer value) {
        if (CHECKS) {
            checkNT1Safe(value);
        }
        memPutAddress(struct + NFDSaveDialogArgs.DEFAULTNAME, memAddressSafe(value));
    }
    /** Unsafe version of {@link #parentWindow(NFDWindowHandle) parentWindow}. */
    public static void nparentWindow(long struct, NFDWindowHandle value) { memCopy(value.address(), struct + NFDSaveDialogArgs.PARENTWINDOW, NFDWindowHandle.SIZEOF); }
    /** Unsafe version of {@link #title(ByteBuffer) title}. */
    public static void ntitle(long struct, @Nullable ByteBuffer value) {
        if (CHECKS) {
            checkNT1Safe(value);
        }
        memPutAddress(struct + NFDSaveDialogArgs.TITLE, memAddressSafe(value));
    }
    /** Unsafe version of {@link #acceptLabel(ByteBuffer) acceptLabel}. */
    public static void nacceptLabel(long struct, @Nullable ByteBuffer value) {
        if (CHECKS) {
            checkNT1Safe(value);
        }
        memPutAddress(struct + NFDSaveDialogArgs.ACCEPTLABEL, memAddressSafe(value));
    }
    /** Unsafe version of {@link #cancelLabel(ByteBuffer) cancelLabel}. */
    public static void ncancelLabel(long struct, @Nullable ByteBuffer value) {
        if (CHECKS) {
            checkNT1Safe(value);
        }
        memPutAddress(struct + NFDSaveDialogArgs.CANCELLABEL, memAddressSafe(value));
    }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        int filterCount = nfilterCount(struct);
        if (filterCount != 0) {
            var filterList = memGetAddress(struct + NFDSaveDialogArgs.FILTERLIST);
            check(filterList);
            validate(filterList, filterCount, NFDFilterItem.SIZEOF, NFDFilterItem::validate);
        }
    }

    // -----------------------------------

    /** An array of {@link NFDSaveDialogArgs} structs. */
    public static class Buffer extends StructBuffer<NFDSaveDialogArgs, Buffer> implements NativeResource {

        private static final NFDSaveDialogArgs ELEMENT_FACTORY = NFDSaveDialogArgs.create(-1L);

        /**
         * Creates a new {@code NFDSaveDialogArgs.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link NFDSaveDialogArgs#SIZEOF}, and its mark will be undefined.</p>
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
        protected NFDSaveDialogArgs getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link NFDFilterItem.Buffer} view of the struct array pointed to by the {@code filterList} field. */
        public @NativeType("nfdfilteritem_t const *") NFDFilterItem.@Nullable Buffer filterList() { return NFDSaveDialogArgs.nfilterList(address()); }
        /** @return the value of the {@code filterCount} field. */
        public @NativeType("nfdfiltersize_t") int filterCount() { return NFDSaveDialogArgs.nfilterCount(address()); }
        /** @return a {@link ByteBuffer} view of the null-terminated string pointed to by the {@code defaultPath} field. */
        public @Nullable @NativeType("nfdchar_t const *") ByteBuffer defaultPath() { return NFDSaveDialogArgs.ndefaultPath(address()); }
        /** @return the null-terminated string pointed to by the {@code defaultPath} field. */
        public @Nullable @NativeType("nfdchar_t const *") String defaultPathString() { return NFDSaveDialogArgs.ndefaultPathString(address()); }
        /** @return a {@link ByteBuffer} view of the null-terminated string pointed to by the {@code defaultName} field. */
        public @Nullable @NativeType("nfdchar_t const *") ByteBuffer defaultName() { return NFDSaveDialogArgs.ndefaultName(address()); }
        /** @return the null-terminated string pointed to by the {@code defaultName} field. */
        public @Nullable @NativeType("nfdchar_t const *") String defaultNameString() { return NFDSaveDialogArgs.ndefaultNameString(address()); }
        /** @return a {@link NFDWindowHandle} view of the {@code parentWindow} field. */
        public @NativeType("nfdwindowhandle_t") NFDWindowHandle parentWindow() { return NFDSaveDialogArgs.nparentWindow(address()); }
        /** @return a {@link ByteBuffer} view of the null-terminated string pointed to by the {@code title} field. */
        public @Nullable @NativeType("nfdchar_t const *") ByteBuffer title() { return NFDSaveDialogArgs.ntitle(address()); }
        /** @return the null-terminated string pointed to by the {@code title} field. */
        public @Nullable @NativeType("nfdchar_t const *") String titleString() { return NFDSaveDialogArgs.ntitleString(address()); }
        /** @return a {@link ByteBuffer} view of the null-terminated string pointed to by the {@code acceptLabel} field. */
        public @Nullable @NativeType("nfdchar_t const *") ByteBuffer acceptLabel() { return NFDSaveDialogArgs.nacceptLabel(address()); }
        /** @return the null-terminated string pointed to by the {@code acceptLabel} field. */
        public @Nullable @NativeType("nfdchar_t const *") String acceptLabelString() { return NFDSaveDialogArgs.nacceptLabelString(address()); }
        /** @return a {@link ByteBuffer} view of the null-terminated string pointed to by the {@code cancelLabel} field. */
        public @Nullable @NativeType("nfdchar_t const *") ByteBuffer cancelLabel() { return NFDSaveDialogArgs.ncancelLabel(address()); }
        /** @return the null-terminated string pointed to by the {@code cancelLabel} field. */
        public @Nullable @NativeType("nfdchar_t const *") String cancelLabelString() { return NFDSaveDialogArgs.ncancelLabelString(address()); }

        /** Sets the address of the specified {@link NFDFilterItem.Buffer} to the {@code filterList} field. */
        public NFDSaveDialogArgs.Buffer filterList(@NativeType("nfdfilteritem_t const *") NFDFilterItem.@Nullable Buffer value) { NFDSaveDialogArgs.nfilterList(address(), value); return this; }
        /** Sets the address of the specified encoded string to the {@code defaultPath} field. */
        public NFDSaveDialogArgs.Buffer defaultPath(@Nullable @NativeType("nfdchar_t const *") ByteBuffer value) { NFDSaveDialogArgs.ndefaultPath(address(), value); return this; }
        /** Sets the address of the specified encoded string to the {@code defaultName} field. */
        public NFDSaveDialogArgs.Buffer defaultName(@Nullable @NativeType("nfdchar_t const *") ByteBuffer value) { NFDSaveDialogArgs.ndefaultName(address(), value); return this; }
        /** Copies the specified {@link NFDWindowHandle} to the {@code parentWindow} field. */
        public NFDSaveDialogArgs.Buffer parentWindow(@NativeType("nfdwindowhandle_t") NFDWindowHandle value) { NFDSaveDialogArgs.nparentWindow(address(), value); return this; }
        /** Passes the {@code parentWindow} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NFDSaveDialogArgs.Buffer parentWindow(java.util.function.Consumer<NFDWindowHandle> consumer) { consumer.accept(parentWindow()); return this; }
        /** Sets the address of the specified encoded string to the {@code title} field. */
        public NFDSaveDialogArgs.Buffer title(@Nullable @NativeType("nfdchar_t const *") ByteBuffer value) { NFDSaveDialogArgs.ntitle(address(), value); return this; }
        /** Sets the address of the specified encoded string to the {@code acceptLabel} field. */
        public NFDSaveDialogArgs.Buffer acceptLabel(@Nullable @NativeType("nfdchar_t const *") ByteBuffer value) { NFDSaveDialogArgs.nacceptLabel(address(), value); return this; }
        /** Sets the address of the specified encoded string to the {@code cancelLabel} field. */
        public NFDSaveDialogArgs.Buffer cancelLabel(@Nullable @NativeType("nfdchar_t const *") ByteBuffer value) { NFDSaveDialogArgs.ncancelLabel(address(), value); return this; }

    }

}