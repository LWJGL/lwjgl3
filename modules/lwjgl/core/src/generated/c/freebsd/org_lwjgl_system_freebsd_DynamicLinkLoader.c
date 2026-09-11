/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
#include "common_tools.h"
#include <dlfcn.h>

EXTERN_C_ENTER

void * (* const lwjgl_DynamicLinkLoader_dlopen)(char const * filename, int mode) = &dlopen;
char * (* const lwjgl_DynamicLinkLoader_dlerror)(void) = &dlerror;
void * (* const lwjgl_DynamicLinkLoader_dlsym)(void * handle, char const * name) = &dlsym;
int (* const lwjgl_DynamicLinkLoader_dlclose)(void * handle) = &dlclose;
int (* const lwjgl_DynamicLinkLoader_dlinfo)(void * handle, int request, void * info) = &dlinfo;

EXTERN_C_EXIT
