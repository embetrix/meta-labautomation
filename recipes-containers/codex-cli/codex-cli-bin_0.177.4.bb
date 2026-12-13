SUMMARY = "Codex CLI native binaries"
LICENSE = "Apache-2.0 & MIT & LGPL-2.0-or-later"
LIC_FILES_CHKSUM = " \
    file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10 \
    file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302 \
    file://${COMMON_LICENSE_DIR}/LGPL-2.0-or-later;md5=6d2d9952d88b50a51a5c73dc431d06c7 \
"

SRC_URI = "https://github.com/openai/codex/releases/download/rust-v${PV}/codex-package-${TARGET_ARCH}-unknown-linux-musl.tar.gz"
SRC_URI[sha256sum] = "${CODEX_SHA256}"
CODEX_SHA256:x86-64 = "5723c51c71532ed4b14f842a1378b1662ec893164613f639aa61a6bdb13248e9"
CODEX_SHA256:aarch64 = "708fa553af00bb0ced3695b4d461517a27274aa95bb0d4431061e71f962c0f94"

S = "${UNPACKDIR}"
COMPATIBLE_HOST = "(x86_64|aarch64).*-linux"

inherit bin_package

INHIBIT_PACKAGE_STRIP = "1"
INHIBIT_PACKAGE_DEBUG_SPLIT = "1"
INSANE_SKIP:${PN} += "already-stripped ldflags"
RDEPENDS:${PN} = "bash ca-certificates"

do_install() {
    install -d ${D}/opt/codex/codex-resources ${D}${bindir}
    cp -R ${S}/bin ${S}/codex-path ${D}/opt/codex/
    install -m 0644 ${S}/codex-package.json ${D}/opt/codex/
    install -m 0755 ${S}/codex-resources/bwrap ${D}/opt/codex/codex-resources/
    ln -s /opt/codex/bin/codex ${D}${bindir}/codex
}
