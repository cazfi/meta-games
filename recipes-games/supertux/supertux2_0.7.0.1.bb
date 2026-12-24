SUMMARY = "Classic 2D jump'n run sidescroller game"
DESCRIPTION = "Jump and run through the Arctic with Tux, in a style similar to the \
original Super Mario games. The on-screen buttons can be used with a touchscreen \
or a mouse."
HOMEPAGE = "https://www.supertux.org/"
SECTION = "games"
LICENSE = "GPL-3.0-only"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=d32239bcb673463ab874e80d47fae504"

DEPENDS = "\
    fmt freetype glew glm libogg libpng libsdl2 libsdl2-image libsdl2-ttf \
    libvorbis openal-soft physfs virtual/libgl zlib \
"

SRC_URI = "\
    https://github.com/SuperTux/supertux/releases/download/v${PV}/SuperTux-v${PV}-Source.tar.gz \
    file://0001-Add-option-mobile-controls-to-play-with-the-mouse-on.patch \
    file://0002-Include-curl.h-only-when-networking-is-enabled.patch \
    file://run-ptest \
"
SRC_URI[sha256sum] = "c3a3813bc57b8267960e4fcc33afe5f5cb468abe2a288fe58da4f288d0d7442c"

UPSTREAM_CHECK_URI = "https://github.com/SuperTux/supertux/releases"

S = "${UNPACKDIR}/SuperTux-v${PV}-Source"

inherit cmake gtk-icon-cache pkgconfig ptest

PACKAGECONFIG ??= "network"
# Add-ons from the internet. The game asks for it at the first start
PACKAGECONFIG[network] = "-DENABLE_NETWORKING=ON,-DENABLE_NETWORKING=OFF,curl"

# The SDL2_ttf that comes with the source is only better for Arabic
EXTRA_OECMAKE = "\
    -DBUILD_TESTING=${@'ON' if d.getBool('PTEST_ENABLED') else 'OFF'} \
    -DCMAKE_BUILD_TYPE=Release \
    -DINSTALL_SUBDIR_BIN=bin \
    -DUSE_STATIC_SIMPLESQUIRREL=ON \
    -DUSE_SYSTEM_SDL2_TTF=ON \
"

# The game looks for its data in the source first
do_configure:append() {
    sed -i -e 's:"${S}/data":"${datadir}/games/supertux2":' \
        -e 's:"${B}/data":"${datadir}/games/supertux2":' ${B}/config.h
}

do_compile_ptest() {
    cmake --build ${B} --target MD5Test AATriangleTest CollisionTest
}

do_install_ptest() {
    for t in MD5Test AATriangleTest CollisionTest; do
        install -m 0755 "$(find ${B} -name $t -type f)" ${D}${PTEST_PATH}/
    done
}

FILES:${PN} += "${datadir}/games/supertux2 ${datadir}/metainfo"
# Xvfb is only there with PACKAGECONFIG:append:pn-xserver-xorg = " xvfb"
RDEPENDS:${PN}-ptest += "coreutils xserver-xorg-xvfb"
