#!/usr/bin/env bash
# Сборка примера на русском: sample.ru/_site/db.html. Миграции - общие с sample
set -e
cd "$(dirname "$0")"
TOOL=..
"$TOOL/import-struct" --flyway ../sample/db/migration
# исходники Java примера - в src, а не в */src/main/java
"$TOOL/import-consts" --src src
"$TOOL/gen-html" -ru --strict
