SUMMARY = "Labgrid dashboard API container"
LICENSE = "MIT"

inherit image image-oci

IMAGE_FSTYPES = "container oci"
IMAGE_CONTAINER_NO_DUMMY = "1"
IMAGE_FEATURES = ""
IMAGE_LINGUAS = ""
NO_RECOMMENDATIONS = "1"
IMAGE_INSTALL = "base-files base-passwd netbase busybox ca-certificates git openssh-ssh rsync labgrid-dashboard-api"

OCI_IMAGE_TAG = "${PV}"
OCI_IMAGE_ENTRYPOINT = "/usr/bin/uvicorn"
OCI_IMAGE_CMD = "app.main:app --host 127.0.0.1 --port 18000 --root-path /labgrid"
OCI_IMAGE_WORKINGDIR = "/usr/share/labgrid-dashboard/api"
OCI_IMAGE_ENV_VARS = "HOME=/root PATH=/usr/local/bin:/usr/bin:/bin LG_BOARD_CATALOG_PATH=/usr/share/labgrid-dashboard/api/board_catalog.yaml"

ROOTFS_POSTPROCESS_COMMAND += "labgrid_api_directories; "
do_rootfs[vardeps] += "labgrid_api_directories"
labgrid_api_directories() {
    install -d -m 0755 ${IMAGE_ROOTFS}/data ${IMAGE_ROOTFS}/var/volatile/log
    install -d -m 1777 ${IMAGE_ROOTFS}/var/volatile/tmp
}
