SUMMARY = "Claude Code native binary"
LICENSE = "CLOSED"

CLAUDE_PLATFORM:x86-64 = "linux-x64"
CLAUDE_PLATFORM:aarch64 = "linux-arm64"
SRC_URI = "https://downloads.claude.ai/claude-code-releases/${PV}/${CLAUDE_PLATFORM}/claude;downloadfilename=claude-${PV}-${CLAUDE_PLATFORM};unpack=0"
SRC_URI[sha256sum] = "${CLAUDE_SHA256}"
CLAUDE_SHA256:x86-64 = "b76dfbed1b73751a5485bb8d44ea15325854909ac82010a77143b6210c220d06"
CLAUDE_SHA256:aarch64 = "da5e5a2b886c5d1322ceaeb7f187007f7fb43bed5420e570d8de7f136d2f9efb"

S = "${UNPACKDIR}"
COMPATIBLE_HOST = "(x86_64|aarch64).*-linux"

inherit bin_package

INHIBIT_PACKAGE_STRIP = "1"
INHIBIT_PACKAGE_DEBUG_SPLIT = "1"
INSANE_SKIP:${PN} += "already-stripped ldflags"
RDEPENDS:${PN} = "bash ca-certificates libgcc libstdc++"

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${UNPACKDIR}/claude-${PV}-${CLAUDE_PLATFORM} ${D}${bindir}/claude
}
