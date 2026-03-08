SUMMARY = "Low-level Python CFFI Bindings for Argon2"
DESCRIPTION = "Low-level CFFI bindings to the Argon2 password hashing algorithm, with a vendored Argon2 implementation."
HOMEPAGE = "https://pypi.org/project/argon2-cffi-bindings/"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=4642dfcbd13c1cc49e9f99df9de51ba1"

# Real PyPI project name
PYPI_PACKAGE = "argon2-cffi-bindings"

inherit pypi python_setuptools_build_meta

# Just let pypi.bbclass generate SRC_URI; we only set checksum
SRC_URI[sha256sum] = "bb89ceffa6c791807d1305ceb77dbfacc5aa499891d2c55661c6459651fc39e3"

# Build-time deps for the backend + CFFI
DEPENDS += " \
    python3-build-native \
    python3-installer-native \
    python3-wheel-native \
    python3-cffi-native \
    python3-setuptools-scm-native \
"

# Runtime deps
RDEPENDS:${PN} += " \
    python3-cffi \
"

# *** Critical for cross-compiling: disable SSE2 heuristics ***
export ARGON2_CFFI_USE_SSE2 = "0"
