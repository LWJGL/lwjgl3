/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.openxr;

import org.joml.*;
import org.jspecify.annotations.*;
import org.lwjgl.*;
import org.lwjgl.opengl.*;
import org.lwjgl.openxr.*;
import org.lwjgl.system.*;

import java.nio.*;
import java.util.*;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL20.*;
import static org.lwjgl.opengl.GL30.*;
import static org.lwjgl.openxr.EXTDebugUtils.*;
import static org.lwjgl.openxr.KHROpenGLEnable.*;
import static org.lwjgl.openxr.MNDXEGLEnable.*;
import static org.lwjgl.openxr.XR10.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;

public class HelloOpenXRGL {

    long window;

    //XR globals
    //Init
    XrInstance                     xrInstance;
    long                           systemID;
    XrSession                      xrSession;
    boolean                        missingXrDebug;
    boolean                        useEglGraphicsBinding;
    XrDebugUtilsMessengerEXT       xrDebugMessenger;
    XrSpace                        xrAppSpace;  //The real world space in which the program runs
    long                           glColorFormat;
    XrView.Buffer                  views;       //Each view reperesents an eye in the headset with views[0] being left and views[1] being right
    Swapchain[]                    swapchains;  //One swapchain per view
    XrViewConfigurationView.Buffer viewConfigs;
    int                            viewConfigType = XR_VIEW_CONFIGURATION_TYPE_PRIMARY_STEREO;

    //Runtime
    XrEventDataBuffer eventDataBuffer;
    int               sessionState;
    boolean           sessionRunning;

    //GL globals
    Map<XrSwapchainImageOpenGLKHR, Integer> depthTextures; //Swapchain images only provide a color texture so we have to create depth textures seperatley

    int swapchainFramebuffer;
    int cubeVertexBuffer;
    int cubeIndexBuffer;
    int quadVertexBuffer;
    int cubeVAO;
    int quadVAO;
    int screenShader;
    int textureShader;
    int colorShader;

    record Swapchain(
        XrSwapchain                      handle,
        int                              width,
        int                              height,
        XrSwapchainImageOpenGLKHR.Buffer images
    ) {}

    static void main() throws InterruptedException {
        var helloOpenXR = new HelloOpenXRGL();

        helloOpenXR.createOpenXRInstance();
        helloOpenXR.initializeOpenXRSystem();
        helloOpenXR.initializeAndBindOpenGL();
        helloOpenXR.createXRReferenceSpace();
        helloOpenXR.createXRSwapchains();
        helloOpenXR.createOpenGLResourses();

        helloOpenXR.eventDataBuffer = XrEventDataBuffer.calloc()
            .type$Default();

        while (!helloOpenXR.pollEvents() && !glfwWindowShouldClose(helloOpenXR.window)) {
            if (helloOpenXR.sessionRunning) {
                helloOpenXR.renderFrameOpenXR();
            } else {
                // Throttle loop since xrWaitFrame won't be called.
                Thread.sleep(250);
            }
        }

        // Wait until idle
        glFinish();

        // Destroy OpenXR
        helloOpenXR.eventDataBuffer.free();
        helloOpenXR.views.free();
        helloOpenXR.viewConfigs.free();
        for (var swapchain : helloOpenXR.swapchains) {
            xrDestroySwapchain(swapchain.handle());
            swapchain.images().free();
        }

        xrDestroySpace(helloOpenXR.xrAppSpace);
        if (helloOpenXR.xrDebugMessenger != null) {
            xrDestroyDebugUtilsMessengerEXT(helloOpenXR.xrDebugMessenger);
        }
        xrDestroySession(helloOpenXR.xrSession);
        xrDestroyInstance(helloOpenXR.xrInstance);

        //Destroy OpenGL
        for (int texture : helloOpenXR.depthTextures.values()) {
            glDeleteTextures(texture);
        }
        glDeleteFramebuffers(helloOpenXR.swapchainFramebuffer);
        glDeleteBuffers(helloOpenXR.cubeVertexBuffer);
        glDeleteBuffers(helloOpenXR.cubeIndexBuffer);
        glDeleteBuffers(helloOpenXR.quadVertexBuffer);
        glDeleteVertexArrays(helloOpenXR.cubeVAO);
        glDeleteVertexArrays(helloOpenXR.quadVAO);
        glDeleteProgram(helloOpenXR.screenShader);
        glDeleteProgram(helloOpenXR.textureShader);
        glDeleteProgram(helloOpenXR.colorShader);

        glfwTerminate();
    }

