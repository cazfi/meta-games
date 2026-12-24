SUMMARY = "Rendering of internationalized text for SDL2"
DESCRIPTION = "Library to draw internationalized and tagged text in SDL2 with Pango."
HOMEPAGE = "https://github.com/markuskimius/SDL2_Pango"
SECTION = "libs"
LICENSE = "LGPL-2.1-or-later"
LIC_FILES_CHKSUM = "file://COPYING;md5=7fbc338309ac38fefcd64b04bb903e34"

DEPENDS = "pango virtual/libsdl2"

SRC_URI = "\
    git://github.com/markuskimius/SDL2_Pango.git;protocol=https;nobranch=1;tag=v${PV} \
    file://run-ptest \
    file://pango-test.c \
"
SRCREV = "3afd884fddf8d81dbe2c140135deea0c79de31c1"

inherit autotools pkgconfig ptest

do_compile_ptest() {
    cp ${UNPACKDIR}/pango-test.c .
    ${CC} ${CFLAGS} ${LDFLAGS} -I${S}/src -o pango-test pango-test.c \
        $(pkg-config --cflags --libs sdl2 pangoft2) -L${B}/src/.libs -lSDL2_Pango
}

do_install_ptest() {
    install -m 0755 ${B}/pango-test ${D}${PTEST_PATH}/
}

RDEPENDS:${PN}-ptest += "liberation-fonts"
