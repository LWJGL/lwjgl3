/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
#ifdef LWJGL_WINDOWS
    __pragma(warning(disable : 4710))
#endif
#include "common_tools.h"
#include <stdlib.h>
#include <errno.h>

JavaVM *jvm;

static inline JNIEnv* getThreadEnv(void) {
    JNIEnv *env;
    (*jvm)->GetEnv(jvm, (void **)&env, JNI_VERSION_1_6);
    return env;
}

static inline JNIEnv* attachCurrentThreadAsDaemon(void) {
    JNIEnv *env;
    (*jvm)->AttachCurrentThreadAsDaemon(jvm, (void **)&env, NULL);
    if (env == NULL) {
        fprintf(stderr, "[LWJGL] Failed to attach native thread to the JVM.");
        fflush(stderr);
        exit(1);
    }
    return env;
}

// Calling DetachCurrentThread() after the JVM has exited blocks the calling thread indefinitely.
// See VM_Exit::block_if_vm_exited() in jni_DetachCurrentThread (jni.cpp).
static volatile uint8_t vmShuttingDown = 0;

static inline void detachCurrentThread(void) {
    // skip detaching if the JVM is shutting down, to avoid deadlocks with native thread joins
    if (!vmShuttingDown && (*jvm)->DetachCurrentThread(jvm) != JNI_OK) {
        fprintf(stderr, "[LWJGL] Failed to detach native thread from the JVM.");
        fflush(stderr);
    }
}

static inline EnvData* createEnvData(jboolean async, JNIEnv* env) {
    EnvData* data = (EnvData*)calloc(1, sizeof(EnvData));

    data->async = async;
    data->env = env;

    return data;
}

static inline void linkEnvData(EnvData* data, JNIEnv *env) {
    data->envCopy = *env;
    ((void **)*env)[2] = (void *)data;
}

#ifdef LWJGL_WINDOWS
    #include <WindowsLWJGL.h>
    DWORD envTLS = TLS_OUT_OF_INDEXES;

    BOOL WINAPI DllMain(HINSTANCE hDLL, DWORD fdwReason, LPVOID lpvReserved) {
        UNUSED_PARAMS(hDLL, lpvReserved)

        if (fdwReason == DLL_THREAD_DETACH && lpvReserved == NULL/* see: https://docs.microsoft.com/en-us/windows/win32/dlls/dllmain */) {
            EnvData* data = (EnvData*)TlsGetValue(envTLS);
            if (data != NULL) {
                if (data->async && getThreadEnv() != NULL) {
                    detachCurrentThread();
                }

                TlsSetValue(envTLS, NULL);

                JNIEnv env = data->envCopy;
                if (env != NULL) {
                    free((void *)env);
                }
                free(data);
            }
        }

        return TRUE;
    }

    static inline void tlsInit(void) {
        envTLS = TlsAlloc();
        if (envTLS == TLS_OUT_OF_INDEXES) {
            fprintf(stderr, "[LWJGL] Failed to allocate TLS for JNIEnv.");
            fflush(stderr);
        }
    }

    static inline void tlsDestroy(void) {
        TlsFree(envTLS);
    }

    EnvData* tlsCreateEnvData(void) {
        jboolean async = 0;
        JNIEnv* env = getThreadEnv();

        if (env == NULL) {
            async = 1;
            env = attachCurrentThreadAsDaemon();
        }

        EnvData* data = createEnvData(async, env);

        TlsSetValue(envTLS, (LPVOID)data);

        return data;
    }

    EnvData* tlsCreateEnvDataWithCopy(JNIEnv *env) {
        EnvData* data = (EnvData*)TlsGetValue(envTLS);
        if (data == NULL) {
            data = createEnvData(0, env);
            TlsSetValue(envTLS, (LPVOID)data);
        }

        linkEnvData(data, env);

        return data;
    }

    static inline EnvData* tlsGetEnvData(void) {
        EnvData* data = (EnvData*)TlsGetValue(envTLS);
        if (data == NULL) {
            data = tlsCreateEnvData();
        }
        return data;
    }
