SUMMARY = "Fighting game engine, compatible with M.U.G.E.N content"
DESCRIPTION = "Runs fights with characters and stages made for M.U.G.E.N. Opens OpenGL through EGL, so it does not need X11."
HOMEPAGE = "https://github.com/ikemen-engine/Ikemen-GO"
SECTION = "games"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://src/${GO_IMPORT}/LICENCE.txt;md5=ab87d9cc681e5a4774a039f1d65ec62b"
require ${BPN}-licenses.inc

DEPENDS += "ffmpeg libsdl2 libxmp virtual/egl"

SRC_URI = " \
    git://github.com/ikemen-engine/Ikemen-GO.git;protocol=https;nobranch=1;tag=v${PV};destsuffix=${GO_SRCURI_DESTSUFFIX} \
    file://ikemen-go.sh \
    file://0001-Write-messages-to-stderr-instead-of-a-GTK-dialog.patch;patchdir=src/${GO_IMPORT} \
    file://run-ptest \
"
SRCREV = "81c6da71d689625e20db79586815b695da00dd6d"
require ${BPN}-go-mods.inc

GO_IMPORT = "github.com/ikemen-engine/Ikemen-GO"
GO_INSTALL = "${GO_IMPORT}/src"
GO_LINKSHARED = ""
GO_EXTRA_LDFLAGS = "-X main.Version=v${PV}"
# The engine keeps its rollback state in arenas
export GOEXPERIMENT = "arenas"
# OpenGL without GLX
export GOFLAGS = "-tags=egl"

inherit go-mod go-mod-update-modules pkgconfig features_check ptest
REQUIRED_DISTRO_FEATURES = "opengl"

do_install() {
    install -D -m 0755 ${B}/${GO_BUILD_BINDIR}/src ${D}${libexecdir}/ikemen-go/Ikemen_GO
    install -D -m 0755 ${UNPACKDIR}/ikemen-go.sh ${D}${bindir}/ikemen-go
    install -d ${D}${datadir}/ikemen-go
    cp -R --no-dereference --preserve=mode,links ${S}/src/${GO_IMPORT}/data ${S}/src/${GO_IMPORT}/font \
        ${S}/src/${GO_IMPORT}/external ${D}${datadir}/ikemen-go/
}

# SDL loads libudev at run time, and the game stops if that fails
RDEPENDS:${PN} += "ikemen-go-screenpack libudev"
# Xvfb is only there with PACKAGECONFIG:append:pn-xserver-xorg = " xvfb"
RDEPENDS:${PN}-ptest += "coreutils xkbcomp xkeyboard-config xserver-xorg-xvfb"