    public void createOpenXRInstance() {
        try (var stack = stackPush()) {
            var pi = stack.mallocInt(1);

            check(xrEnumerateInstanceExtensionProperties((ByteBuffer)null, pi, null));
            var numExtensions = pi.get(0);

            var properties = XRHelper.prepareExtensionProperties(stack, numExtensions);

            check(xrEnumerateInstanceExtensionProperties((ByteBuffer)null, pi, properties));

            System.out.printf("OpenXR loaded with %d extensions:%n", numExtensions);
            System.out.println("~~~~~~~~~~~~~~~~~~");

            var missingOpenGL = true;
            missingXrDebug = true;

            useEglGraphicsBinding = false;
            for (var i = 0; i < numExtensions; i++) {
                var prop = properties.get(i);

                var extensionName = prop.extensionNameString();
                System.out.println(extensionName);

                if (extensionName.equals(XR_KHR_OPENGL_ENABLE_EXTENSION_NAME)) {
                    missingOpenGL = false;
                }
                if (extensionName.equals(XR_EXT_DEBUG_UTILS_EXTENSION_NAME)) {
                    missingXrDebug = false;
                }
                if (extensionName.equals(XR_MNDX_EGL_ENABLE_EXTENSION_NAME)) {
                    useEglGraphicsBinding = true;
                }
            }

            if (missingOpenGL) {
                throw new IllegalStateException("OpenXR library does not provide required extension: " + XR_KHR_OPENGL_ENABLE_EXTENSION_NAME);
            }

            if (useEglGraphicsBinding) {
                System.out.println("Going to use cross-platform experimental EGL for session creation");
            } else {
                System.out.println("Going to use platform-specific session creation");
            }

            var extensions = stack.mallocPointer(2);
            extensions.put(stack.UTF8(XR_KHR_OPENGL_ENABLE_EXTENSION_NAME));
            if (useEglGraphicsBinding) {
                extensions.put(stack.UTF8(XR_MNDX_EGL_ENABLE_EXTENSION_NAME));
            } else if (!missingXrDebug) {
                // At the time of writing this, the OpenXR validation layers don't like EGL
                extensions.put(stack.UTF8(XR_EXT_DEBUG_UTILS_EXTENSION_NAME));
            }
            extensions.flip();
            System.out.println("~~~~~~~~~~~~~~~~~~");

            var useValidationLayer = false;

            check(xrEnumerateApiLayerProperties(pi, null));
            var numLayers = pi.get(0);

            var pLayers = XRHelper.prepareApiLayerProperties(stack, numLayers);
            check(xrEnumerateApiLayerProperties(pi, pLayers));
            System.out.println(numLayers + " XR layers are available:");
            for (var index = 0; index < numLayers; index++) {
                var layer = pLayers.get(index);

                var layerName = layer.layerNameString();
                System.out.println(layerName);

                // At the time of wring this, the OpenXR validation layers don't like EGL
                if (!useEglGraphicsBinding && "XR_APILAYER_LUNARG_core_validation".equals(layerName)) {
                    useValidationLayer = true;
                }
            }
            System.out.println("-----------");

            PointerBuffer wantedLayers;
            if (useValidationLayer) {
                wantedLayers = stack.callocPointer(1);
                wantedLayers.put(0, stack.UTF8("XR_APILAYER_LUNARG_core_validation"));
                System.out.println("Enabling XR core validation");
            } else {
                System.out.println("Running without validation layers");
                wantedLayers = null;
            }

            var createInfo = XrInstanceCreateInfo.malloc(stack)
                .type$Default()
                .next(NULL)
                .createFlags(0)
                .applicationInfo(XrApplicationInfo.calloc(stack)
                    .applicationName(stack.UTF8("HelloOpenXR"))
                    .apiVersion(XR_API_VERSION_1_0))
                .enabledApiLayerNames(wantedLayers)
                .enabledExtensionNames(extensions);

            var pp = stack.mallocPointer(1);
            System.out.println("Creating OpenXR instance...");
            check(xrCreateInstance(createInfo, pp));
            xrInstance = new XrInstance(pp.get(0), createInfo);
            System.out.println("Created OpenXR instance");
        }
    }

    public void initializeOpenXRSystem() {
        try (var stack = stackPush()) {
            //Get headset
            var pl = stack.longs(0);

            check(xrGetSystem(
                xrInstance,
                XrSystemGetInfo.malloc(stack)
                    .type$Default()
                    .next(NULL)
                    .formFactor(XR_FORM_FACTOR_HEAD_MOUNTED_DISPLAY),
                pl
            ));

            systemID = pl.get(0);
            if (systemID == 0) {
                throw new IllegalStateException("No compatible headset detected");
            }
            System.out.printf("Headset found with System ID: %d\n", systemID);
        }
    }

