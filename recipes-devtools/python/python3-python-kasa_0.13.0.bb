SUMMARY = "TP-Link smart device control"
LICENSE = "GPL-3.0-or-later"
LIC_FILES_CHKSUM = "file://LICENSE;md5=2985c82f73ff609676c9768564d19673"

inherit pypi python_hatchling

PYPI_PACKAGE = "python_kasa"
SRC_URI[sha256sum] = "26d97e6ff2491ff299a19064155729c21949169ce0487d77c8b5d7965de4d92a"
RDEPENDS:${PN} = "python3-aiohttp python3-asyncclick python3-cryptography python3-mashumaro"
