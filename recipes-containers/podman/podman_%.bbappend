FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI += "file://storage.conf file://socket.conf"

inherit useradd

USERADD_PACKAGES = "${PN}"
GROUPADD_PARAM:${PN} = "--system podman"

# Keep the CLI wrapper for runners that call docker directly
PODMAN_FEATURES = "docker"
SYSTEMD_SERVICE:${PN} = "podman.socket"
SYSTEMD_AUTO_ENABLE:${PN} = "enable"

RDEPENDS:${PN} += "volatile-binds"

do_install:append() {
    install -d ${D}${localstatedir}/lib/containers
    install -d ${D}${systemd_system_unitdir}/podman.service.d
    install -m 0644 ${UNPACKDIR}/storage.conf ${D}${systemd_system_unitdir}/podman.service.d/storage.conf
    install -d ${D}${systemd_system_unitdir}/podman.socket.d
    install -m 0644 ${UNPACKDIR}/socket.conf ${D}${systemd_system_unitdir}/podman.socket.d/access.conf
}

FILES:${PN} += "${localstatedir}/lib/containers"
