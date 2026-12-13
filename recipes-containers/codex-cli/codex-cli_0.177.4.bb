SUMMARY = "Podman image and launcher for Codex CLI"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://codex-cli"
S = "${UNPACKDIR}"

DEPENDS = "skopeo-native jq-native"
PACKAGE_ARCH = "${MACHINE_ARCH}"

RDEPENDS:${PN} = "podman"

do_compile[depends] += "codex-cli-image:do_image_complete"
do_compile() {
    skopeo --insecure-policy copy \
        oci:${DEPLOY_DIR_IMAGE}/codex-cli-image-${PV}-oci:${PV} \
        docker-archive:${B}/image.tar:localhost/labautomation/codex-cli:${PV}
    tar -xOf ${B}/image.tar manifest.json | jq -er '.[0].Config | rtrimstr(".json")' > ${B}/image.id
}

do_install() {
    install -d ${D}${bindir} ${D}${datadir}/codex-cli
    install -m 0644 ${B}/image.tar ${B}/image.id ${D}${datadir}/codex-cli/
    sed -e 's|@CODEX_CLI_VERSION@|${PV}|g' \
        -e 's|@DATADIR@|${datadir}|g' \
        ${UNPACKDIR}/codex-cli > ${D}${bindir}/codex-cli
    chmod 0755 ${D}${bindir}/codex-cli
}

FILES:${PN} += "${datadir}/codex-cli"
