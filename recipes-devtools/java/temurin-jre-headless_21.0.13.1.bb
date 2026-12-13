SUMMARY = "Eclipse Temurin Java 21 headless runtime"
HOMEPAGE = "https://adoptium.net/"
LICENSE = "GPL-2.0-with-classpath-exception"
LIC_FILES_CHKSUM = "file://legal/java.base/LICENSE;md5=3e0b59f8fac05c3c03d4a26bbda13f8f"

JRE_ARCH:x86-64 = "x64"
JRE_ARCH:aarch64 = "aarch64"
SRC_URI = "https://github.com/adoptium/temurin21-binaries/releases/download/jdk-${PV}%2B2/OpenJDK21U-jre_${JRE_ARCH}_linux_hotspot_${PV}_2.tar.gz"
SRC_URI[sha256sum] = "${JRE_SHA256}"
JRE_SHA256:x86-64 = "18f44fab9065217f3ba61d0eef8a7b5f3c3713aa7293001b0d4ac10ede3850f0"
JRE_SHA256:aarch64 = "52bc58323d9266538a6361a3cf8365fc1186dd9510d7f33f623681c4aabb7e72"

S = "${UNPACKDIR}/jdk-${PV}+2-jre"
COMPATIBLE_HOST = "(x86_64|aarch64).*-linux$"

inherit bin_package

INHIBIT_PACKAGE_STRIP = "1"
INHIBIT_PACKAGE_DEBUG_SPLIT = "1"
INSANE_SKIP:${PN} += "already-stripped ldflags"

do_install() {
    install -d ${D}/opt/java ${D}${bindir}
    cp -R --no-preserve=ownership ${S}/. ${D}/opt/java/
    rm ${D}/opt/java/lib/libawt_xawt.so ${D}/opt/java/lib/libjawt.so \
        ${D}/opt/java/lib/libjsound.so ${D}/opt/java/lib/libsplashscreen.so
    ln -s /opt/java/bin/java ${D}${bindir}/java
}