    public void initializeAndBindOpenGL() {
        try (var stack = stackPush()) {
            //Initialize OpenXR's OpenGL compatability
            var graphicsRequirements = XrGraphicsRequirementsOpenGLKHR.malloc(stack)
                .type$Default()
                .next(NULL)
                .minApiVersionSupported(0)
                .maxApiVersionSupported(0);

            xrGetOpenGLGraphicsRequirementsKHR(xrInstance, systemID, graphicsRequirements);

            int minMajorVersion = XR_VERSION_MAJOR(graphicsRequirements.minApiVersionSupported());
            int minMinorVersion = XR_VERSION_MINOR(graphicsRequirements.minApiVersionSupported());

            int maxMajorVersion = XR_VERSION_MAJOR(graphicsRequirements.maxApiVersionSupported());
            int maxMinorVersion = XR_VERSION_MINOR(graphicsRequirements.maxApiVersionSupported());

            System.out.println("The OpenXR runtime supports OpenGL " + minMajorVersion + "." + minMinorVersion
                               + " to OpenGL " + maxMajorVersion + "." + maxMinorVersion);

            // This example needs at least OpenGL 4.0
            if (maxMajorVersion < 4) {
                throw new UnsupportedOperationException("This example requires at least OpenGL 4.0");
            }
            var majorVersionToRequest = 4;
            var minorVersionToRequest = 0;

            // But when the OpenXR runtime requires a later version, we should respect that.
            // As a matter of fact, the runtime on my current laptop does, so this code is actually needed.
            if (minMajorVersion == 4) {
                minorVersionToRequest = 5;
            }

            //Init glfw
            if (!glfwInit()) {
                throw new IllegalStateException("Failed to initialize GLFW.");
            }

            glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, majorVersionToRequest);
            glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, minorVersionToRequest);
            glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_CORE_PROFILE);
            glfwWindowHint(GLFW_DOUBLEBUFFER, GL_FALSE);
            if (useEglGraphicsBinding) {
                glfwWindowHint(GLFW_CONTEXT_CREATION_API, GLFW_EGL_CONTEXT_API);
            }
            window = glfwCreateWindow(640, 480, "Hello World", NULL, NULL);
            glfwMakeContextCurrent(window);
            GL.createCapabilities();

            // Check if OpenGL version is supported by OpenXR runtime
            var actualMajorVersion = glGetInteger(GL_MAJOR_VERSION);
            var actualMinorVersion = glGetInteger(GL_MINOR_VERSION);

            if (minMajorVersion > actualMajorVersion || (minMajorVersion == actualMajorVersion && minMinorVersion > actualMinorVersion)) {
                throw new IllegalStateException(
                    "The OpenXR runtime supports only OpenGL " + minMajorVersion + "." + minMinorVersion +
                    " and later, but we got OpenGL " + actualMajorVersion + "." + actualMinorVersion
                );
            }

            if (actualMajorVersion > maxMajorVersion || (actualMajorVersion == maxMajorVersion && actualMinorVersion > maxMinorVersion)) {
                throw new IllegalStateException(
                    "The OpenXR runtime supports only OpenGL " + maxMajorVersion + "." + minMajorVersion +
                    " and earlier, but we got OpenGL " + actualMajorVersion + "." + actualMinorVersion
                );
            }

            //Bind the OpenGL context to the OpenXR instance and create the session
            var pp = stack.mallocPointer(1);
            check(xrCreateSession(
                xrInstance,
                XRHelper.createGraphicsBindingOpenGL(
                    XrSessionCreateInfo.malloc(stack)
                        .type$Default()
                        .next(NULL)
                        .createFlags(0)
                        .systemId(systemID),
                    stack,
                    window,
                    useEglGraphicsBinding
                ),
                pp
            ));

            xrSession = new XrSession(pp.get(0), xrInstance);

            if (!missingXrDebug && !useEglGraphicsBinding) {
                var ciDebugUtils = XrDebugUtilsMessengerCreateInfoEXT.calloc(stack)
                    .type$Default()
                    .messageSeverities(
                        XR_DEBUG_UTILS_MESSAGE_SEVERITY_INFO_BIT_EXT |
                        XR_DEBUG_UTILS_MESSAGE_SEVERITY_WARNING_BIT_EXT |
                        XR_DEBUG_UTILS_MESSAGE_SEVERITY_ERROR_BIT_EXT
                    )
                    .messageTypes(
                        XR_DEBUG_UTILS_MESSAGE_TYPE_GENERAL_BIT_EXT |
                        XR_DEBUG_UTILS_MESSAGE_TYPE_VALIDATION_BIT_EXT |
                        XR_DEBUG_UTILS_MESSAGE_TYPE_PERFORMANCE_BIT_EXT |
                        XR_DEBUG_UTILS_MESSAGE_TYPE_CONFORMANCE_BIT_EXT
                    )
                    .userCallback((_, _, pCallbackData, _) -> {
                        var callbackData = XrDebugUtilsMessengerCallbackDataEXT.create(pCallbackData);
                        System.out.println("XR Debug Utils: " + callbackData.messageString());
                        return 0;
                    });

                System.out.println("Enabling OpenXR debug utils");
                check(xrCreateDebugUtilsMessengerEXT(xrInstance, ciDebugUtils, pp));
                xrDebugMessenger = new XrDebugUtilsMessengerEXT(pp.get(0), xrInstance);
            }
        }
    }

    public void createXRReferenceSpace() {
        try (var stack = stackPush()) {
            var pp = stack.mallocPointer(1);

            check(xrCreateReferenceSpace(
                xrSession,
                XrReferenceSpaceCreateInfo.malloc(stack)
                    .type$Default()
                    .next(NULL)
                    .referenceSpaceType(XR_REFERENCE_SPACE_TYPE_LOCAL)
                    .poseInReferenceSpace(XrPosef.malloc(stack)
                        .orientation(XrQuaternionf.malloc(stack)
                            .x(0)
                            .y(0)
                            .z(0)
                            .w(1))
                        .position$(XrVector3f.calloc(stack))),
                pp
            ));

            xrAppSpace = new XrSpace(pp.get(0), xrSession);
        }
    }

    public void createXRSwapchains() {
        try (var stack = stackPush()) {
            var systemProperties = XrSystemProperties.calloc(stack)
                .type$Default();
            check(xrGetSystemProperties(xrInstance, systemID, systemProperties));

            System.out.printf("Headset name:%s vendor:%d \n",
                memUTF8(memAddress(systemProperties.systemName())),
                systemProperties.vendorId());

            var trackingProperties = systemProperties.trackingProperties();
            System.out.printf("Headset orientationTracking:%b positionTracking:%b \n",
                trackingProperties.orientationTracking(),
                trackingProperties.positionTracking());

            var graphicsProperties = systemProperties.graphicsProperties();
            System.out.printf("Headset MaxWidth:%d MaxHeight:%d MaxLayerCount:%d \n",
                graphicsProperties.maxSwapchainImageWidth(),
                graphicsProperties.maxSwapchainImageHeight(),
                graphicsProperties.maxLayerCount());

            var pi = stack.mallocInt(1);

            check(xrEnumerateViewConfigurationViews(xrInstance, systemID, viewConfigType, pi, null));
            viewConfigs = XRHelper.fill(
                XrViewConfigurationView.calloc(pi.get(0)),
                XrViewConfigurationView.TYPE,
                XR_TYPE_VIEW_CONFIGURATION_VIEW
            );

            check(xrEnumerateViewConfigurationViews(xrInstance, systemID, viewConfigType, pi, viewConfigs));
            var viewCountNumber = pi.get(0);

            views = XRHelper.fill(
                XrView.calloc(viewCountNumber),
                XrView.TYPE,
                XR_TYPE_VIEW
            );

            if (viewCountNumber > 0) {
                check(xrEnumerateSwapchainFormats(xrSession, pi, null));
                var swapchainFormats = stack.mallocLong(pi.get(0));
                check(xrEnumerateSwapchainFormats(xrSession, pi, swapchainFormats));

                long[] desiredSwapchainFormats = {
                    GL_RGB10_A2,
                    GL_SRGB8,
                    GL_RGBA16F,
                    // The two below should only be used as a fallback, as they are linear color formats without enough bits for color
                    // depth, thus leading to banding.
                    GL_RGBA8,
                    GL31.GL_RGBA8_SNORM
                };

                out:
                for (var glFormatIter : desiredSwapchainFormats) {
                    for (var i = 0; i < swapchainFormats.limit(); i++) {
                        if (glFormatIter == swapchainFormats.get(i)) {
                            glColorFormat = glFormatIter;
                            break out;
                        }
                    }
                }

                if (glColorFormat == 0) {
                    throw new IllegalStateException("No compatable swapchain / framebuffer format availible");
                }

                swapchains = new Swapchain[viewCountNumber];
                for (var i = 0; i < viewCountNumber; i++) {
                    var viewConfig = viewConfigs.get(i);

                    var swapchainCreateInfo = XrSwapchainCreateInfo.malloc(stack)
                        .type$Default()
                        .next(NULL)
                        .createFlags(0)
                        .usageFlags(XR_SWAPCHAIN_USAGE_SAMPLED_BIT | XR_SWAPCHAIN_USAGE_COLOR_ATTACHMENT_BIT)
                        .format(glColorFormat)
                        .sampleCount(viewConfig.recommendedSwapchainSampleCount())
                        .width(viewConfig.recommendedImageRectWidth())
                        .height(viewConfig.recommendedImageRectHeight())
                        .faceCount(1)
                        .arraySize(1)
                        .mipCount(1);

                    var pp = stack.mallocPointer(1);
                    check(xrCreateSwapchain(xrSession, swapchainCreateInfo, pp));

                    var swapchainHandle = new XrSwapchain(pp.get(0), xrSession);

                    check(xrEnumerateSwapchainImages(swapchainHandle, pi, null));
                    var imageCount = pi.get(0);

                    var swapchainImageBuffer = XRHelper.fill(
                        XrSwapchainImageOpenGLKHR.calloc(imageCount),
                        XrSwapchainImageOpenGLKHR.TYPE,
                        XR_TYPE_SWAPCHAIN_IMAGE_OPENGL_KHR
                    );

                    check(xrEnumerateSwapchainImages(swapchainHandle, pi, XrSwapchainImageBaseHeader.create(swapchainImageBuffer)));
                    swapchains[i] = new Swapchain(swapchainHandle, swapchainCreateInfo.width(), swapchainCreateInfo.height(), swapchainImageBuffer);
                }
            }
        }
    }

    private void createOpenGLResourses() {
        swapchainFramebuffer = glGenFramebuffers();
        depthTextures = new HashMap<>(0);
        for (var swapchain : swapchains) {
            for (var swapchainImage : swapchain.images()) {
                var texture = glGenTextures();
                glBindTexture(GL_TEXTURE_2D, texture);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
                glTexImage2D(GL_TEXTURE_2D, 0, GL_DEPTH_COMPONENT32, swapchain.width(), swapchain.height(), 0, GL_DEPTH_COMPONENT, GL_FLOAT, (ByteBuffer)null);
                depthTextures.put(swapchainImage, texture);
            }
        }
        glBindTexture(GL_TEXTURE_2D, 0);

        textureShader = ShadersGL.createShaderProgram(ShadersGL.texVertShader, ShadersGL.texFragShader);
        colorShader = ShadersGL.createShaderProgram(ShadersGL.colVertShader, ShadersGL.colFragShader);
        screenShader = ShadersGL.createShaderProgram(ShadersGL.screenVertShader, ShadersGL.texFragShader);

        try (var stack = stackPush()) {
            {
                cubeVertexBuffer = glGenBuffers();
                glBindBuffer(GL_ARRAY_BUFFER, cubeVertexBuffer);
                glBufferData(GL_ARRAY_BUFFER, stack.floats(Geometry.cubeVertices), GL_STATIC_DRAW);

                cubeIndexBuffer = glGenBuffers();
                glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, cubeIndexBuffer);
                glBufferData(GL_ELEMENT_ARRAY_BUFFER, stack.shorts(Geometry.cubeIndices), GL_STATIC_DRAW);

                cubeVAO = glGenVertexArrays();
                glBindVertexArray(cubeVAO);
                glEnableVertexAttribArray(0);
                glEnableVertexAttribArray(1);
                glVertexAttribPointer(0, 3, GL_FLOAT, false, 4 * 3 * 2, 0);
                glVertexAttribPointer(1, 3, GL_FLOAT, false, 24, 12);
            }
            {
                quadVAO = glGenVertexArrays();
                quadVertexBuffer = glGenBuffers();
                glBindVertexArray(quadVAO);
                glBindBuffer(GL_ARRAY_BUFFER, quadVertexBuffer);
                glBufferData(GL_ARRAY_BUFFER, stack.floats(Geometry.quadVertices), GL_STATIC_DRAW);
                glEnableVertexAttribArray(0);
                glVertexAttribPointer(0, 2, GL_FLOAT, false, 4 * 4, 0);
                glEnableVertexAttribArray(1);
                glVertexAttribPointer(1, 2, GL_FLOAT, false, 4 * 4, 2 * 4);
            }
        }

        glBindBuffer(GL_ARRAY_BUFFER, 0);
        glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, 0);
        glBindVertexArray(0);
    }

    private boolean pollEvents() {
        glfwPollEvents();
        var event = readNextOpenXREvent();
        if (event == null) {
            return false;
        }

        do {
            switch (event.type()) {
                case XR_TYPE_EVENT_DATA_INSTANCE_LOSS_PENDING -> {
                    var instanceLossPending = XrEventDataInstanceLossPending.create(event);
                    System.err.printf("XrEventDataInstanceLossPending by %d\n", instanceLossPending.lossTime());
                    //*requestRestart = true;
                    return true;
                }
                case XR_TYPE_EVENT_DATA_SESSION_STATE_CHANGED -> {
                    var sessionStateChangedEvent = XrEventDataSessionStateChanged.create(event);
                    return OpenXRHandleSessionStateChangedEvent(sessionStateChangedEvent/*, requestRestart*/);
                }
                case XR_TYPE_EVENT_DATA_INTERACTION_PROFILE_CHANGED -> {
                }
                default -> System.out.printf("Ignoring event type %d\n", event.type());
            }
            event = readNextOpenXREvent();
        }
        while (event != null);

        return false;
    }

    private @Nullable XrEventDataBaseHeader readNextOpenXREvent() {
        // It is sufficient to just clear the XrEventDataBuffer header to
        // XR_TYPE_EVENT_DATA_BUFFER rather than recreate it every time
        eventDataBuffer.clear();
        eventDataBuffer.type$Default();
        var result = xrPollEvent(xrInstance, eventDataBuffer);
        if (result == XR_SUCCESS) {
            var header = XrEventDataBaseHeader.create(eventDataBuffer.address());
            if (header.type() == XR_TYPE_EVENT_DATA_EVENTS_LOST) {
                var dataEventsLost = XrEventDataEventsLost.create(header);
                System.out.printf("%d events lost\n", dataEventsLost.lostEventCount());
            }
            return header;
        }
        if (result == XR_EVENT_UNAVAILABLE) {
            return null;
        }
        throw new IllegalStateException(String.format("[XrResult failure %d in xrPollEvent]", result));
    }

    boolean OpenXRHandleSessionStateChangedEvent(XrEventDataSessionStateChanged stateChangedEvent) {
        var oldState = sessionState;
        sessionState = stateChangedEvent.state();

        System.out.printf("XrEventDataSessionStateChanged: state %s->%s session=%d time=%d\n", oldState, sessionState, stateChangedEvent.session(), stateChangedEvent.time());

        if ((stateChangedEvent.session() != NULL) && (stateChangedEvent.session() != xrSession.address())) {
            System.err.println("XrEventDataSessionStateChanged for unknown session");
            return false;
        }

        return switch (sessionState) {
            case XR_SESSION_STATE_READY -> {
                assert (xrSession != null);
                try (var stack = stackPush()) {
                    check(xrBeginSession(
                        xrSession,
                        XrSessionBeginInfo.malloc(stack)
                            .type$Default()
                            .next(NULL)
                            .primaryViewConfigurationType(viewConfigType)
                    ));
                    sessionRunning = true;
                    yield false;
                }
            }
            case XR_SESSION_STATE_STOPPING -> {
                assert (xrSession != null);
                sessionRunning = false;
                check(xrEndSession(xrSession));
                yield false;
            }
            case XR_SESSION_STATE_EXITING ->
                // Do not attempt to restart because user closed this session.
                //*requestRestart = false;
                true;
            case XR_SESSION_STATE_LOSS_PENDING ->
                // Poll for a new instance.
                //*requestRestart = true;
                true;
            default -> false;
        };
    }

    private void renderFrameOpenXR() {
        try (var stack = stackPush()) {
            var frameState = XrFrameState.calloc(stack)
                .type$Default();

            check(xrWaitFrame(
                xrSession,
                XrFrameWaitInfo.calloc(stack)
                    .type$Default(),
                frameState
            ));

            check(xrBeginFrame(
                xrSession,
                XrFrameBeginInfo.calloc(stack)
                    .type$Default()
            ));

            var layerProjection = XrCompositionLayerProjection.calloc(stack)
                .type$Default();

            var layers = stack.callocPointer(1);

            var didRender = false;
            if (frameState.shouldRender()) {
                if (renderLayerOpenXR(stack, frameState.predictedDisplayTime(), layerProjection)) {
                    layers.put(0, layerProjection);
                    didRender = true;
                } else {
                    System.out.println("Didn't render");
                }
            } else {
                System.out.println("Shouldn't render");
            }

            check(xrEndFrame(
                xrSession,
                XrFrameEndInfo.malloc(stack)
                    .type$Default()
                    .next(NULL)
                    .displayTime(frameState.predictedDisplayTime())
                    .environmentBlendMode(XR_ENVIRONMENT_BLEND_MODE_OPAQUE)
                    .layers(didRender ? layers : null)
                    .layerCount(didRender ? layers.remaining() : 0)
            ));
        }
    }

    private boolean renderLayerOpenXR(MemoryStack stack, long predictedDisplayTime, XrCompositionLayerProjection layer) {
        var viewState = XrViewState.calloc(stack)
            .type$Default();

        var pi = stack.mallocInt(1);
        check(xrLocateViews(
            xrSession,
            XrViewLocateInfo.malloc(stack)
                .type$Default()
                .next(NULL)
                .viewConfigurationType(viewConfigType)
                .displayTime(predictedDisplayTime)
                .space(xrAppSpace),
            viewState,
            pi,
            views
        ));

        if ((viewState.viewStateFlags() & XR_VIEW_STATE_POSITION_VALID_BIT) == 0 ||
            (viewState.viewStateFlags() & XR_VIEW_STATE_ORIENTATION_VALID_BIT) == 0) {
            return false;  // There is no valid tracking poses for the views.
        }

        var viewCountOutput = pi.get(0);
        assert (viewCountOutput == views.capacity());
        assert (viewCountOutput == viewConfigs.capacity());
        assert (viewCountOutput == swapchains.length);

        var projectionLayerViews = XRHelper.fill(
            XrCompositionLayerProjectionView.calloc(viewCountOutput, stack),
            XrCompositionLayerProjectionView.TYPE,
            XR_TYPE_COMPOSITION_LAYER_PROJECTION_VIEW
        );

        // Render view to the appropriate part of the swapchain image.
        for (var viewIndex = 0; viewIndex < viewCountOutput; viewIndex++) {
            // Each view has a separate swapchain which is acquired, rendered to, and released.
            var viewSwapchain = swapchains[viewIndex];

            check(xrAcquireSwapchainImage(
                viewSwapchain.handle(),
                XrSwapchainImageAcquireInfo.calloc(stack)
                    .type$Default(),
                pi
            ));
            var swapchainImageIndex = pi.get(0);

            check(xrWaitSwapchainImage(
                viewSwapchain.handle(),
                XrSwapchainImageWaitInfo.malloc(stack)
                    .type$Default()
                    .next(NULL)
                    .timeout(XR_INFINITE_DURATION)
            ));

            var projectionLayerView = projectionLayerViews.get(viewIndex)
                .pose(views.get(viewIndex).pose())
                .fov(views.get(viewIndex).fov())
                .subImage(si -> si
                    .swapchain(viewSwapchain.handle())
                    .imageRect(rect -> rect
                        .offset(offset -> offset
                            .x(0)
                            .y(0))
                        .extent(extent -> extent
                            .width(viewSwapchain.width())
                            .height(viewSwapchain.height())
                        )));

            OpenGLRenderView(projectionLayerView, viewSwapchain.images().get(swapchainImageIndex), viewIndex);

            check(xrReleaseSwapchainImage(
                viewSwapchain.handle(),
                XrSwapchainImageReleaseInfo.calloc(stack)
                    .type$Default()
            ));
        }

        layer.space(xrAppSpace);
        layer.views(projectionLayerViews);
        return true;
    }

    private static final Matrix4f modelviewMatrix  = new Matrix4f();
    private static final Matrix4f projectionMatrix = new Matrix4f();
    private static final Matrix4f viewMatrix       = new Matrix4f();

    private static final FloatBuffer mvpMatrix = BufferUtils.createFloatBuffer(16);

    private void OpenGLRenderView(XrCompositionLayerProjectionView layerView, XrSwapchainImageOpenGLKHR swapchainImage, int viewIndex) {
        glBindFramebuffer(GL_FRAMEBUFFER, swapchainFramebuffer);

        glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, swapchainImage.image(), 0);
        glFramebufferTexture2D(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_TEXTURE_2D, depthTextures.get(swapchainImage), 0);

        var imageRect = layerView.subImage().imageRect();
        glViewport(
            imageRect.offset().x(),
            imageRect.offset().y(),
            imageRect.extent().width(),
            imageRect.extent().height()
        );

        float[] DarkSlateGray = {0.184313729f, 0.309803933f, 0.309803933f};
        glClearColor(DarkSlateGray[0], DarkSlateGray[1], DarkSlateGray[2], 1.0f);
        glClearDepth(1.0f);
        glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT | GL_STENCIL_BUFFER_BIT);

        glFrontFace(GL_CW);
        glCullFace(GL_BACK);
        glEnable(GL_DEPTH_TEST);

        var pose        = layerView.pose();
        var pos         = pose.position$();
        var orientation = pose.orientation();
        XRHelper.applyProjectionToMatrix(projectionMatrix.identity(), layerView.fov(), 0.1f, 100f, false);
        viewMatrix.translationRotateScaleInvert(
            pos.x(), pos.y(), pos.z(),
            orientation.x(), orientation.y(), orientation.z(), orientation.w(),
            1, 1, 1
        );

        glDisable(GL_CULL_FACE); // Disable back-face culling so we can see the inside of the world-space cube and backside of the plane

        {   // Rotating plane
            modelviewMatrix.translation(0, 0, -3).rotate((float)-glfwGetTime(), 1, 0, 0);
            glUseProgram(colorShader);
            glUniformMatrix4fv(glGetUniformLocation(colorShader, "projection"), false, projectionMatrix.get(mvpMatrix));
            glUniformMatrix4fv(glGetUniformLocation(colorShader, "view"), false, viewMatrix.get(mvpMatrix));
            glUniformMatrix4fv(glGetUniformLocation(colorShader, "model"), false, modelviewMatrix.get(mvpMatrix));
            glBindVertexArray(quadVAO);
            glDrawArrays(GL_TRIANGLES, 0, 6);
        }

        {   // World-space cube
            modelviewMatrix.identity().scale(10);
            glUniformMatrix4fv(glGetUniformLocation(colorShader, "model"), false, modelviewMatrix.get(mvpMatrix));
            glBindVertexArray(cubeVAO);
            glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, cubeIndexBuffer);
            glDrawElements(GL_TRIANGLES, 36, GL_UNSIGNED_SHORT, 0);
        }

        glEnable(GL_CULL_FACE);

        glBindFramebuffer(GL_FRAMEBUFFER, 0);

        if (viewIndex == 0 || true) { // The view to the GLFW window
            try (var stack = stackPush()) {
                var swapchain = swapchains[viewIndex];

                var ww = stack.mallocInt(1);
                var wh = stack.mallocInt(1);
                glfwGetWindowSize(window, ww, wh);

                var wh2 = (int)(((float)swapchain.height() / swapchain.width()) * ww.get(0));
                if (wh2 > wh.get(0)) {
                    var ww2 = (int)(((float)swapchain.width() / swapchain.height()) * wh.get(0));
                    glViewport(ww2 * viewIndex, 0, ww2, wh.get(0));
                } else {
                    glViewport(ww.get(0) * viewIndex, 0, ww.get(0), wh2);
                }
            }
            glFrontFace(GL_CCW);
            glUseProgram(screenShader);
            glBindVertexArray(quadVAO);
            glDisable(GL_DEPTH_TEST);
            glBindTexture(GL_TEXTURE_2D, swapchainImage.image());
            glDrawArrays(GL_TRIANGLES, 0, 6);
            if (viewIndex == swapchains.length - 1) {
                glFlush();
            }
        }
    }

    public void check(int result) {
        if (XR_SUCCEEDED(result)) {
            return;
        }

        if (xrInstance != null) {
            var str = stackMalloc(XR_MAX_RESULT_STRING_SIZE);
            if (xrResultToString(xrInstance, result, str) >= 0) {
                throw new IllegalStateException(memUTF8(str, memLengthNT1(str)));
            }
        }

        throw new IllegalStateException("XR method returned " + result);
    }

    private static final class Geometry {

        static float[] cubeVertices = {
            -0.5f, 0.5f, -0.5f, 0.25f, 0f, 0f, -0.5f, -0.5f, 0.5f, 0.25f, 0f, 0f, -0.5f, -0.5f, -0.5f, 0.25f, 0f, 0f, -0.5f, 0.5f, -0.5f, 0.25f, 0f, 0f, -0.5f, 0.5f, 0.5f, 0.25f, 0f, 0f, -0.5f, -0.5f, 0.5f, 0.25f, 0f, 0f,
            0.5f, 0.5f, -0.5f, 1f, 0f, 0f, 0.5f, -0.5f, -0.5f, 1f, 0f, 0f, 0.5f, -0.5f, 0.5f, 1f, 0f, 0f, 0.5f, 0.5f, -0.5f, 1f, 0f, 0f, 0.5f, -0.5f, 0.5f, 1f, 0f, 0f, 0.5f, 0.5f, 0.5f, 1f, 0f, 0f,
            -0.5f, -0.5f, -0.5f, 0f, 0.25f, 0f, -0.5f, -0.5f, 0.5f, 0f, 0.25f, 0f, 0.5f, -0.5f, 0.5f, 0f, 0.25f, 0f, -0.5f, -0.5f, -0.5f, 0f, 0.25f, 0f, 0.5f, -0.5f, 0.5f, 0f, 0.25f, 0f, 0.5f, -0.5f, -0.5f, 0f, 0.25f, 0f,
            -0.5f, 0.5f, -0.5f, 0f, 1f, 0f, 0.5f, 0.5f, -0.5f, 0f, 1f, 0f, 0.5f, 0.5f, 0.5f, 0f, 1f, 0f, -0.5f, 0.5f, -0.5f, 0f, 1f, 0f, 0.5f, 0.5f, 0.5f, 0f, 1f, 0f, -0.5f, 0.5f, 0.5f, 0f, 1f, 0f,
            -0.5f, -0.5f, -0.5f, 0f, 0f, 0.25f, 0.5f, -0.5f, -0.5f, 0f, 0f, 0.25f, 0.5f, 0.5f, -0.5f, 0f, 0f, 0.25f, -0.5f, -0.5f, -0.5f, 0f, 0f, 0.25f, 0.5f, 0.5f, -0.5f, 0f, 0f, 0.25f, -0.5f, 0.5f, -0.5f, 0f, 0f, 0.25f,
            -0.5f, -0.5f, 0.5f, 0f, 0f, 1f, -0.5f, 0.5f, 0.5f, 0f, 0f, 1f, 0.5f, 0.5f, 0.5f, 0f, 0f, 1f, -0.5f, -0.5f, 0.5f, 0f, 0f, 1f, 0.5f, 0.5f, 0.5f, 0f, 0f, 1f, 0.5f, -0.5f, 0.5f, 0f, 0f, 1f
        };

        // Winding order is clockwise. Each side uses a different color.
        static short[] cubeIndices = {
            0, 1, 2, 3, 4, 5,
            6, 7, 8, 9, 10, 11,
            12, 13, 14, 15, 16, 17,
            18, 19, 20, 21, 22, 23,
            24, 25, 26, 27, 28, 29,
            30, 31, 32, 33, 34, 35,
        };

        static float[] quadVertices = { // vertex attributes for a quad that fills the entire screen in Normalized Device Coordinates.
            // positions   // texCoords
            -1.0f, 1.0f, 0.0f, 1.0f,
            -1.0f, -1.0f, 0.0f, 0.0f,
            1.0f, -1.0f, 1.0f, 0.0f,

            -1.0f, 1.0f, 0.0f, 1.0f,
            1.0f, -1.0f, 1.0f, 0.0f,
            1.0f, 1.0f, 1.0f, 1.0f
        };
    }

}