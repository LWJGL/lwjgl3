/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */

/**
 * Contains bindings to the <a href="https://www.glfw.org/">GLFW</a> library.
 * 
 * <p>GLFW comes with extensive documentation, which you can read online <a href="https://www.glfw.org/docs/latest/">here</a>. The
 * <a href="https://www.glfw.org/faq.html">Frequently Asked Questions</a> are also useful.</p>
 * 
 * <h3>Using GLFW on macOS</h3>
 * 
 * <p>With the default GLFW library, start the JVM with {@code -XstartOnFirstThread} and run the GLFW event loop on that thread. Cocoa requires the first
 * thread of the process for its user interface.</p>
 * 
 * <p>To use GLFW alongside a toolkit that runs the Cocoa event loop, such as AWT/Swing, start the JVM without {@code -XstartOnFirstThread}. Set
 * {@link org.lwjgl.system.Configuration#GLFW_LIBRARY_NAME GLFW_LIBRARY_NAME} to {@code "glfw_async"} before loading GLFW. Initialize the toolkit
 * (for AWT, call {@code Toolkit.getDefaultToolkit()}) before calling {@link org.lwjgl.glfw.GLFW#glfwInit Init}. Keep the toolkit's event loop running until {@link org.lwjgl.glfw.GLFW#glfwTerminate Terminate} returns, as
 * GLFW waits for Cocoa operations to complete on the main thread. Use one application thread (typically the JVM main thread) for initialization,
 * window management, event processing and termination. Window and input callbacks run on that thread during {@link org.lwjgl.glfw.GLFW#glfwPollEvents PollEvents}, {@link org.lwjgl.glfw.GLFW#glfwWaitEvents WaitEvents} or
 * {@link org.lwjgl.glfw.GLFW#glfwWaitEventsTimeout WaitEventsTimeout}. Other threads can wake it with {@link org.lwjgl.glfw.GLFW#glfwPostEmptyEvent PostEmptyEvent}. With AWT/Swing, keep this thread separate from the AWT event dispatch
 * thread (EDT). Never block the EDT waiting for the GLFW thread. AppKit may be waiting for the EDT while GLFW waits for AppKit, causing a deadlock.</p>
 * 
 * <h3>Resources</h3>
 * 
 * <ul>
 * <li><a href="https://www.glfw.org/documentation.html">Documentation</a></li>
 * <li><a href="https://github.com/glfw/glfw">Source Repository</a></li>
 * </ul>
 */
@org.jspecify.annotations.NullMarked
package org.lwjgl.glfw;

