SUMMARY = "Engine for the Commander Keen games"
DESCRIPTION = "Needs the game files. It can download the free episodes itself."
HOMEPAGE = "https://clonekeenplus.sourceforge.io"
SECTION = "games"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://COPYRIGHT;md5=78fb56eca6b9e1de6898abd31b899dfe \
                    file://LICENSE;md5=c87f389f533333be4c28afd1527303ec"

DEPENDS = "curl libsdl2 libsdl2-image libsdl2-mixer libsdl2-ttf xxd-native zlib"

SRC_URI = " \
    git://gitlab.com/Dringgstein/Commander-Genius.git;protocol=https;nobranch=1;tag=v${PV} \
    file://run-ptest \
"
SRCREV = "fb66a50d7b1fb3d2305f4fc727eaff27edb9f87b"

inherit cmake pkgconfig ptest

# Draws with SDL's own renderer, the OpenGL code is for desktop OpenGL only
EXTRA_OECMAKE = " \
    -DUSE_OPENGL=OFF \
    -DUSE_VIRTUALPAD=OFF \
    -DSHAREDIR=${datadir} \
    -DAPPDIR=${bindir} \
"

FILES:${PN} += "${datadir}/games ${datadir}/icons ${datadir}/metainfo"
# Xvfb is only there with PACKAGECONFIG:append:pn-xserver-xorg = " xvfb"
RDEPENDS:${PN}-ptest += "coreutils xkbcomp xkeyboard-config xserver-xorg-xvfb"
RRECOMMENDS:${PN} += "ca-certificates"
