SUMMARY = "Drawing program for young children"
DESCRIPTION = "Drawing program for children from the age of 3, with a simple \
interface, sound effects and a cartoon mascot. Used with the mouse only."
HOMEPAGE = "https://tuxpaint.org/"
SECTION = "games"
LICENSE = "GPL-2.0-or-later"
LIC_FILES_CHKSUM = "file://docs/COPYING.txt;md5=45224a3425afca2a32abbc76992af46f"

DEPENDS = "\
    cairo fribidi gperf-native imagemagick-native libimagequant libpaper libpng librsvg \
    libsdl2 libsdl2-gfx libsdl2-image libsdl2-mixer libsdl2-pango libsdl2-ttf \
    libxml2 pango virtual/libintl \
"

SRC_URI = "\
    ${SOURCEFORGE_MIRROR}/tuxpaint/tuxpaint-${PV}.tar.gz \
    file://0001-Make-short_lang_prefix-non-const.patch \
    file://run-ptest \
"
SRC_URI[sha256sum] = "c1c18af91be77e94fdaab2c928204c4c39ba39ac5da2f441aaf2ecab6d8bd0ad"

UPSTREAM_CHECK_URI = "https://sourceforge.net/projects/tuxpaint/files/tuxpaint/"
UPSTREAM_CHECK_REGEX = "tuxpaint/(?P<pver>\d+(\.\d+)+)/"

inherit gettext gtk-icon-cache mime-xdg pkgconfig ptest

# The plugins are not compiled with OPTFLAGS. The Makefile needs bash: mkdir .../{16x16,22x22}
EXTRA_OEMAKE = "\
    CC='${CC} ${DEBUG_PREFIX_MAP}' \
    GPERF='${STAGING_BINDIR_NATIVE}/gperf' \
    LDFLAGS='${LDFLAGS}' \
    LIBDIRSUFFIX='${@d.getVar('baselib')[3:]}' \
    OPTFLAGS='${CFLAGS} -ffast-math' \
    PACKAGE_ONLY=yes \
    PREFIX='${prefix}' \
    SHELL=bash \
"

# imagemagick-native has the names magick.im7 and so on, the Makefile calls the plain ones
do_compile:prepend() {
    install -d ${WORKDIR}/imagemagick
    for tool in composite convert magick; do
        ln -sf ${STAGING_BINDIR_NATIVE}/magick.im7 ${WORKDIR}/imagemagick/$tool
    done
    export PATH="${WORKDIR}/imagemagick:$PATH"
}

do_install() {
    export PATH="${WORKDIR}/imagemagick:$PATH"
    oe_runmake install PKG_ROOT=${D}
    # Printing and importing need programs that are not there
    rm -rf ${D}${docdir}/tuxpaint-${PV}
    # The Makefile copies files with their owner
    chown -R root:root ${D}
}

PACKAGES =+ "${PN}-bash-completion ${PN}-import ${PN}-plugin-dev"
FILES:${PN} += "${datadir}/metainfo"
FILES:${PN}-bash-completion += "${sysconfdir}/bash_completion.d"
FILES:${PN}-import += "${bindir}/tuxpaint-import"
FILES:${PN}-plugin-dev += "${bindir}/tp-magic-config ${includedir} ${mandir}/man1/tp-magic-config*"
RDEPENDS:${PN}-import = "bash"
CONFFILES:${PN} = "${sysconfdir}/tuxpaint/tuxpaint.conf"

# Xvfb is only there with PACKAGECONFIG:append:pn-xserver-xorg = " xvfb"
RDEPENDS:${PN}-ptest += "coreutils xserver-xorg-xvfb"
