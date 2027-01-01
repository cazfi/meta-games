SUMMARY = "Emilia Pinball, a pinball simulator with two tables"
DESCRIPTION = "Pinball game in 3D with the tables Tux and Professor. Further tables come as packages of their own."
HOMEPAGE = "https://pinball.sourceforge.net/"
SECTION = "games"
LICENSE = "CC0-1.0 AND GPL-2.0-only"
LIC_FILES_CHKSUM = " \
    file://COPYING;md5=94d55d512a9ba36caa9b7df079bae19f \
    file://debian/copyright;md5=2c6e2ecff530cea5fbe7b5ff4e50e215 \
"

DEPENDS = "libsdl2 libsdl2-image libsdl2-mixer libtool virtual/libgles1"

SRC_URI = " \
    git://github.com/adoptware/pinball.git;protocol=https;nobranch=1 \
    file://run-ptest \
"
SRCREV = "7f6887d8912340c0eee7f96b4c4bb84c8d889246"

inherit autotools-brokensep features_check pkgconfig ptest

REQUIRED_DISTRO_FEATURES = "opengl"

EXTRA_OECONF = "--enable-gles --with-highscore-prefix=${localstatedir}/games/pinball"

# The tables are modules, and the program opens them by their .la name
REMOVE_LIBTOOL_LA = False
FILES:${PN}-dev:remove = "${libdir}/${BPN}/*.la"
FILES:${PN} += "${libdir}/pinball/*.la ${libdir}/pinball/*.so* ${localstatedir}/games"
FILES_SOLIBSDEV = ""
INSANE_SKIP:${PN} = "dev-so"
# Xvfb is only there with PACKAGECONFIG:append:pn-xserver-xorg = " xvfb"
RDEPENDS:${PN}-ptest += "coreutils xkbcomp xkeyboard-config xserver-xorg-xvfb"
