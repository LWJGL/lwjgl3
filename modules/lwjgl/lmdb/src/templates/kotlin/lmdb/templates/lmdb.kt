/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package lmdb.templates

import org.lwjgl.generator.*
import lmdb.*

val lmdb = "LMDB".nativeClass(Module.LMDB, prefix = "MDB", prefixMethod = "mdb_") {
    nativeDirective(
        """DISABLE_WARNINGS()
#define MDB_DEVEL 2
#include "lmdb.h"
ENABLE_WARNINGS()""")

    ints(
        "VERSION_MAJOR".."1",
        "VERSION_MINOR".."0",
        "VERSION_PATCH".."1"
    )

    ints("VERSION_FULL".."(MDB_VERSION_MAJOR << 24) | (MDB_VERSION_MINOR << 16) | MDB_VERSION_PATCH")

    strings("VERSION_DATE".."Aug 6, 2026")
    strings(
        "VERSION_STRING".expr("String.format(\"LMDB %d.%d.%d: (%s)\", MDB_VERSION_MAJOR, MDB_VERSION_MINOR, MDB_VERSION_PATCH, MDB_VERSION_DATE)")
    )

    ints(
        "FIXEDMAP"..0x01,
        "ENCRYPT"..0x2000,
        "NOSUBDIR"..0x4000,
        "NOSYNC"..0x10000,
        "RDONLY"..0x20000,
        "NOMETASYNC"..0x40000,
        "WRITEMAP"..0x80000,
        "MAPASYNC"..0x100000,
        "NOTLS"..0x200000,
        "NOLOCK"..0x400000,
        "NORDAHEAD"..0x800000,
        "NOMEMINIT"..0x1000000,
        "PREVSNAPSHOT"..0x2000000,
        "REMAP_CHUNKS"..0x4000000
    )

    ints(
        "REVERSEKEY"..0x02,
        "DUPSORT"..0x04,
        "INTEGERKEY"..0x08,
        "DUPFIXED"..0x10,
        "INTEGERDUP"..0x20,
        "REVERSEDUP"..0x40,
        "CREATE"..0x40000
    )

    ints(
        "NOOVERWRITE"..0x10,
        "NODUPDATA"..0x20,
        "CURRENT"..0x40,
        "RESERVE"..0x10000,
        "APPEND"..0x20000,
        "APPENDDUP"..0x40000,
        "MULTIPLE"..0x80000
    )

    ints(
        "CP_COMPACT"..0x01
    )

    MDB_cursor_op.values(
        "FIRST",
        "FIRST_DUP",
        "GET_BOTH",
        "GET_BOTH_RANGE",
        "GET_CURRENT",
        "GET_MULTIPLE",
        "LAST",
        "LAST_DUP",
        "NEXT",
        "NEXT_DUP",
        "NEXT_MULTIPLE",
        "NEXT_NODUP",
        "PREV",
        "PREV_DUP",
        "PREV_NODUP",
        "SET",
        "SET_KEY",
        "SET_RANGE",
        "PREV_MULTIPLE"
    )

    ints(
        "SUCCESS".."0",
        "KEYEXIST".."-30799",
        "NOTFOUND".."-30798",
        "PAGE_NOTFOUND".."-30797",
        "CORRUPTED".."-30796",
        "PANIC".."-30795",
        "VERSION_MISMATCH".."-30794",
        "INVALID".."-30793",
        "MAP_FULL".."-30792",
        "DBS_FULL".."-30791",
        "READERS_FULL".."-30790",
        "TLS_FULL".."-30789",
        "TXN_FULL".."-30788",
        "CURSOR_FULL".."-30787",
        "PAGE_FULL".."-30786",
        "MAP_RESIZED".."-30785",
        "INCOMPATIBLE".."-30784",
        "BAD_RSLOT".."-30783",
        "BAD_TXN".."-30782",
        "BAD_VALSIZE".."-30781",
        "BAD_DBI".."-30780",
        "PROBLEM".."-30779",
        "BAD_CHECKSUM".."-30778",
        "CRYPTO_FAIL".."-30777",
        "ENV_ENCRYPTION".."-30776",
        "TXN_PENDING".."-30775",
        "CANT_ROLLBACK".."-30774",
        "DBIS_BUSY".."-30773",
        "SHORT_WRITE".."-30772",
        "ENV_BUSY".."-30771",
        "IS_READONLY".."-30770",
        "ADDR_BUSY".."-30769",
        "LAST_ERRCODE".."MDB_ADDR_BUSY"
    )

    charASCII.p(
        "version",

        Check(1)..nullable..int.p("major"),
        Check(1)..nullable..int.p("minor"),
        Check(1)..nullable..int.p("patch")
    )

    Nonnull..charASCII.p(
        "strerror",

        int("err")
    )

    int(
        "env_create",
        
        Check(1)..MDB_env.p.p("env")
    )

    val env_open = int(
        "env_open",

        MDB_env.p("env"),
        charUTF8.const.p("path"),
        unsigned_int("flags"),
        mdb_mode_t("mode")
    )

    int(
        "env_copy",

        env_open["env"],
        charUTF8.const.p("path")
    )

    /*int(
        "env_copyfd",
        "",

        MDB_env_p("env"),
        mdb_filehandle_t("fd")
    )*/

    int(
        "env_copy2",

        env_open["env"],
        charUTF8.const.p("path"),
        unsigned_int("flags")
    )

    /*int(
        "env_copyfd2",
        "",

        env_open["env"],
        mdb_filehandle_t("fd"),
        unsigned_int("flags")
    )*/

    /*int(
        "env_incr_dumpfd",

        env_open["env"],
        mdb_filehandle_t("fd"),
        size_t("txnid")
    )*/

    int(
        "env_incr_dump",

        env_open["env"],
        charUTF8.const.p("path"),
        size_t("txnid")
    )

    /*int(
        "env_incr_loadfd",

        env_open["env"],
        mdb_filehandle_t("fd")
    )*/

    int(
        "env_stat",

        env_open["env"],
        MDB_stat.p("stat")
    )

    int(
        "env_info",

        env_open["env"],
        MDB_envinfo.p("stat")
    )

    int(
        "env_sync",

        env_open["env"],
        intb("force")
    )

    void(
        "env_close",

        nullable..env_open["env"]
    )

    int(
        "env_set_flags",

        env_open["env"],
        unsigned_int("flags"),
        intb("onoff")
    )

    int(
        "env_get_flags",

        env_open["env"],
        Check(1)..unsigned_int.p("flags")
    )

    int(
        "env_get_path",

        env_open["env"],
        Check(1)..charUTF8.const.p.p("path")
    )

    /*int(
        "env_get_fd",
        "",

        MDB_env_p("env"),
        mdb_filehandle_t_p("fd")
    )*/

    int(
        "env_set_mapsize",

        env_open["env"],
        mdb_size_t("size")
    )

    int(
        "env_set_pagesize",

        env_open["env"],
        int("size")
    )

    int(
        "env_set_maxreaders",

        env_open["env"],
        unsigned_int("readers")
    )

    int(
        "env_get_maxreaders",

        env_open["env"],
        Check(1)..unsigned_int.p("readers")
    )

    int(
        "env_set_maxdbs",

        env_open["env"],
        MDB_dbi("dbs")
    )

    int(
        "env_get_maxkeysize",

        env_open["env"]
    )

    int(
        "env_set_userctx",

        env_open["env"],
        nullable..opaque_p("ctx")
    )

    opaque_p(
        "env_get_userctx",

        env_open["env"]
    )

    /*int(
        "env_set_assert",
        "",

        MDB_env_p("env"),
        MDB_assert_func_p("func")
    )*/

    int(
        "env_set_encrypt",

        env_open["env"],
        MDB_enc_func("func"),
        MDB_val.const.p("key"),
        unsigned_int("size")
    )

    int(
        "env_set_checksum",

        env_open["env"],
        MDB_sum_func("func"),
        unsigned_int("size")
    )

    int(
        "txn_begin",

        env_open["env"],
        nullable..MDB_txn.p("parent"),
        unsigned_int("flags"),
        Check(1)..MDB_txn.p.p("txn")
    )

    val txn_env = MDB_env.p(
        "txn_env",

        MDB_txn.p("txn")
    )

    mdb_size_t(
        "txn_id",

        txn_env["txn"]
    )

    int(
        "txn_flags",

        txn_env["txn"],
        Check(1)..unsigned_int.p("flags")
    )

    int(
        "txn_commit",

        txn_env["txn"]
    )

    int(
        "txn_prepare",

        txn_env["txn"]
    )

    int(
        "env_rollback",

        env_open["env"],
        mdb_size_t("txnid")
    )

    void(
        "txn_abort",

        nullable..txn_env["txn"]
    )

    void(
        "txn_reset",

        nullable..txn_env["txn"]
    )

    int(
        "txn_renew",

        txn_env["txn"]
    )

    int(
        "dbi_open",

        txn_env["txn"],
        nullable..charUTF8.const.p("name"),
        unsigned_int("flags"),
        Check(1)..MDB_dbi.p("dbi")
    )

    val stat = int(
        "stat",

        txn_env["txn"],
        MDB_dbi("dbi"),
        MDB_stat.p("stat")
    )

    int(
        "dbi_flags",

        txn_env["txn"],
        stat["dbi"],
        Check(1)..unsigned_int.p("flags")
    )

    void(
        "dbi_close",

        env_open["env"],
        stat["dbi"]
    )

    int(
        "drop",

        txn_env["txn"],
        stat["dbi"],
        intb("del")
    )

    int(
        "set_compare",

        txn_env["txn"],
        stat["dbi"],
        MDB_cmp_func("cmp")
    )

    int(
        "set_dupsort",

        txn_env["txn"],
        stat["dbi"],
        MDB_cmp_func("cmp")
    )

    int(
        "set_relfunc",

        txn_env["txn"],
        stat["dbi"],
        MDB_rel_func("rel")
    )

    int(
        "set_relctx",

        txn_env["txn"],
        stat["dbi"],
        nullable..opaque_p("ctx")
    )

    int(
        "get",

        txn_env["txn"],
        stat["dbi"],
        MDB_val.p("key"),
        MDB_val.p("data")
    )

    int(
        "put",

        txn_env["txn"],
        stat["dbi"],
        MDB_val.p("key"),
        MDB_val.p("data"),
        unsigned_int("flags")
    )

    int(
        "del",

        txn_env["txn"],
        stat["dbi"],
        MDB_val.p("key"),
        nullable..MDB_val.p("data")
    )

    int(
        "cursor_open",

        txn_env["txn"],
        stat["dbi"],
        Check(1)..MDB_cursor.p.p("cursor")
    )

    val cursor_close = void(
        "cursor_close",

        nullable..MDB_cursor.p("cursor")
    )

    int(
        "cursor_renew",

        txn_env["txn"],
        cursor_close["cursor"]
    )

    MDB_txn.p(
        "cursor_txn",

        cursor_close["cursor"]
    )

    MDB_dbi(
        "cursor_dbi",

        cursor_close["cursor"]
    )

    intb(
        "cursor_is_db",

        cursor_close["cursor"]
    )

    int(
        "cursor_get",

        cursor_close["cursor"],
        MDB_val.p("key"),
        MDB_val.p("data"),
        MDB_cursor_op("op")
    )

    int(
        "cursor_put",

        cursor_close["cursor"],
        MDB_val.p("key"),
        MDB_val.p("data"),
        unsigned_int("flags")
    )

    int(
        "cursor_del",

        cursor_close["cursor"],
        unsigned_int("flags")
    )

    int(
        "cursor_count",

        cursor_close["cursor"],
        Check(1)..mdb_size_t.p("countp")
    )

    int(
        "cmp",

        txn_env["txn"],
        stat["dbi"],
        MDB_val.const.p("a"),
        MDB_val.const.p("b")
    )

    int(
        "dcmp",

        txn_env["txn"],
        stat["dbi"],
        MDB_val.const.p("a"),
        MDB_val.const.p("b")
    )

    int(
        "reader_list",

        env_open["env"],
        MDB_msg_func("func"),
        nullable..opaque_p("ctx")
    )

    int(
        "reader_check",

        env_open["env"],
        Check(1)..nullable..int.p("dead")
    )
}