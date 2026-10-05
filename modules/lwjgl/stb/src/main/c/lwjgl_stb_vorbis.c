/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */

#include "common_tools.h"
#include "lwjgl_malloc.h"
#ifdef LWJGL_LINUX
    #include <alloca.h>
#endif

DISABLE_WARNINGS()
#include "stb_vorbis.c"
ENABLE_WARNINGS()
