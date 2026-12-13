SUMMARY = "Labgrid dashboard API"
require labgrid-dashboard-source.inc

inherit allarch python3-dir

RDEPENDS:${PN} = " \
    python3-modules python3-fastapi python3-uvicorn python3-grpcio \
    python3-pydantic python3-pydantic-settings python3-aiosqlite \
    python3-passlib python3-bcrypt python3-authlib python3-httpx \
    python3-itsdangerous python3-labgrid python3-labgrid-plugins \
    python3-croniter python3-telnetlib3 python3-pyyaml python3-python-kasa \
"

do_install() {
    install -d ${D}${datadir}/labgrid-dashboard/api ${D}${PYTHON_SITEPACKAGES_DIR}
    cp -R --no-preserve=ownership ${S}/coordinator/api/app ${D}${datadir}/labgrid-dashboard/api/
    install -m 0644 ${S}/coordinator/api/board_catalog.yaml ${D}${datadir}/labgrid-dashboard/api/
    install -m 0644 ${S}/coordinator/api/sitecustomize.py ${D}${PYTHON_SITEPACKAGES_DIR}/
}

FILES:${PN} += "${datadir}/labgrid-dashboard ${PYTHON_SITEPACKAGES_DIR}"
