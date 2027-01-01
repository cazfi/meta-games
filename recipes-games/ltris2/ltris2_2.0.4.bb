SUMMARY = "Falling blocks game"
DESCRIPTION = "Tetris clone with several themes and game modes, by LGames."
HOMEPAGE = "https://lgames.sourceforge.io/LTris2/"
SECTION = "games"
LICENSE = "GPL-3.0-or-later AND OFL-1.1"
LIC_FILES_CHKSUM = "file://COPYING;md5=1ebbd3e34237af26da5dc08a4e440464"

DEPENDS = "libsdl2 libsdl2-image libsdl2-mixer libsdl2-ttf"

SRC_URI = " \
    ${SOURCEFORGE_MIRROR}/lgames/ltris/ltris2-${PV}.tar.gz \
    file://run-ptest \
"
SRC_URI[sha256sum] = "482150495f9d87bb139d5af1abec7030383c37fdb3e75a45e9bad67ead798eda"
UPSTREAM_CHECK_URI = "https://sourceforge.net/projects/lgames/rss?path=/ltris"
UPSTREAM_CHECK_REGEX = "ltris2-(?P<pver>\d+(\.\d+)+)\.tar"

# Installs its themes from the current directory
inherit autotools-brokensep gettext pkgconfig ptest

export SDL2_CONFIG = "pkg-config sdl2"

# The global high score file lives directly in localstatedir
EXTRA_OECONF = "--localstatedir=${localstatedir}/lib/games"

do_configure:prepend() {
    # Clashes with -Werror=format-security from OE-Core's security flags
    sed -i 's/ -Wno-format\b//' ${S}/configure.ac
}

do_install:append() {
    # For desktops only
    rm -r ${D}${datadir}/icons ${D}${datadir}/applications
}
# Xvfb is only there with PACKAGECONFIG:append:pn-xserver-xorg = " xvfb"
RDEPENDS:${PN}-ptest += "coreutils xkbcomp xkeyboard-config xserver-xorg-xvfb"
