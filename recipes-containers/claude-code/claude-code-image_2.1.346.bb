SUMMARY = "Claude Code container image"
LICENSE = "MIT"

inherit image image-oci extrausers

IMAGE_FSTYPES = "container oci"
IMAGE_CONTAINER_NO_DUMMY = "1"
IMAGE_FEATURES = ""
IMAGE_LINGUAS = ""
NO_RECOMMENDATIONS = "1"
IMAGE_INSTALL = " \
    base-files base-passwd netbase busybox bash ca-certificates \
    coreutils findutils curl git openssh-ssh python3-core python3-modules \
    jq ripgrep procps bubblewrap socat claude-code-bin \
"

OCI_IMAGE_TAG = "${PV}"
OCI_IMAGE_ENTRYPOINT = "/usr/bin/claude"
OCI_IMAGE_CMD = ""
OCI_IMAGE_WORKINGDIR = "/workspace"
OCI_IMAGE_RUNTIME_UID = "1000:1000"
OCI_IMAGE_ENV_VARS = "HOME=/home/node PATH=/usr/local/bin:/usr/bin:/bin DISABLE_AUTOUPDATER=1"

EXTRA_USERS_PARAMS = "useradd -u 1000 -U -M -d /home/node -s /bin/bash node;"
ROOTFS_POSTPROCESS_COMMAND += "claude_code_directories; "
do_rootfs[vardeps] += "claude_code_directories"
claude_code_directories() {
    if [ "${TARGET_ARCH}" = "x86_64" ]; then
        ln -s lib ${IMAGE_ROOTFS}/lib64
    fi
    install -d -m 0700 -o 1000 -g 1000 ${IMAGE_ROOTFS}/home/node
    install -d -m 0755 ${IMAGE_ROOTFS}/workspace ${IMAGE_ROOTFS}/var/volatile/log
    install -d -m 1777 ${IMAGE_ROOTFS}/var/volatile/tmp
}
