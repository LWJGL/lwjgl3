/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */

/**
 * Contains bindings to <a href="https://sourceforge.net/projects/tinyfiledialogs/">tiny file dialogs</a>.
 * 
 * <h3>Security warning</h3>
 * 
 * <p>Pass only trusted data to these dialogs. TinyFD builds shell commands from dialog arguments on Unix-like systems (including macOS) and in
 * some Windows console fallbacks. Untrusted titles, messages, default paths or file filters may lead to command injection. Some backends write
 * dialog results to predictable temporary files. Avoid using these dialogs to collect passwords or other sensitive information.</p>
 * 
 * <h3>Alternatives</h3>
 * 
 * <p>These bindings may be deprecated in a future LWJGL release. For file and folder selection, prefer the
 * <a href="https://javadoc.lwjgl.org/org/lwjgl/util/nfd/NativeFileDialog.html">Native File Dialog Extended</a> bindings in {@code lwjgl-nfd}.</p>
 */
@org.jspecify.annotations.NullMarked
package org.lwjgl.util.tinyfd;

