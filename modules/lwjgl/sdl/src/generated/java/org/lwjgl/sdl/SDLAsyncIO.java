/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLAsyncIO {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        @FFMPointer long AsyncIOFromFile(@FFMPointer long file, @FFMPointer long mode);
        long GetAsyncIOSize(@FFMPointer long asyncio);
        boolean ReadAsyncIO(@FFMPointer long asyncio, @FFMPointer long ptr, long offset, long size, @FFMPointer long queue, @FFMNullable @FFMPointer long userdata);
        boolean WriteAsyncIO(@FFMPointer long asyncio, @FFMPointer long ptr, long offset, long size, @FFMPointer long queue, @FFMNullable @FFMPointer long userdata);
        boolean CloseAsyncIO(@FFMPointer long asyncio, boolean flush, @FFMPointer long queue, @FFMNullable @FFMPointer long userdata);
        @FFMPointer long CreateAsyncIOQueue();
        void DestroyAsyncIOQueue(@FFMPointer long queue);
        boolean GetAsyncIOResult(@FFMPointer long queue, @FFMPointer long outcome);
        boolean WaitAsyncIOResult(@FFMPointer long queue, @FFMPointer long outcome, int timeoutMS);
        void SignalAsyncIOQueue(@FFMPointer long queue);
        boolean LoadFileAsync(@FFMPointer long file, @FFMPointer long queue, @FFMNullable @FFMPointer long userdata);
    }

    public static final int
        SDL_ASYNCIO_TASK_READ  = 0,
        SDL_ASYNCIO_TASK_WRITE = 1,
        SDL_ASYNCIO_TASK_CLOSE = 2;

    public static final int
        SDL_ASYNCIO_COMPLETE = 0,
        SDL_ASYNCIO_FAILURE  = 1,
        SDL_ASYNCIO_CANCELED = 2;

    protected SDLAsyncIO() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_AsyncIOFromFile ] ---

    /** {@code SDL_AsyncIO * SDL_AsyncIOFromFile(char const * file, char const * mode)} */
    public static @NativeType("SDL_AsyncIO *") long SDL_AsyncIOFromFile(@NativeType("char const *") ByteBuffer file, @NativeType("char const *") ByteBuffer mode) {
        if (CHECKS) {
            checkNT1(file);
            checkNT1(mode);
        }
        return $.AsyncIOFromFile(memAddress(file), memAddress(mode));
    }

    /** {@code SDL_AsyncIO * SDL_AsyncIOFromFile(char const * file, char const * mode)} */
    public static @NativeType("SDL_AsyncIO *") long SDL_AsyncIOFromFile(@NativeType("char const *") CharSequence file, @NativeType("char const *") CharSequence mode) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file, true);
            var fileEncoded = stack.getPointerAddress();
            stack.nASCII(mode, true);
            var modeEncoded = stack.getPointerAddress();
            return $.AsyncIOFromFile(fileEncoded, modeEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetAsyncIOSize ] ---

    /** {@code Sint64 SDL_GetAsyncIOSize(SDL_AsyncIO * asyncio)} */
    public static @NativeType("Sint64") long SDL_GetAsyncIOSize(@NativeType("SDL_AsyncIO *") long asyncio) {
        return $.GetAsyncIOSize(asyncio);
    }

    // --- [ SDL_ReadAsyncIO ] ---

    /** {@code bool SDL_ReadAsyncIO(SDL_AsyncIO * asyncio, void * ptr, Uint64 offset, Uint64 size, SDL_AsyncIOQueue * queue, void * userdata)} */
    public static @NativeType("bool") boolean SDL_ReadAsyncIO(@NativeType("SDL_AsyncIO *") long asyncio, @NativeType("void *") ByteBuffer ptr, @NativeType("Uint64") long offset, @NativeType("SDL_AsyncIOQueue *") long queue, @NativeType("void *") long userdata) {
        return $.ReadAsyncIO(asyncio, memAddress(ptr), offset, (long)ptr.remaining(), queue, userdata);
    }

    // --- [ SDL_WriteAsyncIO ] ---

    /** {@code bool SDL_WriteAsyncIO(SDL_AsyncIO * asyncio, void * ptr, Uint64 offset, Uint64 size, SDL_AsyncIOQueue * queue, void * userdata)} */
    public static @NativeType("bool") boolean SDL_WriteAsyncIO(@NativeType("SDL_AsyncIO *") long asyncio, @NativeType("void *") ByteBuffer ptr, @NativeType("Uint64") long offset, @NativeType("SDL_AsyncIOQueue *") long queue, @NativeType("void *") long userdata) {
        return $.WriteAsyncIO(asyncio, memAddress(ptr), offset, (long)ptr.remaining(), queue, userdata);
    }

    // --- [ SDL_CloseAsyncIO ] ---

    /** {@code bool SDL_CloseAsyncIO(SDL_AsyncIO * asyncio, bool flush, SDL_AsyncIOQueue * queue, void * userdata)} */
    public static @NativeType("bool") boolean SDL_CloseAsyncIO(@NativeType("SDL_AsyncIO *") long asyncio, @NativeType("bool") boolean flush, @NativeType("SDL_AsyncIOQueue *") long queue, @NativeType("void *") long userdata) {
        return $.CloseAsyncIO(asyncio, flush, queue, userdata);
    }

    // --- [ SDL_CreateAsyncIOQueue ] ---

    /** {@code SDL_AsyncIOQueue * SDL_CreateAsyncIOQueue(void)} */
    public static @NativeType("SDL_AsyncIOQueue *") long SDL_CreateAsyncIOQueue() {
        return $.CreateAsyncIOQueue();
    }

    // --- [ SDL_DestroyAsyncIOQueue ] ---

    /** {@code void SDL_DestroyAsyncIOQueue(SDL_AsyncIOQueue * queue)} */
    public static void SDL_DestroyAsyncIOQueue(@NativeType("SDL_AsyncIOQueue *") long queue) {
        $.DestroyAsyncIOQueue(queue);
    }

    // --- [ SDL_GetAsyncIOResult ] ---

    /** {@code bool SDL_GetAsyncIOResult(SDL_AsyncIOQueue * queue, SDL_AsyncIOOutcome * outcome)} */
    public static @NativeType("bool") boolean SDL_GetAsyncIOResult(@NativeType("SDL_AsyncIOQueue *") long queue, @NativeType("SDL_AsyncIOOutcome *") SDL_AsyncIOOutcome outcome) {
        return $.GetAsyncIOResult(queue, outcome.address());
    }

    // --- [ SDL_WaitAsyncIOResult ] ---

    /** {@code bool SDL_WaitAsyncIOResult(SDL_AsyncIOQueue * queue, SDL_AsyncIOOutcome * outcome, Sint32 timeoutMS)} */
    public static @NativeType("bool") boolean SDL_WaitAsyncIOResult(@NativeType("SDL_AsyncIOQueue *") long queue, @NativeType("SDL_AsyncIOOutcome *") SDL_AsyncIOOutcome outcome, @NativeType("Sint32") int timeoutMS) {
        return $.WaitAsyncIOResult(queue, outcome.address(), timeoutMS);
    }

    // --- [ SDL_SignalAsyncIOQueue ] ---

    /** {@code void SDL_SignalAsyncIOQueue(SDL_AsyncIOQueue * queue)} */
    public static void SDL_SignalAsyncIOQueue(@NativeType("SDL_AsyncIOQueue *") long queue) {
        $.SignalAsyncIOQueue(queue);
    }

    // --- [ SDL_LoadFileAsync ] ---

    /** {@code bool SDL_LoadFileAsync(char const * file, SDL_AsyncIOQueue * queue, void * userdata)} */
    public static @NativeType("bool") boolean SDL_LoadFileAsync(@NativeType("char const *") ByteBuffer file, @NativeType("SDL_AsyncIOQueue *") long queue, @NativeType("void *") long userdata) {
        if (CHECKS) {
            checkNT1(file);
        }
        return $.LoadFileAsync(memAddress(file), queue, userdata);
    }

    /** {@code bool SDL_LoadFileAsync(char const * file, SDL_AsyncIOQueue * queue, void * userdata)} */
    public static @NativeType("bool") boolean SDL_LoadFileAsync(@NativeType("char const *") CharSequence file, @NativeType("SDL_AsyncIOQueue *") long queue, @NativeType("void *") long userdata) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file, true);
            var fileEncoded = stack.getPointerAddress();
            return $.LoadFileAsync(fileEncoded, queue, userdata);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}