SUMMARY = "Container deployment of the labgrid-plugins web dashboard"
HOMEPAGE = "https://tfcollins.github.io/labgrid-plugins/"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

SRC_URI = " \
    file://compose.yaml \
    file://environment \
    file://nginx.conf \
    file://labgrid-dashboard.service \
    file://labgrid-dashboard-compose \
"
inherit systemd features_check
REQUIRED_DISTRO_FEATURES = "systemd"

S = "${UNPACKDIR}"

DEPENDS = "skopeo-native jq-native"
PACKAGE_ARCH = "${MACHINE_ARCH}"
RDEPENDS:${PN} = "podman podman-compose coreutils nginx python3-labgrid-coordinator volatile-binds"
SYSTEMD_SERVICE:${PN} = "labgrid-dashboard.service"
SYSTEMD_AUTO_ENABLE:${PN} = "enable"

do_configure[noexec] = "1"
do_compile[depends] += "labgrid-dashboard-api-image:do_image_complete labgrid-dashboard-web-image:do_image_complete"
do_compile() {
    for component in api web; do
        skopeo --insecure-policy copy \
            oci:${DEPLOY_DIR_IMAGE}/labgrid-dashboard-$component-image-${PV}-oci:${PV} \
            docker-archive:${B}/$component.tar:localhost/labautomation/labgrid-dashboard-$component:${PV}
        tar -xOf ${B}/$component.tar manifest.json | jq -er '.[0].Config | rtrimstr(".json")' > ${B}/$component.id
    done
}

do_install() {
    install -d -m 0700 ${D}${sysconfdir}/labgrid-dashboard/ssh
    install -m 0600 ${UNPACKDIR}/environment ${D}${sysconfdir}/labgrid-dashboard/environment
    install -m 0644 ${UNPACKDIR}/nginx.conf ${D}${sysconfdir}/labgrid-dashboard/nginx.conf

    install -d ${D}${datadir}/labgrid-dashboard
    install -m 0644 ${B}/api.tar ${B}/web.tar ${B}/api.id ${B}/web.id ${D}${datadir}/labgrid-dashboard/

    sed -e 's|@SYSCONFDIR@|${sysconfdir}|g' \
        -e 's|@VERSION@|${PV}|g' \
        ${UNPACKDIR}/compose.yaml > ${D}${datadir}/labgrid-dashboard/compose.yaml
    install -d ${D}${libexecdir}
    sed -e 's|@BINDIR@|${bindir}|g' \
        -e 's|@SYSCONFDIR@|${sysconfdir}|g' \
        -e 's|@DATADIR@|${datadir}|g' \
        -e 's|@VERSION@|${PV}|g' \
        ${UNPACKDIR}/labgrid-dashboard-compose > ${D}${libexecdir}/labgrid-dashboard-compose
    chmod 0755 ${D}${libexecdir}/labgrid-dashboard-compose
    install -d ${D}${systemd_system_unitdir}
    sed -e 's|@BINDIR@|${bindir}|g' \
        -e 's|@LIBEXECDIR@|${libexecdir}|g' \
        -e 's|@SYSCONFDIR@|${sysconfdir}|g' \
        -e 's|@DATADIR@|${datadir}|g' \
        ${UNPACKDIR}/labgrid-dashboard.service > ${D}${systemd_system_unitdir}/labgrid-dashboard.service
}

FILES:${PN} += "${datadir}/labgrid-dashboard"
CONFFILES:${PN} = "${sysconfdir}/labgrid-dashboard/environment ${sysconfdir}/labgrid-dashboard/nginx.conf"
