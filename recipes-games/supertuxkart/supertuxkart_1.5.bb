SUMMARY = "Kart racing game with Tux and his friends"
DESCRIPTION = "SuperTuxKart is a kart racing game featuring Tux and his friends"
HOMEPAGE = "https://supertuxkart.net"
SECTION = "games"
LICENSE = "GPL-2.0-only AND GPL-3.0-or-later AND CC-BY-3.0 AND CC-BY-SA-3.0 AND CC-BY-SA-4.0 AND LicenseRef-PD"
LIC_FILES_CHKSUM = "file://COPYING;md5=bcfdeb69518cfe348a07845ebba5c295"

DEPENDS = " \
    curl \
    freetype \
    harfbuzz \
    libjpeg-turbo \
    libogg \
    libpng \
    libsdl2 \
    libvorbis \
    mcpp \
    openal-soft \
    openssl \
    shaderc \
    sqlite3 \
    virtual/libgles2 \
    zlib \
"

SRC_URI = " \
    https://github.com/supertuxkart/stk-code/releases/download/${PV}/SuperTuxKart-${PV}-src.tar.gz \
    file://run-ptest \
"
SRC_URI[sha256sum] = "33cf8841e4ff4082d80b9248014295bbbea61d14683e86dff100e3ab8f7b27cb"
UPSTREAM_CHECK_URI = "https://github.com/supertuxkart/stk-code/releases"
UPSTREAM_CHECK_REGEX = "releases/tag/(?P<pver>\d+(\.\d+)+)$"

S = "${UNPACKDIR}/SuperTuxKart-${PV}-src"

inherit cmake pkgconfig ptest

# Give BSP the chance to override GL
SELECTGL ??= "-DUSE_GLES2=ON"
EXTRA_OECMAKE = "${SELECTGL} -DBUILD_RECORDER=OFF -DUSE_WIIUSE=OFF"

FILES:${PN} += "${datadir}/icons ${datadir}/metainfo"
