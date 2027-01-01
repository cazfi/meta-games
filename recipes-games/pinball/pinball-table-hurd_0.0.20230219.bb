SUMMARY = "HURD table for Emilia Pinball"
DESCRIPTION = "Another table for the pinball simulator, choose it in the menu with Load Table."
HOMEPAGE = "https://github.com/rzr/pinball-table-hurd"
SECTION = "games"
LICENSE = "GPL-2.0-or-later AND LAL-1.3 AND CC-BY-SA-3.0"
LIC_FILES_CHKSUM = " \
    file://COPYING;md5=b234ee4d69f5fce4486a80fdaf4a4263 \
    file://debian/copyright;md5=894ad8c75ec3bbd77c06d637d85dbb63 \
"

DEPENDS = "libsdl2 pinball"

SRC_URI = "git://github.com/rzr/pinball-table-hurd.git;protocol=https;branch=master"
SRCREV = "8d982a90b31d4d0bc658fb1ee307224876a18282"

inherit autotools-brokensep features_check pkgconfig

REQUIRED_DISTRO_FEATURES = "opengl"

EXTRA_OECONF = "--with-highscore-prefix=${localstatedir}/games/pinball"
# It asks pinball-config for the flags, a program for the target
EXTRA_OEMAKE = "'AM_CPPFLAGS=-I${STAGING_INCDIR}/pinball'"

# As in the bootstrap script: the autotools insist on these files and folders
do_configure:prepend() {
    mkdir -p ${S}/libltdl/config ${S}/libltdl/m4
    touch ${S}/AUTHORS ${S}/NEWS ${S}/ChangeLog
}

# The table is a module, and the program opens it by its .la name
REMOVE_LIBTOOL_LA = False
FILES:${PN} += "${datadir}/pinball ${libdir}/pinball/*.la ${libdir}/pinball/*.so* ${localstatedir}/games"
FILES_SOLIBSDEV = ""
INSANE_SKIP:${PN} = "dev-so"
RDEPENDS:${PN} += "pinball"
