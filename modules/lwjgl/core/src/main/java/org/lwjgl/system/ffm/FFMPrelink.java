/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import java.lang.annotation.*;

/**
 * Requests ahead-of-time generation of a downcall binding selected dynamically, for example by reflection or a runtime registry.
 *
 * <p>GraalVM Native Image discovers class literals passed directly to {@link FFM#ffmGenerate} or {@link FFM#ffmGenerateFactory} automatically.
 * Use this annotation on each possible binding interface when the builder cannot infer the argument. The interface must still be reachable
 * at image build time. Reflective access may require separate reachability metadata.</p>
 *
 * <p>This annotation has no effect on HotSpot.</p>
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface FFMPrelink {}
