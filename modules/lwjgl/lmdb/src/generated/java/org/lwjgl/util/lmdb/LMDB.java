/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.lmdb;

import org.jspecify.annotations.*;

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

public class LMDB {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary LMDB = Library.loadNative(LMDB.class, "org.lwjgl.lmdb", Configuration.LMDB_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_lmdb")), true);

    static { apiSetupAllocator(LMDB); }

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(LMDB, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("mdb_")
    public interface Binding {
        @FFMPointer long version(@FFMNullable @FFMPointer long major, @FFMNullable @FFMPointer long minor, @FFMNullable @FFMPointer long patch);
        @FFMPointer long strerror(int err);
        int env_create(@FFMPointer long env);
        int env_open(@FFMPointer long env, @FFMPointer long path, @FFMUnsigned int flags, int mode);
        int env_copy(@FFMPointer long env, @FFMPointer long path);
        int env_copy2(@FFMPointer long env, @FFMPointer long path, @FFMUnsigned int flags);
        int env_incr_dump(@FFMPointer long env, @FFMPointer long path, long txnid);
        int env_stat(@FFMPointer long env, @FFMPointer long stat);
        int env_info(@FFMPointer long env, @FFMPointer long stat);
        int env_sync(@FFMPointer long env, @FFMBooleanInt boolean force);
        void env_close(@FFMNullable @FFMPointer long env);
        int env_set_flags(@FFMPointer long env, @FFMUnsigned int flags, @FFMBooleanInt boolean onoff);
        int env_get_flags(@FFMPointer long env, @FFMPointer long flags);
        int env_get_path(@FFMPointer long env, @FFMPointer long path);
        int env_set_mapsize(@FFMPointer long env, long size);
        int env_set_pagesize(@FFMPointer long env, int size);
        int env_set_maxreaders(@FFMPointer long env, @FFMUnsigned int readers);
        int env_get_maxreaders(@FFMPointer long env, @FFMPointer long readers);
        int env_set_maxdbs(@FFMPointer long env, @FFMUnsigned int dbs);
        int env_get_maxkeysize(@FFMPointer long env);
        int env_set_userctx(@FFMPointer long env, @FFMNullable @FFMPointer long ctx);
        @FFMPointer long env_get_userctx(@FFMPointer long env);
        int env_set_encrypt(@FFMPointer long env, @FFMPointer long func, @FFMPointer long key, @FFMUnsigned int size);
        int env_set_checksum(@FFMPointer long env, @FFMPointer long func, @FFMUnsigned int size);
        int txn_begin(@FFMPointer long env, @FFMNullable @FFMPointer long parent, @FFMUnsigned int flags, @FFMPointer long txn);
        @FFMPointer long txn_env(@FFMPointer long txn);
        long txn_id(@FFMPointer long txn);
        int txn_flags(@FFMPointer long txn, @FFMPointer long flags);
        int txn_commit(@FFMPointer long txn);
        int txn_prepare(@FFMPointer long txn);
        int env_rollback(@FFMPointer long env, long txnid);
        void txn_abort(@FFMNullable @FFMPointer long txn);
        void txn_reset(@FFMNullable @FFMPointer long txn);
        int txn_renew(@FFMPointer long txn);
        int dbi_open(@FFMPointer long txn, @FFMNullable @FFMPointer long name, @FFMUnsigned int flags, @FFMPointer long dbi);
        int stat(@FFMPointer long txn, @FFMUnsigned int dbi, @FFMPointer long stat);
        int dbi_flags(@FFMPointer long txn, @FFMUnsigned int dbi, @FFMPointer long flags);
        void dbi_close(@FFMPointer long env, @FFMUnsigned int dbi);
        int drop(@FFMPointer long txn, @FFMUnsigned int dbi, @FFMBooleanInt boolean del);
        int set_compare(@FFMPointer long txn, @FFMUnsigned int dbi, @FFMPointer long cmp);
        int set_dupsort(@FFMPointer long txn, @FFMUnsigned int dbi, @FFMPointer long cmp);
        int set_relfunc(@FFMPointer long txn, @FFMUnsigned int dbi, @FFMPointer long rel);
        int set_relctx(@FFMPointer long txn, @FFMUnsigned int dbi, @FFMNullable @FFMPointer long ctx);
        int get(@FFMPointer long txn, @FFMUnsigned int dbi, @FFMPointer long key, @FFMPointer long data);
        int put(@FFMPointer long txn, @FFMUnsigned int dbi, @FFMPointer long key, @FFMPointer long data, @FFMUnsigned int flags);
        int del(@FFMPointer long txn, @FFMUnsigned int dbi, @FFMPointer long key, @FFMNullable @FFMPointer long data);
        int cursor_open(@FFMPointer long txn, @FFMUnsigned int dbi, @FFMPointer long cursor);
        void cursor_close(@FFMNullable @FFMPointer long cursor);
        int cursor_renew(@FFMPointer long txn, @FFMNullable @FFMPointer long cursor);
        @FFMPointer long cursor_txn(@FFMNullable @FFMPointer long cursor);
        int cursor_dbi(@FFMNullable @FFMPointer long cursor);
        @FFMBooleanInt boolean cursor_is_db(@FFMNullable @FFMPointer long cursor);
        int cursor_get(@FFMNullable @FFMPointer long cursor, @FFMPointer long key, @FFMPointer long data, @FFMUnsigned int op);
        int cursor_put(@FFMNullable @FFMPointer long cursor, @FFMPointer long key, @FFMPointer long data, @FFMUnsigned int flags);
        int cursor_del(@FFMNullable @FFMPointer long cursor, @FFMUnsigned int flags);
        int cursor_count(@FFMNullable @FFMPointer long cursor, @FFMPointer long countp);
        int cmp(@FFMPointer long txn, @FFMUnsigned int dbi, @FFMPointer long a, @FFMPointer long b);
        int dcmp(@FFMPointer long txn, @FFMUnsigned int dbi, @FFMPointer long a, @FFMPointer long b);
        int reader_list(@FFMPointer long env, @FFMPointer long func, @FFMNullable @FFMPointer long ctx);
        int reader_check(@FFMPointer long env, @FFMNullable @FFMPointer long dead);
    }

    /** Returns the lmdb {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return LMDB;
    }

    public static final int
        MDB_VERSION_MAJOR = 1,
        MDB_VERSION_MINOR = 0,
        MDB_VERSION_PATCH = 2;

    public static final int MDB_VERSION_FULL = (MDB_VERSION_MAJOR << 24) | (MDB_VERSION_MINOR << 16) | MDB_VERSION_PATCH;

    public static final String MDB_VERSION_DATE = "Aug 6, 2026";

    public static final String MDB_VERSION_STRING = String.format("LMDB %d.%d.%d: (%s)", MDB_VERSION_MAJOR, MDB_VERSION_MINOR, MDB_VERSION_PATCH, MDB_VERSION_DATE);

    public static final int
        MDB_FIXEDMAP     = 0x1,
        MDB_ENCRYPT      = 0x2000,
        MDB_NOSUBDIR     = 0x4000,
        MDB_NOSYNC       = 0x10000,
        MDB_RDONLY       = 0x20000,
        MDB_NOMETASYNC   = 0x40000,
        MDB_WRITEMAP     = 0x80000,
        MDB_MAPASYNC     = 0x100000,
        MDB_NOTLS        = 0x200000,
        MDB_NOLOCK       = 0x400000,
        MDB_NORDAHEAD    = 0x800000,
        MDB_NOMEMINIT    = 0x1000000,
        MDB_PREVSNAPSHOT = 0x2000000,
        MDB_REMAP_CHUNKS = 0x4000000;

    public static final int
        MDB_REVERSEKEY = 0x2,
        MDB_DUPSORT    = 0x4,
        MDB_INTEGERKEY = 0x8,
        MDB_DUPFIXED   = 0x10,
        MDB_INTEGERDUP = 0x20,
        MDB_REVERSEDUP = 0x40,
        MDB_CREATE     = 0x40000;

    public static final int
        MDB_NOOVERWRITE = 0x10,
        MDB_NODUPDATA   = 0x20,
        MDB_CURRENT     = 0x40,
        MDB_RESERVE     = 0x10000,
        MDB_APPEND      = 0x20000,
        MDB_APPENDDUP   = 0x40000,
        MDB_MULTIPLE    = 0x80000;

    public static final int MDB_CP_COMPACT = 0x1;

    public static final int
        MDB_FIRST          = 0,
        MDB_FIRST_DUP      = 1,
        MDB_GET_BOTH       = 2,
        MDB_GET_BOTH_RANGE = 3,
        MDB_GET_CURRENT    = 4,
        MDB_GET_MULTIPLE   = 5,
        MDB_LAST           = 6,
        MDB_LAST_DUP       = 7,
        MDB_NEXT           = 8,
        MDB_NEXT_DUP       = 9,
        MDB_NEXT_MULTIPLE  = 10,
        MDB_NEXT_NODUP     = 11,
        MDB_PREV           = 12,
        MDB_PREV_DUP       = 13,
        MDB_PREV_NODUP     = 14,
        MDB_SET            = 15,
        MDB_SET_KEY        = 16,
        MDB_SET_RANGE      = 17,
        MDB_PREV_MULTIPLE  = 18;

    public static final int
        MDB_SUCCESS          = 0,
        MDB_KEYEXIST         = -30799,
        MDB_NOTFOUND         = -30798,
        MDB_PAGE_NOTFOUND    = -30797,
        MDB_CORRUPTED        = -30796,
        MDB_PANIC            = -30795,
        MDB_VERSION_MISMATCH = -30794,
        MDB_INVALID          = -30793,
        MDB_MAP_FULL         = -30792,
        MDB_DBS_FULL         = -30791,
        MDB_READERS_FULL     = -30790,
        MDB_TLS_FULL         = -30789,
        MDB_TXN_FULL         = -30788,
        MDB_CURSOR_FULL      = -30787,
        MDB_PAGE_FULL        = -30786,
        MDB_MAP_RESIZED      = -30785,
        MDB_INCOMPATIBLE     = -30784,
        MDB_BAD_RSLOT        = -30783,
        MDB_BAD_TXN          = -30782,
        MDB_BAD_VALSIZE      = -30781,
        MDB_BAD_DBI          = -30780,
        MDB_PROBLEM          = -30779,
        MDB_BAD_CHECKSUM     = -30778,
        MDB_CRYPTO_FAIL      = -30777,
        MDB_ENV_ENCRYPTION   = -30776,
        MDB_TXN_PENDING      = -30775,
        MDB_CANT_ROLLBACK    = -30774,
        MDB_DBIS_BUSY        = -30773,
        MDB_SHORT_WRITE      = -30772,
        MDB_ENV_BUSY         = -30771,
        MDB_IS_READONLY      = -30770,
        MDB_ADDR_BUSY        = -30769,
        MDB_LAST_ERRCODE     = MDB_ADDR_BUSY;

    protected LMDB() {
        throw new UnsupportedOperationException();
    }

    // --- [ mdb_version ] ---

    /** {@code char * mdb_version(int * major, int * minor, int * patch)} */
    public static @Nullable @NativeType("char *") String mdb_version(@Nullable @NativeType("int *") IntBuffer major, @Nullable @NativeType("int *") IntBuffer minor, @Nullable @NativeType("int *") IntBuffer patch) {
        if (CHECKS) {
            checkSafe(major, 1);
            checkSafe(minor, 1);
            checkSafe(patch, 1);
        }
        var __result = $.version(memAddressSafe(major), memAddressSafe(minor), memAddressSafe(patch));
        return memASCIISafe(__result);
    }

    // --- [ mdb_strerror ] ---

    /** {@code char * mdb_strerror(int err)} */
    public static @NativeType("char *") String mdb_strerror(int err) {
        var __result = $.strerror(err);
        return memASCII(__result);
    }

    // --- [ mdb_env_create ] ---

    /** {@code int mdb_env_create(MDB_env ** env)} */
    public static int mdb_env_create(@NativeType("MDB_env **") PointerBuffer env) {
        if (CHECKS) {
            check(env, 1);
        }
        return $.env_create(memAddress(env));
    }

    // --- [ mdb_env_open ] ---

    /** {@code int mdb_env_open(MDB_env * env, char const * path, unsigned int flags, mdb_mode_t mode)} */
    public static int mdb_env_open(@NativeType("MDB_env *") long env, @NativeType("char const *") ByteBuffer path, @NativeType("unsigned int") int flags, @NativeType("mdb_mode_t") int mode) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.env_open(env, memAddress(path), flags, mode);
    }

    /** {@code int mdb_env_open(MDB_env * env, char const * path, unsigned int flags, mdb_mode_t mode)} */
    public static int mdb_env_open(@NativeType("MDB_env *") long env, @NativeType("char const *") CharSequence path, @NativeType("unsigned int") int flags, @NativeType("mdb_mode_t") int mode) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.env_open(env, pathEncoded, flags, mode);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ mdb_env_copy ] ---

