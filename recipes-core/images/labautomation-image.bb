SUMMARY = "base image for lab automation"
DESCRIPTION = "Base for adding lab automation tools and services"
LICENSE = "MIT"

inherit core-image

# Leave room for the dashboard's container builds in QEMU
QB_MEM:qemuall = "-m 4096"
IMAGE_ROOTFS_EXTRA_SPACE:qemuall = "8388608"

IMAGE_INSTALL:append = " \
    packagegroup-labautomation \
"
