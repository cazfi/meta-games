SUMMARY = "Palette quantization library"
DESCRIPTION = "Converts RGBA images to 8-bit palette images with alpha channel, as \
used by pngquant."
HOMEPAGE = "https://pngquant.org/lib/"
SECTION = "libs"
LICENSE = "GPL-3.0-or-later AND HPND"
LIC_FILES_CHKSUM = "file://COPYRIGHT;md5=3c4bd6b72be71b24a488252ff247cbbc"

# Upstream has no Cargo.lock. For an upgrade, run "cargo generate-lockfile" in the source,
# copy the file here, then run "bitbake -c update_crates libimagequant".
SRC_URI = "\
    git://github.com/ImageOptim/libimagequant.git;protocol=https;branch=main;tag=${PV} \
    file://Cargo.lock;subdir=${BP} \
    file://ptest-main.c \
    file://run-ptest \
"
SRCREV = "24e2956a37cd7ad1f4b81c0e20318e3239eb71dc"

require ${BPN}-crates.inc

inherit cargo_c cargo-update-recipe-crates ptest

CARGO_SRC_DIR = "imagequant-sys"

do_compile_ptest() {
    cp ${UNPACKDIR}/ptest-main.c ${B}/
    ${CC} ${CFLAGS} ${LDFLAGS} -I${S}/imagequant-sys -o ${B}/c_test \
        ptest-main.c ${S}/imagequant-sys/c_test/test.c \
        ${B}/target/${CARGO_TARGET_SUBDIR}/libimagequant.so
}

do_install_ptest() {
    install -m 0755 ${B}/c_test ${D}${PTEST_PATH}/
}