    /** {@code int mdb_env_copy(MDB_env * env, char const * path)} */
    public static int mdb_env_copy(@NativeType("MDB_env *") long env, @NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.env_copy(env, memAddress(path));
    }

    /** {@code int mdb_env_copy(MDB_env * env, char const * path)} */
    public static int mdb_env_copy(@NativeType("MDB_env *") long env, @NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.env_copy(env, pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ mdb_env_copy2 ] ---

    /** {@code int mdb_env_copy2(MDB_env * env, char const * path, unsigned int flags)} */
    public static int mdb_env_copy2(@NativeType("MDB_env *") long env, @NativeType("char const *") ByteBuffer path, @NativeType("unsigned int") int flags) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.env_copy2(env, memAddress(path), flags);
    }

    /** {@code int mdb_env_copy2(MDB_env * env, char const * path, unsigned int flags)} */
    public static int mdb_env_copy2(@NativeType("MDB_env *") long env, @NativeType("char const *") CharSequence path, @NativeType("unsigned int") int flags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.env_copy2(env, pathEncoded, flags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ mdb_env_incr_dump ] ---

    /** {@code int mdb_env_incr_dump(MDB_env * env, char const * path, size_t txnid)} */
    public static int mdb_env_incr_dump(@NativeType("MDB_env *") long env, @NativeType("char const *") ByteBuffer path, @NativeType("size_t") long txnid) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.env_incr_dump(env, memAddress(path), txnid);
    }

