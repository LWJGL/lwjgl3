#if defined(_WIN32)
#ifndef NOMINMAX
#define NOMINMAX
#endif
#endif

#define LWJGL_MALLOC_IMPLEMENTATION
#include "lwjgl_malloc.h"

#define TINYEXR_USE_COMPILER_FP16 1

#define TINYEXR_IMPLEMENTATION
#include "tinyexr.h"
