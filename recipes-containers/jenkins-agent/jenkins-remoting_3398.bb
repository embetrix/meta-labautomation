SUMMARY = "Jenkins inbound agent"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

REMOTING_VERSION = "3398.v6017b_7079644"
SRC_URI = " \
    https://repo.jenkins-ci.org/releases/org/jenkins-ci/main/remoting/${REMOTING_VERSION}/remoting-${REMOTING_VERSION}.jar;name=agent;unpack=0 \
    file://jenkins-agent-entrypoint \
"
SRC_URI[agent.sha256sum] = "e334a92128d09b98d98c2a670ff970a8d3ca255f32fdc14679acb0ad6f2d30ca"
S = "${UNPACKDIR}"

inherit allarch

RDEPENDS:${PN} = "temurin-jre-headless"

do_install() {
    install -d ${D}${datadir}/jenkins ${D}${bindir}
    install -m 0644 ${UNPACKDIR}/remoting-${REMOTING_VERSION}.jar ${D}${datadir}/jenkins/agent.jar
    sed -e 's|@BINDIR@|${bindir}|g' -e 's|@DATADIR@|${datadir}|g' \
        ${UNPACKDIR}/jenkins-agent-entrypoint > ${D}${bindir}/jenkins-agent
    chmod 0755 ${D}${bindir}/jenkins-agent
}

FILES:${PN} += "${datadir}/jenkins"
