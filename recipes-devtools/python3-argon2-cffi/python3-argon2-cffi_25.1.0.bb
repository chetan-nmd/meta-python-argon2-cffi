SUMMARY = "Secure Argon2 password hashing for Python via CFFI"
DESCRIPTION = "Argon2 won the Password Hashing Competition; argon2-cffi is the simplest way to use it in Python."
HOMEPAGE = "https://argon2-cffi.readthedocs.io/"
LICENSE = "MIT"

# From the LICENSE hash on PyPI (or compute yourself via md5sum)
LIC_FILES_CHKSUM = "file://LICENSE;md5=e91e96ef55f45fe9caf7fc3e73672c4b"

# Direct link to the sdist from the PyPI page
# (this is the exact URL shown under "Download URL" for argon2_cffi-25.1.0.tar.gz)

SRC_URI = "https://files.pythonhosted.org/packages/0e/89/ce5af8a7d472a67cc819d5d998aa8c82c5d860608c4db9f46f1162d7dab9/argon2_cffi-${PV}.tar.gz"
SRC_URI[sha256sum] = "694ae5cc8a42f4c4e2bf2ca0e64e51e23a040c6a517a85074683d3959e1346c1"

# The directory name inside the tarball
S = "${WORKDIR}/argon2_cffi-${PV}"

# No more: PYPI_PACKAGE
# No more: inherit pypi
inherit python_hatchling

# Build-time deps for the build backend (NATIVE!)
DEPENDS += " \
    python3-hatch-vcs-native \
    python3-hatch-fancy-pypi-readme-native \
"

# The wrapper needs the bindings package at runtime
RDEPENDS:${PN} += " \
    python3-argon2-cffi-bindings \
    python3-typing-extensions \
"
