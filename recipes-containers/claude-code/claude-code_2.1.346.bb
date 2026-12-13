SUMMARY = "Podman image and launcher for Claude Code"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://claude-code"
S = "${UNPACKDIR}"

DEPENDS = "skopeo-native jq-native"
PACKAGE_ARCH = "${MACHINE_ARCH}"

RDEPENDS:${PN} = "podman"

do_compile[depends] += "claude-code-image:do_image_complete"
do_compile() {
    skopeo --insecure-policy copy \
        oci:${DEPLOY_DIR_IMAGE}/claude-code-image-${PV}-oci:${PV} \
        docker-archive:${B}/image.tar:localhost/labautomation/claude-code:${PV}
    tar -xOf ${B}/image.tar manifest.json | jq -er '.[0].Config | rtrimstr(".json")' > ${B}/image.id
}

do_install() {
    install -d ${D}${bindir} ${D}${datadir}/claude-code
    install -m 0644 ${B}/image.tar ${B}/image.id ${D}${datadir}/claude-code/
    sed -e 's|@CLAUDE_CODE_VERSION@|${PV}|g' \
        -e 's|@DATADIR@|${datadir}|g' \
        ${UNPACKDIR}/claude-code > ${D}${bindir}/claude-code
    chmod 0755 ${D}${bindir}/claude-code
}

FILES:${PN} += "${datadir}/claude-code"
