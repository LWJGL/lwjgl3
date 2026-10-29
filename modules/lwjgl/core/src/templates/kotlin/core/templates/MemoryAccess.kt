/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package core.templates

import org.lwjgl.generator.*

val MemoryAccess = "MemoryAccess".nativeClass(Module.CORE, binding = NativeBinding(Module.CORE)) {
    access = Access.INTERNAL
    nativeImport("core_native.h", "<stdlib.h>", "<stdint.h>")

    // The system allocator resolves malloc, calloc, realloc, and free with FFM symbol lookups. The aligned functions are implemented here, because
    // the Universal CRT has no aligned_alloc and _aligned_malloc takes its arguments in the opposite order.
    nativeDirective(
        """#ifdef LWJGL_WINDOWS
    static void* __aligned_alloc(size_t alignment, size_t size) {
        return _aligned_malloc(size, alignment);
    }
    #define __aligned_free _aligned_free
#else
    #if defined(__USE_ISOC11)
        #define __aligned_alloc aligned_alloc
    #else
        static void* __aligned_alloc(size_t alignment, size_t size) {
            void *p;
            return posix_memalign(&p, alignment, size) ? NULL : p;
        }
    #endif
    #define __aligned_free free
#endif"""
    )

    NativeName("__aligned_alloc")..macro..Address.."void * (*) (size_t, size_t)".handle("aligned_alloc", void())
    NativeName("__aligned_free")..macro..Address.."void (*) (void *)".handle("aligned_free", void())

    NativeName("lwjgl_get_page_size")..int("getPageSize", void())
    NativeName("lwjgl_get_cache_line_size")..int("getCacheLineSize", void())
    NativeName("lwjgl_get_function_missing_abort")..uintptr_t("getFunctionMissingAbort", void())
}