    /** {@code int mdb_env_incr_dump(MDB_env * env, char const * path, size_t txnid)} */
    public static int mdb_env_incr_dump(@NativeType("MDB_env *") long env, @NativeType("char const *") CharSequence path, @NativeType("size_t") long txnid) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.env_incr_dump(env, pathEncoded, txnid);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ mdb_env_stat ] ---

    /** {@code int mdb_env_stat(MDB_env * env, MDB_stat * stat)} */
    public static int mdb_env_stat(@NativeType("MDB_env *") long env, @NativeType("MDB_stat *") MDBStat stat) {
        return $.env_stat(env, stat.address());
    }

    // --- [ mdb_env_info ] ---

    /** {@code int mdb_env_info(MDB_env * env, MDB_envinfo * stat)} */
    public static int mdb_env_info(@NativeType("MDB_env *") long env, @NativeType("MDB_envinfo *") MDBEnvInfo stat) {
        return $.env_info(env, stat.address());
    }

    // --- [ mdb_env_sync ] ---

    /** {@code int mdb_env_sync(MDB_env * env, int force)} */
    public static int mdb_env_sync(@NativeType("MDB_env *") long env, @NativeType("int") boolean force) {
        return $.env_sync(env, force);
    }

    // --- [ mdb_env_close ] ---

    /** {@code void mdb_env_close(MDB_env * env)} */
    public static void mdb_env_close(@NativeType("MDB_env *") long env) {
        $.env_close(env);
    }

    // --- [ mdb_env_set_flags ] ---

    /** {@code int mdb_env_set_flags(MDB_env * env, unsigned int flags, int onoff)} */
    public static int mdb_env_set_flags(@NativeType("MDB_env *") long env, @NativeType("unsigned int") int flags, @NativeType("int") boolean onoff) {
        return $.env_set_flags(env, flags, onoff);
    }

    // --- [ mdb_env_get_flags ] ---

    /** {@code int mdb_env_get_flags(MDB_env * env, unsigned int * flags)} */
    public static int mdb_env_get_flags(@NativeType("MDB_env *") long env, @NativeType("unsigned int *") IntBuffer flags) {
        if (CHECKS) {
            check(flags, 1);
        }
        return $.env_get_flags(env, memAddress(flags));
    }

    // --- [ mdb_env_get_path ] ---

    /** {@code int mdb_env_get_path(MDB_env * env, char const ** path)} */
    public static int mdb_env_get_path(@NativeType("MDB_env *") long env, @NativeType("char const **") PointerBuffer path) {
        if (CHECKS) {
            check(path, 1);
        }
        return $.env_get_path(env, memAddress(path));
    }

    // --- [ mdb_env_set_mapsize ] ---

    /** {@code int mdb_env_set_mapsize(MDB_env * env, mdb_size_t size)} */
    public static int mdb_env_set_mapsize(@NativeType("MDB_env *") long env, @NativeType("mdb_size_t") long size) {
        return $.env_set_mapsize(env, size);
    }

    // --- [ mdb_env_set_pagesize ] ---

    /** {@code int mdb_env_set_pagesize(MDB_env * env, int size)} */
    public static int mdb_env_set_pagesize(@NativeType("MDB_env *") long env, int size) {
        return $.env_set_pagesize(env, size);
    }

    // --- [ mdb_env_set_maxreaders ] ---

    /** {@code int mdb_env_set_maxreaders(MDB_env * env, unsigned int readers)} */
    public static int mdb_env_set_maxreaders(@NativeType("MDB_env *") long env, @NativeType("unsigned int") int readers) {
        return $.env_set_maxreaders(env, readers);
    }

    // --- [ mdb_env_get_maxreaders ] ---

    /** {@code int mdb_env_get_maxreaders(MDB_env * env, unsigned int * readers)} */
    public static int mdb_env_get_maxreaders(@NativeType("MDB_env *") long env, @NativeType("unsigned int *") IntBuffer readers) {
        if (CHECKS) {
            check(readers, 1);
        }
        return $.env_get_maxreaders(env, memAddress(readers));
    }

    // --- [ mdb_env_set_maxdbs ] ---

    /** {@code int mdb_env_set_maxdbs(MDB_env * env, MDB_dbi dbs)} */
    public static int mdb_env_set_maxdbs(@NativeType("MDB_env *") long env, @NativeType("MDB_dbi") int dbs) {
        return $.env_set_maxdbs(env, dbs);
    }

    // --- [ mdb_env_get_maxkeysize ] ---

    /** {@code int mdb_env_get_maxkeysize(MDB_env * env)} */
    public static int mdb_env_get_maxkeysize(@NativeType("MDB_env *") long env) {
        return $.env_get_maxkeysize(env);
    }

    // --- [ mdb_env_set_userctx ] ---

    /** {@code int mdb_env_set_userctx(MDB_env * env, void * ctx)} */
    public static int mdb_env_set_userctx(@NativeType("MDB_env *") long env, @NativeType("void *") long ctx) {
        return $.env_set_userctx(env, ctx);
    }

    // --- [ mdb_env_get_userctx ] ---

    /** {@code void * mdb_env_get_userctx(MDB_env * env)} */
    public static @NativeType("void *") long mdb_env_get_userctx(@NativeType("MDB_env *") long env) {
        return $.env_get_userctx(env);
    }

    // --- [ mdb_env_set_encrypt ] ---

    /** {@code int mdb_env_set_encrypt(MDB_env * env, MDB_enc_func * func, MDB_val const * key, unsigned int size)} */
    public static int mdb_env_set_encrypt(@NativeType("MDB_env *") long env, @NativeType("MDB_enc_func *") MDBEncFunc func, @NativeType("MDB_val const *") MDBVal key, @NativeType("unsigned int") int size) {
        return $.env_set_encrypt(env, func.address(), key.address(), size);
    }

    // --- [ mdb_env_set_checksum ] ---

    /** {@code int mdb_env_set_checksum(MDB_env * env, MDB_sum_func * func, unsigned int size)} */
    public static int mdb_env_set_checksum(@NativeType("MDB_env *") long env, @NativeType("MDB_sum_func *") MDBSumFunc func, @NativeType("unsigned int") int size) {
        return $.env_set_checksum(env, func.address(), size);
    }

    // --- [ mdb_txn_begin ] ---

    /** {@code int mdb_txn_begin(MDB_env * env, MDB_txn * parent, unsigned int flags, MDB_txn ** txn)} */
    public static int mdb_txn_begin(@NativeType("MDB_env *") long env, @NativeType("MDB_txn *") long parent, @NativeType("unsigned int") int flags, @NativeType("MDB_txn **") PointerBuffer txn) {
        if (CHECKS) {
            check(txn, 1);
        }
        return $.txn_begin(env, parent, flags, memAddress(txn));
    }

    // --- [ mdb_txn_env ] ---

    /** {@code MDB_env * mdb_txn_env(MDB_txn * txn)} */
    public static @NativeType("MDB_env *") long mdb_txn_env(@NativeType("MDB_txn *") long txn) {
        return $.txn_env(txn);
    }

    // --- [ mdb_txn_id ] ---

    /** {@code mdb_size_t mdb_txn_id(MDB_txn * txn)} */
    public static @NativeType("mdb_size_t") long mdb_txn_id(@NativeType("MDB_txn *") long txn) {
        return $.txn_id(txn);
    }

    // --- [ mdb_txn_flags ] ---

    /** {@code int mdb_txn_flags(MDB_txn * txn, unsigned int * flags)} */
    public static int mdb_txn_flags(@NativeType("MDB_txn *") long txn, @NativeType("unsigned int *") IntBuffer flags) {
        if (CHECKS) {
            check(flags, 1);
        }
        return $.txn_flags(txn, memAddress(flags));
    }

    // --- [ mdb_txn_commit ] ---

    /** {@code int mdb_txn_commit(MDB_txn * txn)} */
    public static int mdb_txn_commit(@NativeType("MDB_txn *") long txn) {
        return $.txn_commit(txn);
    }

    // --- [ mdb_txn_prepare ] ---

    /** {@code int mdb_txn_prepare(MDB_txn * txn)} */
    public static int mdb_txn_prepare(@NativeType("MDB_txn *") long txn) {
        return $.txn_prepare(txn);
    }

    // --- [ mdb_env_rollback ] ---

    /** {@code int mdb_env_rollback(MDB_env * env, mdb_size_t txnid)} */
    public static int mdb_env_rollback(@NativeType("MDB_env *") long env, @NativeType("mdb_size_t") long txnid) {
        return $.env_rollback(env, txnid);
    }

    // --- [ mdb_txn_abort ] ---

    /** {@code void mdb_txn_abort(MDB_txn * txn)} */
    public static void mdb_txn_abort(@NativeType("MDB_txn *") long txn) {
        $.txn_abort(txn);
    }

    // --- [ mdb_txn_reset ] ---

    /** {@code void mdb_txn_reset(MDB_txn * txn)} */
    public static void mdb_txn_reset(@NativeType("MDB_txn *") long txn) {
        $.txn_reset(txn);
    }

    // --- [ mdb_txn_renew ] ---

    /** {@code int mdb_txn_renew(MDB_txn * txn)} */
    public static int mdb_txn_renew(@NativeType("MDB_txn *") long txn) {
        return $.txn_renew(txn);
    }

    // --- [ mdb_dbi_open ] ---

    /** {@code int mdb_dbi_open(MDB_txn * txn, char const * name, unsigned int flags, MDB_dbi * dbi)} */
    public static int mdb_dbi_open(@NativeType("MDB_txn *") long txn, @Nullable @NativeType("char const *") ByteBuffer name, @NativeType("unsigned int") int flags, @NativeType("MDB_dbi *") IntBuffer dbi) {
        if (CHECKS) {
            checkNT1Safe(name);
            check(dbi, 1);
        }
        return $.dbi_open(txn, memAddressSafe(name), flags, memAddress(dbi));
    }

    /** {@code int mdb_dbi_open(MDB_txn * txn, char const * name, unsigned int flags, MDB_dbi * dbi)} */
    public static int mdb_dbi_open(@NativeType("MDB_txn *") long txn, @Nullable @NativeType("char const *") CharSequence name, @NativeType("unsigned int") int flags, @NativeType("MDB_dbi *") IntBuffer dbi) {
        if (CHECKS) {
            check(dbi, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(name, true);
            var nameEncoded = name == null ? NULL : stack.getPointerAddress();
            return $.dbi_open(txn, nameEncoded, flags, memAddress(dbi));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ mdb_stat ] ---

    /** {@code int mdb_stat(MDB_txn * txn, MDB_dbi dbi, MDB_stat * stat)} */
    public static int mdb_stat(@NativeType("MDB_txn *") long txn, @NativeType("MDB_dbi") int dbi, @NativeType("MDB_stat *") MDBStat stat) {
        return $.stat(txn, dbi, stat.address());
    }

    // --- [ mdb_dbi_flags ] ---

    /** {@code int mdb_dbi_flags(MDB_txn * txn, MDB_dbi dbi, unsigned int * flags)} */
    public static int mdb_dbi_flags(@NativeType("MDB_txn *") long txn, @NativeType("MDB_dbi") int dbi, @NativeType("unsigned int *") IntBuffer flags) {
        if (CHECKS) {
            check(flags, 1);
        }
        return $.dbi_flags(txn, dbi, memAddress(flags));
    }

    // --- [ mdb_dbi_close ] ---

    /** {@code void mdb_dbi_close(MDB_env * env, MDB_dbi dbi)} */
    public static void mdb_dbi_close(@NativeType("MDB_env *") long env, @NativeType("MDB_dbi") int dbi) {
        $.dbi_close(env, dbi);
    }

    // --- [ mdb_drop ] ---

    /** {@code int mdb_drop(MDB_txn * txn, MDB_dbi dbi, int del)} */
    public static int mdb_drop(@NativeType("MDB_txn *") long txn, @NativeType("MDB_dbi") int dbi, @NativeType("int") boolean del) {
        return $.drop(txn, dbi, del);
    }

    // --- [ mdb_set_compare ] ---

    /** {@code int mdb_set_compare(MDB_txn * txn, MDB_dbi dbi, MDB_cmp_func * cmp)} */
    public static int mdb_set_compare(@NativeType("MDB_txn *") long txn, @NativeType("MDB_dbi") int dbi, @NativeType("MDB_cmp_func *") MDBCmpFunc cmp) {
        return $.set_compare(txn, dbi, cmp.address());
    }

    // --- [ mdb_set_dupsort ] ---

    /** {@code int mdb_set_dupsort(MDB_txn * txn, MDB_dbi dbi, MDB_cmp_func * cmp)} */
    public static int mdb_set_dupsort(@NativeType("MDB_txn *") long txn, @NativeType("MDB_dbi") int dbi, @NativeType("MDB_cmp_func *") MDBCmpFunc cmp) {
        return $.set_dupsort(txn, dbi, cmp.address());
    }

    // --- [ mdb_set_relfunc ] ---

    /** {@code int mdb_set_relfunc(MDB_txn * txn, MDB_dbi dbi, MDB_rel_func * rel)} */
    public static int mdb_set_relfunc(@NativeType("MDB_txn *") long txn, @NativeType("MDB_dbi") int dbi, @NativeType("MDB_rel_func *") MDBRelFunc rel) {
        return $.set_relfunc(txn, dbi, rel.address());
    }

    // --- [ mdb_set_relctx ] ---

    /** {@code int mdb_set_relctx(MDB_txn * txn, MDB_dbi dbi, void * ctx)} */
    public static int mdb_set_relctx(@NativeType("MDB_txn *") long txn, @NativeType("MDB_dbi") int dbi, @NativeType("void *") long ctx) {
        return $.set_relctx(txn, dbi, ctx);
    }

    // --- [ mdb_get ] ---

    /** {@code int mdb_get(MDB_txn * txn, MDB_dbi dbi, MDB_val * key, MDB_val * data)} */
    public static int mdb_get(@NativeType("MDB_txn *") long txn, @NativeType("MDB_dbi") int dbi, @NativeType("MDB_val *") MDBVal key, @NativeType("MDB_val *") MDBVal data) {
        return $.get(txn, dbi, key.address(), data.address());
    }

    // --- [ mdb_put ] ---

    /** {@code int mdb_put(MDB_txn * txn, MDB_dbi dbi, MDB_val * key, MDB_val * data, unsigned int flags)} */
    public static int mdb_put(@NativeType("MDB_txn *") long txn, @NativeType("MDB_dbi") int dbi, @NativeType("MDB_val *") MDBVal key, @NativeType("MDB_val *") MDBVal data, @NativeType("unsigned int") int flags) {
        return $.put(txn, dbi, key.address(), data.address(), flags);
    }

    // --- [ mdb_del ] ---

    /** {@code int mdb_del(MDB_txn * txn, MDB_dbi dbi, MDB_val * key, MDB_val * data)} */
    public static int mdb_del(@NativeType("MDB_txn *") long txn, @NativeType("MDB_dbi") int dbi, @NativeType("MDB_val *") MDBVal key, @Nullable @NativeType("MDB_val *") MDBVal data) {
        return $.del(txn, dbi, key.address(), memAddressSafe(data));
    }

    // --- [ mdb_cursor_open ] ---

    /** {@code int mdb_cursor_open(MDB_txn * txn, MDB_dbi dbi, MDB_cursor ** cursor)} */
    public static int mdb_cursor_open(@NativeType("MDB_txn *") long txn, @NativeType("MDB_dbi") int dbi, @NativeType("MDB_cursor **") PointerBuffer cursor) {
        if (CHECKS) {
            check(cursor, 1);
        }
        return $.cursor_open(txn, dbi, memAddress(cursor));
    }

    // --- [ mdb_cursor_close ] ---

    /** {@code void mdb_cursor_close(MDB_cursor * cursor)} */
    public static void mdb_cursor_close(@NativeType("MDB_cursor *") long cursor) {
        $.cursor_close(cursor);
    }

    // --- [ mdb_cursor_renew ] ---

    /** {@code int mdb_cursor_renew(MDB_txn * txn, MDB_cursor * cursor)} */
    public static int mdb_cursor_renew(@NativeType("MDB_txn *") long txn, @NativeType("MDB_cursor *") long cursor) {
        return $.cursor_renew(txn, cursor);
    }

    // --- [ mdb_cursor_txn ] ---

    /** {@code MDB_txn * mdb_cursor_txn(MDB_cursor * cursor)} */
    public static @NativeType("MDB_txn *") long mdb_cursor_txn(@NativeType("MDB_cursor *") long cursor) {
        return $.cursor_txn(cursor);
    }

    // --- [ mdb_cursor_dbi ] ---

    /** {@code MDB_dbi mdb_cursor_dbi(MDB_cursor * cursor)} */
    public static @NativeType("MDB_dbi") int mdb_cursor_dbi(@NativeType("MDB_cursor *") long cursor) {
        return $.cursor_dbi(cursor);
    }

    // --- [ mdb_cursor_is_db ] ---

    /** {@code int mdb_cursor_is_db(MDB_cursor * cursor)} */
    public static @NativeType("int") boolean mdb_cursor_is_db(@NativeType("MDB_cursor *") long cursor) {
        return $.cursor_is_db(cursor);
    }

    // --- [ mdb_cursor_get ] ---

    /** {@code int mdb_cursor_get(MDB_cursor * cursor, MDB_val * key, MDB_val * data, MDB_cursor_op op)} */
    public static int mdb_cursor_get(@NativeType("MDB_cursor *") long cursor, @NativeType("MDB_val *") MDBVal key, @NativeType("MDB_val *") MDBVal data, @NativeType("MDB_cursor_op") int op) {
        return $.cursor_get(cursor, key.address(), data.address(), op);
    }

    // --- [ mdb_cursor_put ] ---

    /** {@code int mdb_cursor_put(MDB_cursor * cursor, MDB_val * key, MDB_val * data, unsigned int flags)} */
    public static int mdb_cursor_put(@NativeType("MDB_cursor *") long cursor, @NativeType("MDB_val *") MDBVal key, @NativeType("MDB_val *") MDBVal data, @NativeType("unsigned int") int flags) {
        return $.cursor_put(cursor, key.address(), data.address(), flags);
    }

    // --- [ mdb_cursor_del ] ---

    /** {@code int mdb_cursor_del(MDB_cursor * cursor, unsigned int flags)} */
    public static int mdb_cursor_del(@NativeType("MDB_cursor *") long cursor, @NativeType("unsigned int") int flags) {
        return $.cursor_del(cursor, flags);
    }

    // --- [ mdb_cursor_count ] ---

    /** {@code int mdb_cursor_count(MDB_cursor * cursor, mdb_size_t * countp)} */
    public static int mdb_cursor_count(@NativeType("MDB_cursor *") long cursor, @NativeType("mdb_size_t *") PointerBuffer countp) {
        if (CHECKS) {
            check(countp, 1);
        }
        return $.cursor_count(cursor, memAddress(countp));
    }

    // --- [ mdb_cmp ] ---

    /** {@code int mdb_cmp(MDB_txn * txn, MDB_dbi dbi, MDB_val const * a, MDB_val const * b)} */
    public static int mdb_cmp(@NativeType("MDB_txn *") long txn, @NativeType("MDB_dbi") int dbi, @NativeType("MDB_val const *") MDBVal a, @NativeType("MDB_val const *") MDBVal b) {
        return $.cmp(txn, dbi, a.address(), b.address());
    }

    // --- [ mdb_dcmp ] ---

    /** {@code int mdb_dcmp(MDB_txn * txn, MDB_dbi dbi, MDB_val const * a, MDB_val const * b)} */
    public static int mdb_dcmp(@NativeType("MDB_txn *") long txn, @NativeType("MDB_dbi") int dbi, @NativeType("MDB_val const *") MDBVal a, @NativeType("MDB_val const *") MDBVal b) {
        return $.dcmp(txn, dbi, a.address(), b.address());
    }

    // --- [ mdb_reader_list ] ---

    /** {@code int mdb_reader_list(MDB_env * env, MDB_msg_func * func, void * ctx)} */
    public static int mdb_reader_list(@NativeType("MDB_env *") long env, @NativeType("MDB_msg_func *") MDBMsgFunc func, @NativeType("void *") long ctx) {
        return $.reader_list(env, func.address(), ctx);
    }

    // --- [ mdb_reader_check ] ---

    /** {@code int mdb_reader_check(MDB_env * env, int * dead)} */
    public static int mdb_reader_check(@NativeType("MDB_env *") long env, @Nullable @NativeType("int *") IntBuffer dead) {
        if (CHECKS) {
            checkSafe(dead, 1);
        }
        return $.reader_check(env, memAddressSafe(dead));
    }

}