#!/usr/bin/env bash
# Compile and start the package demo (works with every JDK 17+).
set -euo pipefail
cd "$(dirname "$0")"
out="$(mktemp -d)"
javac -d "$out" $(find mediathek -name '*.java')
java -cp "$out" mediathek.app.Main
