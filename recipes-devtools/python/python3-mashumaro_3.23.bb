SUMMARY = "Python data class serialization"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=e7bdee652937974f23d94be386c358bd"

inherit pypi python_setuptools_build_meta

SRC_URI[sha256sum] = "ed69d5bc548c76efbb5286cc0e541a6b8796e621385f986e25b750364011abf5"
RDEPENDS:${PN} = "python3-datetime python3-json python3-typing-extensions"
