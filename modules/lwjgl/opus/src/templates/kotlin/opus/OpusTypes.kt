/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opus

import org.lwjgl.generator.*

val OPUS_BINDING = simpleBinding(
    Module.OPUS,
    libraryExpression = """Configuration.OPUS_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("opus"))""",
    bundledWithLWJGL = true
)
val OPUS_BINDING_DELEGATE = OPUS_BINDING.delegate("Opus.getLibrary()", "Opus.LIBRARY_CONFIG")

/** Generates a CTL function's typed variadic overloads and request-object adapter. */
fun NativeClass.ctl(name: String, state: Parameter) {
    val interfaceName = name
        .removeSuffix("_ctl")
        .split('_')
        .joinToString("") {
            it.replaceFirstChar(Char::uppercase)
        } + "CTL"

    val binding = FFMBinding(
        interfaceName,
        name.uppercase(),
        extends = "Opus.CTL",
        prefix = ffmPrefix + name.removeSuffix("ctl")
    )

    val function = binding..Variadic(2)..int("$name@V", state, int("request"))

    private..binding..Variadic(2)..int("$name@I", state, int("request"), int("value"))
    private..binding..Variadic(2)..int("$name@P", state, int("request"), nullable..opaque_p("address"))
    private..binding..Variadic(2)..int("$name@PI", state, int("request"), nullable..opaque_p("address"), int("value"))

    customMethod("""
    public static int ${function.name}(@NativeType("${state.nativeType.name}") long ${state.name}, CTLRequest request) {
        return request.invoke(${binding.instanceName}, ${state.name});
    }
    """)
}

val opus_int16 = IntegerType("opus_int16", PrimitiveMapping.SHORT)
val opus_int32 = IntegerType("opus_int32", PrimitiveMapping.INT)

val OpusEncoder = "OpusEncoder".opaque
val OpusDecoder = "OpusDecoder".opaque

val OpusDREDDecoder = "OpusDREDDecoder".opaque
val OpusDRED = "OpusDRED".opaque

val OpusRepacketizer = "OpusRepacketizer".opaque

val OpusMSEncoder = "OpusMSEncoder".opaque
val OpusMSDecoder = "OpusMSDecoder".opaque

val OpusCustomEncoder = "OpusCustomEncoder".opaque
val OpusCustomDecoder = "OpusCustomDecoder".opaque
val OpusCustomMode = "OpusCustomMode".opaque

val OpusProjectionEncoder = "OpusProjectionEncoder".opaque
val OpusProjectionDecoder = "OpusProjectionDecoder".opaque