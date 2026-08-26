#!/usr/bin/env bash

set -u

project_root="$(cd "$(dirname "$0")/.." && pwd)"
cd "$project_root"

if ! command -v inotifywait >/dev/null 2>&1; then
    echo "[dev] O comando inotifywait nao foi encontrado."
    echo "[dev] Instale o pacote inotify-tools e execute este script novamente:"
    echo "[dev] sudo apt install inotify-tools"
    exit 1
fi

app_pid=""

stop_app() {
    if [[ -n "$app_pid" ]] && kill -0 "$app_pid" 2>/dev/null; then
        pkill -TERM -s "$app_pid" 2>/dev/null || true
        kill -- -"$app_pid" 2>/dev/null || true
        kill "$app_pid" 2>/dev/null || true
        wait "$app_pid" 2>/dev/null || true
    fi
    app_pid=""
}

start_app() {
    echo "[dev] Compilando e iniciando a aplicação..."
    setsid sh -c 'exec mvn compile exec:java -Ddev=true' &
    app_pid=$!
    echo "[dev] Aplicação disponível em http://localhost:8080"
}

trap stop_app EXIT INT TERM

start_app

while inotifywait -r -q -e close_write,create,delete,move src/main/java src/main/resources; do
    echo "[dev] Alteração detectada. Recarregando..."
    stop_app
    start_app
done
