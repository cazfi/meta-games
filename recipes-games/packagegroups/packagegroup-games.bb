# Copyright (C) 2021 Philippe Coval <https://purl.org/rzr/>
SUMMARY = "Games collection"
DESCRIPTION = "Package group bringing games together"

inherit packagegroup

PACKAGES = "packagegroup-games"

ALLOW_EMPTY:${PN} = "1"

RDEPENDS:${PN} += "\
astromenace \
atanks \
chromium-bsu \
commander-genius \
etr \
freeciv \
gnome-games \
ltris2 \
maelstrom \
packagegroup-games-pinball \
pingus \
scummvm \
supertux2 \
supertuxkart \
tuxpaint \
wesnoth \
"

