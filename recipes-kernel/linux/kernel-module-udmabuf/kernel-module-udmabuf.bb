DESCRIPTION = "User space mappable DMA Buffer Driver"

LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = " \
    file://LICENSE;md5=bebf0492502927bef0741aa04d1f35f5 \
"

inherit module
require include/rz-modules-common.inc

COMPATIBLE_MACHINE = "^smarc-rzv2l$"

DEPENDS = "virtual/kernel"
PN = "kernel-module-udmabuf"
PV = "v5.5.0"

SRC_URI = "git://github.com/ikwzm/udmabuf.git;protocol=https;nobranch=1"
SRCREV = "15bcde3cb960321e99983e227aeacc5807888333"

SRC_URI:append = " \
    file://0001-change-makefile.patch \
"

S = "${WORKDIR}/git"

# Build u-dma-buf kernel module without suffix
KERNEL_MODULE_PACKAGE_SUFFIX = ""

do_compile() {
    cd ${S}
    make all
}

do_install () {
    install -d ${D}/lib/modules/${KERNEL_VERSION}/kernel/
    install -m 644 ${S}/u-dma-buf.ko ${D}/lib/modules/${KERNEL_VERSION}/kernel/
}

PACKAGES = " \
    ${PN} \
    ${PN}-dev \
"

FILES:${PN} = " \
    /lib/modules/${KERNEL_VERSION}/kernel/u-dma-buf.ko \
"

#Package name aliases
RPROVIDES:${PN} += "kernel-module-udmabuf"

# Autoload u-dma-buf
KERNEL_MODULE_AUTOLOAD += "u-dma-buf"

INSANE_SKIP:${PN} = "installed-vs-shipped usrmerge"
