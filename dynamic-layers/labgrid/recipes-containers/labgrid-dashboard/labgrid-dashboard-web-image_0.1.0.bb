SUMMARY = "Labgrid dashboard web container"
LICENSE = "MIT"

inherit image image-oci

IMAGE_FSTYPES = "container oci"
IMAGE_CONTAINER_NO_DUMMY = "1"
IMAGE_FEATURES = ""
IMAGE_LINGUAS = ""
NO_RECOMMENDATIONS = "1"
IMAGE_INSTALL = "base-files base-passwd netbase busybox nginx labgrid-dashboard-web"

OCI_IMAGE_TAG = "${PV}"
OCI_IMAGE_ENTRYPOINT = "/usr/sbin/nginx"
OCI_IMAGE_CMD = "-e stderr -c /etc/labgrid-dashboard-web/nginx.conf -g 'daemon off;'"

ROOTFS_POSTPROCESS_COMMAND += "labgrid_web_directories; "
do_rootfs[vardeps] += "labgrid_web_directories"
labgrid_web_directories() {
    install -d -m 0755 ${IMAGE_ROOTFS}/run/nginx ${IMAGE_ROOTFS}/var/volatile/log/nginx
    install -d -m 1777 ${IMAGE_ROOTFS}/var/volatile/tmp
}
