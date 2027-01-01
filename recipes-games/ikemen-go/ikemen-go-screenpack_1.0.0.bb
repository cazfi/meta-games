SUMMARY = "Default screenpack, characters and stages for Ikemen GO"
DESCRIPTION = "Kung Fu Man, its stages and the M.U.G.E.N fonts come from Elecbyte, for non-commercial use only."
HOMEPAGE = "https://github.com/ikemen-engine/Ikemen-GO-Screenpack"
SECTION = "games"
LICENSE = "CC-BY-3.0 AND CC-BY-NC-3.0"
LIC_FILES_CHKSUM = "file://LICENCE.txt;md5=6981437796273339295e62d46c02a95e"

SRC_URI = "git://github.com/ikemen-engine/Ikemen-GO-Screenpack.git;protocol=https;branch=master"
# The state at the release of Ikemen GO 1.0.0, there are no tags
SRCREV = "11d6ea7223fc15209664730503412841045f7939"

inherit allarch
do_configure[noexec] = True
do_compile[noexec] = True

do_install() {
    install -d ${D}${datadir}/ikemen-go
    for d in chars data font sound stages video; do
        cp -R --no-dereference --preserve=mode,links ${S}/$d ${D}${datadir}/ikemen-go/
    done
}

FILES:${PN} += "${datadir}/ikemen-go"
