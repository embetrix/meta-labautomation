SUMMARY = "Labgrid dashboard web interface"
require labgrid-dashboard-source.inc

SRC_URI += "file://package-lock.json file://web-nginx.conf"

inherit allarch

DEPENDS = "nodejs-native"
B = "${WORKDIR}/build"

python __anonymous() {
    import base64
    import json
    import os
    from urllib.parse import urlparse

    lockfile = os.path.join(d.getVar('THISDIR'), 'files', 'package-lock.json')
    with open(lockfile) as stream:
        packages = json.load(stream)['packages']
    sources = {}
    for location, package in packages.items():
        if not location:
            continue
        url = package['resolved']
        parsed = urlparse(url)
        if parsed.scheme != 'https' or parsed.netloc != 'registry.npmjs.org':
            bb.fatal('Unexpected npm package URL: %s' % url)
        algorithm, digest = package['integrity'].split('-', 1)
        checksum = base64.b64decode(digest, validate=True).hex()
        if algorithm != 'sha512' or len(checksum) != 128:
            bb.fatal('Expected a SHA-512 checksum for %s' % url)
        sources[url] = checksum
    for index, (url, checksum) in enumerate(sorted(sources.items())):
        name = 'npm%d' % index
        d.appendVar('SRC_URI', ' %s;name=%s;downloadfilename=npm-%s.tgz;unpack=0' % (url, name, checksum))
        d.setVarFlag('SRC_URI', name + '.sha512sum', checksum)
}

do_configure[cleandirs] = "${B}"
do_configure() {
    cmp ${UNPACKDIR}/package-lock.json ${S}/coordinator/web/package-lock.json
    for archive in ${UNPACKDIR}/npm-*.tgz; do
        npm --cache ${B}/npm-cache --offline --ignore-scripts --no-audit --no-fund cache add "$archive"
    done
}

do_compile() {
    cd ${S}/coordinator/web
    npm --cache ${B}/npm-cache ci --offline --ignore-scripts --no-audit --no-fund
    npm run build --offline
}

do_install() {
    install -d ${D}${datadir}/nginx/html ${D}${sysconfdir}/labgrid-dashboard-web
    cp -R --no-preserve=ownership ${S}/coordinator/web/dist/. ${D}${datadir}/nginx/html/
    install -m 0644 ${UNPACKDIR}/web-nginx.conf ${D}${sysconfdir}/labgrid-dashboard-web/nginx.conf
}

FILES:${PN} = "${datadir}/nginx/html ${sysconfdir}/labgrid-dashboard-web"
