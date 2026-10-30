/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.util.*;

import static org.lwjgl.system.ffm.BCUtil.*;

/**
 * Creates binding instances that share one hidden implementation class and its downcall adapters.
 *
 * <p>Factories are created with {@link FFM#ffmGenerateFactory}. All configuration except symbol lookup is fixed for the lifetime of a factory. A factory
 * may be used concurrently, provided the symbol lookups supplied by the caller support that usage.</p>
 *
 * @param <T> the binding interface
 */
public final class BindingFactory<T> {

    private final MethodHandle constructor;
    private final @Nullable String[] symbols;
    private final boolean[] indirect;

    BindingFactory(MethodHandle constructor, @Nullable String[] symbols, boolean[] indirect) {
        this.constructor = constructor.asType(MethodType.methodType(Object.class, MemorySegment[].class));
        this.symbols = symbols;
        this.indirect = indirect;
    }

    /**
     * Resolves the binding's native functions and creates a new instance with those addresses.
     *
     * <p>Resolution happens before the instance is returned. The lookup is not retained. Missing symbols cause creation to fail; a lookup may instead
     * return {@link MemorySegment#NULL} for an unavailable function, in which case invoking it fails in the FFM downcall. Methods annotated with
     * {@link FFMAddress} read the function address from the resolved symbol. Methods annotated with {@link FFMFunctionAddress} do not perform symbol
     * lookup.</p>
     *
     * @param symbolLookup the lookup used instead of the factory configuration's symbol lookup
     *
     * @return a new binding instance
     *
     * @throws IllegalStateException if a native function cannot be resolved
     */
    @SuppressWarnings("unchecked")
    public T create(SymbolLookup symbolLookup) {
        Objects.requireNonNull(symbolLookup);
        var addresses = new MemorySegment[symbols.length];
        for (var m = 0; m < symbols.length; m++) {
            var symbol = symbols[m];
            if (symbol != null) {
                addresses[m] = findSymbol(symbolLookup, symbol, indirect[m], "function");
            }
        }
        try {
            return (T)(Object)constructor.invokeExact(addresses);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }
}
