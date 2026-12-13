# Use meta-python's dotenv package to avoid duplicate files in the image
RDEPENDS:${PN}:remove = "python3-dotenv"
RDEPENDS:${PN}:append = " python3-python-dotenv"
