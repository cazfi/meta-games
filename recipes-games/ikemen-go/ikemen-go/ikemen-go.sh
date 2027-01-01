#!/bin/sh
# The engine reads its data from the current directory and writes saves there:
# give it a writable directory, with links to the installed data.
set -e
dir="${XDG_DATA_HOME:-$HOME/.local/share}/ikemen-go"
mkdir -p "$dir/save"
cd "$dir"
[ -e save/config.ini ] || [ ! -e /etc/ikemen-go.ini ] || cp /etc/ikemen-go.ini save/config.ini
for d in chars data external font sound stages video; do
    [ -e "$d" ] || [ ! -e "/usr/share/ikemen-go/$d" ] || ln -sfn "/usr/share/ikemen-go/$d" "$d"
done
exec /usr/libexec/ikemen-go/Ikemen_GO "$@"
