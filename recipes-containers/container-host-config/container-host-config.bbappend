do_install:append:class-target() {
    # Images are built on the controller, so use overlay storage
    sed -i 's/^driver = "vfs"/driver = "overlay"/' ${D}${sysconfdir}/containers/storage.conf
}
