SUMMARY = "Jenkins agent container with labgrid"
LICENSE = "MIT"

inherit image image-oci extrausers

IMAGE_FSTYPES = "container oci"
IMAGE_CONTAINER_NO_DUMMY = "1"
IMAGE_FEATURES = ""
IMAGE_LINGUAS = ""
NO_RECOMMENDATIONS = "1"
IMAGE_INSTALL = " \
    base-files base-passwd netbase busybox bash ca-certificates \
    git openssh-ssh rsync inetutils-telnet python3-modules python3-labgrid jenkins-remoting \
"

OCI_IMAGE_TAG = "${PV}"
OCI_IMAGE_ENTRYPOINT = "/usr/bin/jenkins-agent"
OCI_IMAGE_CMD = ""
OCI_IMAGE_WORKINGDIR = "/home/jenkins/agent"
OCI_IMAGE_RUNTIME_UID = "1001:1001"
OCI_IMAGE_ENV_VARS = "HOME=/home/jenkins PATH=/usr/local/bin:/usr/bin:/bin"

EXTRA_USERS_PARAMS = "useradd -u 1001 -U -M -d /home/jenkins -s /bin/bash jenkins;"
ROOTFS_POSTPROCESS_COMMAND += "jenkins_agent_directories; "
do_rootfs[vardeps] += "jenkins_agent_directories"
jenkins_agent_directories() {
    if [ "${TARGET_ARCH}" = "x86_64" ]; then
        ln -s lib ${IMAGE_ROOTFS}/lib64
    fi
    install -d -m 0755 -o 1001 -g 1001 ${IMAGE_ROOTFS}/home/jenkins
    install -d -m 0700 -o 1001 -g 1001 ${IMAGE_ROOTFS}/home/jenkins/.ssh
    install -d -m 0755 -o 1001 -g 1001 ${IMAGE_ROOTFS}/home/jenkins/agent ${IMAGE_ROOTFS}/home/jenkins/.jenkins
    install -d -m 0755 ${IMAGE_ROOTFS}/var/volatile/log
    install -d -m 1777 ${IMAGE_ROOTFS}/var/volatile/tmp
}
