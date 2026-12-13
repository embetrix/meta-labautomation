# SPDX-License-Identifier: MIT
# Copyright 2026 Embetrix Embedded Systems Solutions <ayoub.zaki@embetrix.com>

SUMMARY = "Containerized Jenkins inbound agent with a labgrid client"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = " \
    file://environment \
    file://jenkins-agent.service \
    file://jenkins-agent-load \
"

inherit systemd

S = "${UNPACKDIR}"

DEPENDS = "skopeo-native jq-native"
PACKAGE_ARCH = "${MACHINE_ARCH}"

RDEPENDS:${PN} = "podman volatile-binds"
SYSTEMD_SERVICE:${PN} = "jenkins-agent.service"
SYSTEMD_AUTO_ENABLE:${PN} = "enable"

do_compile[depends] += "jenkins-agent-image:do_image_complete"
do_compile() {
    skopeo --insecure-policy copy \
        oci:${DEPLOY_DIR_IMAGE}/jenkins-agent-image-${PV}-oci:${PV} \
        docker-archive:${B}/image.tar:localhost/labautomation/jenkins-agent:${PV}
    tar -xOf ${B}/image.tar manifest.json | jq -er '.[0].Config | rtrimstr(".json")' > ${B}/image.id
}

do_install() {
    install -d -m 0700 ${D}${sysconfdir}/jenkins-agent
    install -m 0600 ${UNPACKDIR}/environment ${D}${sysconfdir}/jenkins-agent/environment
    install -d ${D}${datadir}/jenkins-agent
    install -m 0644 ${B}/image.tar ${B}/image.id ${D}${datadir}/jenkins-agent/
    install -d ${D}${libexecdir}
    sed -e 's|@BINDIR@|${bindir}|g' \
        -e 's|@DATADIR@|${datadir}|g' \
        -e 's|@VERSION@|${PV}|g' \
        ${UNPACKDIR}/jenkins-agent-load > ${D}${libexecdir}/jenkins-agent-load
    chmod 0755 ${D}${libexecdir}/jenkins-agent-load
    install -d ${D}${systemd_system_unitdir}
    sed -e 's|@BINDIR@|${bindir}|g' \
        -e 's|@LIBEXECDIR@|${libexecdir}|g' \
        -e 's|@SYSCONFDIR@|${sysconfdir}|g' \
        -e 's|@DATADIR@|${datadir}|g' \
        -e 's|@IMAGE@|localhost/labautomation/jenkins-agent:${PV}|g' \
        ${UNPACKDIR}/jenkins-agent.service > ${D}${systemd_system_unitdir}/jenkins-agent.service
}

FILES:${PN} += "${datadir}/jenkins-agent"
CONFFILES:${PN} = "${sysconfdir}/jenkins-agent/environment"
