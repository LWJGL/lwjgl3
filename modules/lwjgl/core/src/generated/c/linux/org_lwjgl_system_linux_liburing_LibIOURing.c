/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
#include "common_tools.h"
DISABLE_WARNINGS()
#ifdef LWJGL_LINUX
    _Pragma("GCC diagnostic ignored \"-Wsign-compare\"")
#endif
#include "syscall.h"
ENABLE_WARNINGS()

EXTERN_C_ENTER

int (* const lwjgl_LibIOURing_setup)(unsigned entries, struct io_uring_params * p) = &__sys_io_uring_setup;
int (* const lwjgl_LibIOURing_register)(unsigned int fd, unsigned opcode, void const * arg, unsigned nr_args) = &__sys_io_uring_register;
int (* const lwjgl_LibIOURing_enter2)(unsigned int fd, unsigned to_submit, unsigned min_complete, unsigned flags, void * arg, size_t sz) = &__sys_io_uring_enter2;
int (* const lwjgl_LibIOURing_enter)(unsigned int fd, unsigned to_submit, unsigned min_complete, unsigned flags, sigset_t * sig) = &__sys_io_uring_enter;

EXTERN_C_EXIT
