#!/usr/bin/env bash
# Opens the built page, docs/index.html, in a headless Chrome and counts its cards.
#   npm run page && bash cards/check-page.sh        CHROME=/path/to/chrome when it isn't on the PATH
set -euo pipefail
cd "$(dirname "$0")/.."

html=$("${CHROME:-google-chrome}" --headless --disable-gpu --allow-file-access-from-files \
  --virtual-time-budget=10000 --dump-dom "file://$PWD/docs/index.html" 2>/dev/null)
drawn=$(grep -o '<article' <<<"$html" | wc -l | tr -d ' ')
wanted=$(grep -o ':card/id "' cards/src/space_ui_cards/cards.cljs | wc -l | tr -d ' ')

echo "$drawn of $wanted cards drawn"
[ "$wanted" -gt 0 ] && [ "$drawn" -eq "$wanted" ]
