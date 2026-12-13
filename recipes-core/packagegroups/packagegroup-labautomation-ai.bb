SUMMARY = "AI command-line tools for lab automation"
LICENSE = "MIT"

inherit packagegroup

RDEPENDS:${PN} = " \
    claude-code \
    codex-cli \
"
