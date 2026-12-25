SUMMARY = "SDL2 graphics drawing primitives and other support functions"
DESCRIPTION = "Extends SDL2 with anti-aliased drawing primitives, rotozoom, \
frame rate control and image filters."
HOMEPAGE = "https://www.ferzkopp.net/wordpress/2016/01/02/sdl_gfx-sdl2_gfx/"
SECTION = "libs"
LICENSE = "Zlib"
LIC_FILES_CHKSUM = "file://COPYING;md5=e04e1feb331457e9da15e0c88d0e8097"

DEPENDS = "virtual/libsdl2"

SRC_URI = "\
    http://www.ferzkopp.net/Software/SDL2_gfx/SDL2_gfx-${PV}.tar.gz \
    file://acinclude2m4.patch \
    file://run-ptest \
    file://gfx-test.c \
"
SRC_URI[sha256sum] = "63e0e01addedc9df2f85b93a248f06e8a04affa014a835c2ea34bfe34e576262"

S = "${UNPACKDIR}/SDL2_gfx-${PV}"

inherit autotools pkgconfig ptest

# The MMX code is inline assembly for x86 only
EXTRA_OECONF = "--disable-mmx"
EXTRA_OECONF:x86 = "--enable-mmx"
EXTRA_OECONF:x86-64 = "--enable-mmx"

do_compile_ptest() {
    cp ${UNPACKDIR}/gfx-test.c .
    ${CC} ${CFLAGS} ${LDFLAGS} -I${S} -o gfx-test gfx-test.c \
        $(pkg-config --cflags --libs sdl2) -L${B}/.libs -lSDL2_gfx -lm
}

do_install_ptest() {
    install -m 0755 ${B}/gfx-test ${D}${PTEST_PATH}/
}
