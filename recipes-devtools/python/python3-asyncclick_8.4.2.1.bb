SUMMARY = "Async command-line interface tools"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=1fa98232fd645608937a0fdc82e999b8"

inherit pypi python_flit_core

SRC_URI[sha256sum] = "8f259376ae8d4fcd91961c8ad3e85e9b63c9cf181a122201c7dfed3d7f6024b8"
RDEPENDS:${PN} = "python3-anyio python3-asyncio python3-compression python3-io python3-shell python3-unixadmin"