#else
    #include <pthread.h>
    pthread_key_t envTLS = 0;

    static void autoDetach(void* value) {
        EnvData* data = (EnvData *)value;

        if (data->async && getThreadEnv() != NULL) {
            detachCurrentThread();
        }

        JNIEnv env = data->envCopy;
        if (env != NULL) {
            free((void *)env);
        }

        free(data);
    }

    static inline void tlsInit(void) {
        if (pthread_key_create(&envTLS, autoDetach) != 0) {
            fprintf(stderr, "[LWJGL] Failed to allocate TLS for JNIEnv.");
            fflush(stderr);
        }
    }

    static inline void tlsDestroy(void) {
        if (envTLS) {
            pthread_key_delete(envTLS);
            envTLS = 0;
        }
    }

    EnvData* tlsCreateEnvData(void) {
        jboolean async = 0;
        JNIEnv* env = getThreadEnv();

        if (env == NULL) {
            async = 1;
            env = attachCurrentThreadAsDaemon();
        }

        EnvData* data = createEnvData(async, env);

        pthread_setspecific(envTLS, data);

        return data;
    }

    EnvData* tlsCreateEnvDataWithCopy(JNIEnv* env) {
        EnvData* data = createEnvData(0, env);
        linkEnvData(data, env);

        pthread_setspecific(envTLS, data);

        return data;
    }

    static inline EnvData* tlsGetEnvData(void) {
        EnvData* data = (EnvData*)pthread_getspecific(envTLS);
        if (data == NULL) {
            data = tlsCreateEnvData();
        }
        return data;
    }
#endif

JNIEnv* getEnv(jboolean *async) {
    EnvData* data = tlsGetEnvData();
    *async = data->async;
    return data->env;
}

EXTERN_C_ENTER

JNIEXPORT jint JNICALL JNI_OnLoad(JavaVM *vm, void *reserved) {
    UNUSED_PARAM(reserved)

    jvm = vm;

    tlsInit();

    return JNI_VERSION_1_6;
}

JNIEXPORT void JNICALL JNI_OnUnload(JavaVM *vm, void *reserved) {
    UNUSED_PARAMS(vm, reserved);
    tlsDestroy();
}

JNIEXPORT void JNICALL Java_org_lwjgl_system_Upcalls_shutdown(JNIEnv *env, jclass clazz) {
    UNUSED_PARAMS(env, clazz)
    vmShuttingDown = 1;
}

// Intentionally empty functions for benchmarking purposes
JNIEXPORT void JNICALL org_lwjgl_system_noop(void) {}
JNIEXPORT void JNICALL org_lwjgl_system_noop_params(void *param0, void *param1, int param2) {
    UNUSED_PARAMS(param0, param1);
    UNUSED_PARAM(param2);
}

JNIEXPORT void noop_params0(void) {}
JNIEXPORT void noop_params1(void *param0) { UNUSED_PARAM(param0); }
JNIEXPORT void noop_params2(void *param0, void *param1) { UNUSED_PARAMS(param0, param1); }
JNIEXPORT void noop_params3(void *param0, void *param1, void *param2) { UNUSED_PARAMS(param0, param1); UNUSED_PARAM(param2); }
JNIEXPORT void noop_params4(void *param0, void *param1, void *param2, void *param3) { UNUSED_PARAMS(param0, param1); UNUSED_PARAMS(param2, param3); }
JNIEXPORT void noop_params5(int param0, int param1, void *param2, void *param3, void *param4) { UNUSED_PARAMS(param0, param1); UNUSED_PARAMS(param2, param3); UNUSED_PARAM(param4); }

// Unsigned 32-bit argument extension probes. On PPC64LE ELFv2, param0 is in r3 and param8 is on the stack.
// Widen to 64 bits so that incorrect upper bits are observable. Optimized PPC64LE code may rely on the caller to zero-extend uint32_t.
JNIEXPORT void org_lwjgl_system_uint32_args(
    uint32_t param0, jint param1, jint param2, jint param3, jint param4, jint param5, jint param6, jint param7, uint32_t param8, uintptr_t result
) {
    UNUSED_PARAMS(param1, param2)
    UNUSED_PARAMS(param3, param4)
    UNUSED_PARAMS(param5, param6)
    UNUSED_PARAM(param7)

    ((jlong *)result)[0] = (jlong)param0;
    ((jlong *)result)[1] = (jlong)param8;
}

// This signature matches JNI.invokePV. The C compiler sees the unsigned conversions and supplies the correct argument extension.
JNIEXPORT void org_lwjgl_system_uint32_args_control(
    jint param0, jint param1, jint param2, jint param3, jint param4, jint param5, jint param6, jint param7, jint param8, uintptr_t result
) {
    org_lwjgl_system_uint32_args((uint32_t)param0, param1, param2, param3, param4, param5, param6, param7, (uint32_t)param8, result);
}

EXTERN_C_EXIT
