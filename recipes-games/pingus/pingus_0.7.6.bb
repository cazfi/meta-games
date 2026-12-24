SUMMARY = "Free Lemmings clone with penguins"
DESCRIPTION = "Puzzle game: guide a horde of penguins through levels by giving \
them jobs such as digging, building bridges and climbing. Played with the mouse."
HOMEPAGE = "https://pingus.gitlab.io/"
SECTION = "games"
LICENSE = "GPL-3.0-or-later"
LIC_FILES_CHKSUM = "file://COPYING;md5=d32239bcb673463ab874e80d47fae504"

DEPENDS = "boost libpng libsdl libsdl-image libsdl-mixer virtual/libiconv"

SRC_URI = "\
    git://github.com/Pingus/pingus.git;protocol=https;nobranch=1;tag=v${PV} \
    file://0001-Add-missing-header-for-std-function-and-std-bind.patch \
    file://0002-Fix-build-with-boost-1.69.0.patch \
    file://0003-SConscript-Fix-for-python3.patch \
    file://0004-Add-missing-headers-for-uint8_t-and-raise_exception.patch \
    file://version.patch \
    file://sdl_pkgconfig.patch \
    file://pingus.desktop \
    file://pingus.in \
    file://pingus.png \
    file://run-ptest \
"
SRCREV = "a147274b76509ae543db2286a8710afe2d426666"

inherit pkgconfig ptest scons

# SConscript takes a flags variable as one single argument, a command it splits
EXTRA_OESCONS = "\
    CC='${CC} ${CFLAGS}' \
    CXX='${CXX} ${CXXFLAGS}' \
    CXXFLAGS='' \
    LINKFLAGS='${LDFLAGS}' \
    with_opengl=False \
"
CLEANBROKEN = True

do_install() {
    install -Dm 0755 ${S}/build/pingus ${D}${bindir}/pingus.bin
    install -m 0755 ${UNPACKDIR}/pingus.in ${D}${bindir}/pingus
    sed -i -e 's:@BINDIR@:${bindir}:' -e 's:@DATADIR@:${datadir}:' ${D}${bindir}/pingus
    install -d ${D}${datadir}/pingus
    cp -R --no-dereference --preserve=mode,links ${S}/data/. ${D}${datadir}/pingus/
    rm -f ${D}${datadir}/pingus/po/*.sh ${D}${datadir}/pingus/po/*.guile ${D}${datadir}/pingus/po/*.pot
    install -Dm 0644 ${S}/doc/man/pingus.6 ${D}${mandir}/man6/pingus.6
    install -Dm 0644 ${UNPACKDIR}/pingus.desktop ${D}${datadir}/applications/pingus.desktop
    install -Dm 0644 ${UNPACKDIR}/pingus.png ${D}${datadir}/pixmaps/pingus.png
}

# libsdl-mixer loads it for the music (tracker modules)
RDEPENDS:${PN} += "libmikmod"
# Xvfb is only there with PACKAGECONFIG:append:pn-xserver-xorg = " xvfb"
RDEPENDS:${PN}-ptest += "coreutils xserver-xorg-xvfb"
