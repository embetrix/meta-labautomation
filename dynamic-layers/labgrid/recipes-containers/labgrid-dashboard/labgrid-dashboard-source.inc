HOMEPAGE = "https://tfcollins.github.io/labgrid-plugins/"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${UNPACKDIR}/source/LICENSE;md5=86d3f3a95c324c9479bd8986968f4327"

SRCREV = "e1088e62c0f8cd4688c7e92262b16798f28a78ad"
SRC_URI = " \
    git://github.com/tfcollins/labgrid-plugins.git;protocol=https;nobranch=1;destsuffix=source \
    file://0001-configure-dashboard-for-labautomation.patch \
    file://0002-handle-telnet-serial-consoles.patch \
    file://0003-serve-dashboard-under-labgrid.patch \
    file://0004-enforce-console-ownership.patch \
    file://0005-connect-to-local-rest-power.patch \
    file://0006-read-only-console-watch.patch \
"
S = "${UNPACKDIR}/source"
