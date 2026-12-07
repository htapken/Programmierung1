#!/usr/bin/env bash
# Startet jedes Download-Beispiel (Folien) und jede Aufgaben-Vorlage einmal mit dem Source-Launcher.
# Ab Java 25 laufen die Programme ohne Zusatzoptionen; ältere JDKs brauchen --enable-preview für Instanz-main.
# Mit --loesungen werden zusätzlich die Musterlösungen geprüft (nur im privaten Repo).
set -euo pipefail
cd "$(dirname "$0")/.."
major=$(java -version 2>&1 | sed -n 's/.*version "\([0-9]*\).*/\1/p' | head -1)
flags=""
if [ "${major:-0}" -lt 25 ]; then flags="--enable-preview --source ${major}"; fi
dirs=(vorlesung/downloads/code)
[ "${1:-}" = "--loesungen" ] && dirs+=(loesungen)
fail=0
while IFS= read -r f; do
  if grep -q "void main" "$f"; then
    echo "== $f"
    if ! java $flags "$f" >/dev/null 2>/tmp/err.txt; then echo "FEHLER in $f"; sed 's/^/   /' /tmp/err.txt; fail=1; fi
  fi
done < <(find "${dirs[@]}" -name '*.java' -not -path '*/pkgdemo/*' | sort)
# Mehrdatei-Beispiele (Pakete): jedes run.sh ausführen
while IFS= read -r r; do
  echo "== $r"
  if ! bash "$r" >/dev/null 2>/tmp/err.txt; then echo "FEHLER in $r"; sed 's/^/   /' /tmp/err.txt; fail=1; fi
done < <(find vorlesung/downloads/code -name run.sh | sort)
exit $fail
