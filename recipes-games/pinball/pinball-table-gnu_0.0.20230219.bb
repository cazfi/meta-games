SUMMARY = "GNU table for Emilia Pinball"
DESCRIPTION = "Another table for the pinball simulator, choose it in the menu with Load Table."
HOMEPAGE = "https://github.com/rzr/pinball-table-gnu"
SECTION = "games"
LICENSE = "GPL-2.0-or-later AND GPL-3.0-or-later AND LAL-1.3 AND CC-BY-SA-3.0"
LIC_FILES_CHKSUM = " \
    file://COPYING;md5=b234ee4d69f5fce4486a80fdaf4a4263 \
    file://debian/copyright;md5=7d2f80a6e11a2648d4657afdb89d05a8 \
"

DEPENDS = "libsdl2 pinball"

SRC_URI = "git://github.com/rzr/pinball-table-gnu.git;protocol=https;branch=master"
SRCREV = "910dccd916d42588318a2ad51366945c7cb12a0e"

inherit autotools-brokensep features_check pkgconfig

REQUIRED_DISTRO_FEATURES = "opengl"

EXTRA_OECONF = "--with-highscore-prefix=${localstatedir}/games/pinball"
# It asks pinball-config for the flags, a program for the target
EXTRA_OEMAKE = "'AM_CPPFLAGS=-I${STAGING_INCDIR}/pinball'"

# As in the bootstrap script: the autotools insist on these files and folders
do_configure:prepend() {
    mkdir -p ${S}/libltdl/config ${S}/libltdl/m4
    touch ${S}/NEWS ${S}/ChangeLog
}

# The table is a module, and the program opens it by its .la name
REMOVE_LIBTOOL_LA = False
FILES:${PN} += "${datadir}/pinball ${libdir}/pinball/*.la ${libdir}/pinball/*.so* ${localstatedir}/games"
FILES_SOLIBSDEV = ""
INSANE_SKIP:${PN} = "dev-so"
RDEPENDS:${PN} += "pinball"
