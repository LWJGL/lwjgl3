# LWJGL compatibility

## Java

LWJGL requires JDK 25 or later. We support the two most recent LTS releases,
starting with JDK 25.

The [build workflow](../.github/workflows/build.yml) compiles with JDK 25.
Native Linux, macOS and Windows builds run the full suite on JDKs 25, 27 and
28 (currently EA). Linux and Windows x64 also run the memory and FFM tests on
JDK 26. FreeBSD runs the full suite on JDK 25.

CI tests [GraalVM Native Image](GRAALVM.md) on Linux x64, Windows
x64 and macOS ARM64. Use the latest GraalVM 25 point release.

## Native platforms

LWJGL supports 64-bit targets only. Support for Linux ARM32 and Windows x86
has ended.

| Target | Compatibility baseline | CI build |
| --- | --- | --- |
| FreeBSD x64 | `-march=x86-64-v2` | FreeBSD 14.4 with Clang |
| Linux x64 | `-march=x86-64-v2`, glibc 2.28 | AlmaLinux 8 with GCC 15 |
| Linux ARM64 | Ubuntu runner baseline | Ubuntu 24.04 with GCC 14 |
| Linux PPC64LE | `-mcpu=powerpc64le`, Ubuntu runner baseline | Cross-compiled on Ubuntu 24.04 with GCC 14 |
| Linux RISC-V 64 | `-march=rv64g`, Ubuntu runner baseline | Cross-compiled on Ubuntu 24.04 with GCC 14 |
| macOS x64 | macOS 12.0, `-march=x86-64-v3` | Apple Clang on `macos-26-intel` |
| macOS ARM64 | macOS 12.0 | Apple Clang on `macos-26` |
| Windows x64 | Windows 10, `/arch:SSE4.2` | Visual Studio 2026 on `windows-2025` |
| Windows ARM64 | Windows 10 | Visual Studio 2026 on `windows-11-arm` |

The [native checks](../.github/actions/README.md#reproduce-a-native-check)
verify compiler flags and inspect the built and bundled libraries. Cross builds
stop after these checks.

* **FreeBSD** follows the release end-of-life schedule. CI stays on 14.4 until
  it reaches end of life, then moves to 14.5.
* **Linux x64** pairs a recent GCC with an older glibc on a best-effort basis.
  CI rejects references to glibc symbols newer than `GLIBC_2.28`.
* **Other Linux targets** follow the oldest non-deprecated Ubuntu runner on
  GitHub Actions. They have no separate glibc version limit.
* **macOS** generally follows the oldest deployment target supported by Xcode.
  The bundled KosmicKrisp Vulkan driver requires macOS 26.0 on ARM64.
  LWJGL uses the bundled MoltenVK driver on earlier systems and on Intel Macs.
* **Windows 10** will remain supported through at least 2029. Earlier Windows
  versions may work but are unsupported.
