#!/bin/bash
# ─────────────────────────────────────────────────────────────────
#  Sistema de Controle de Estoque Multi-Armazéns
#  Requisito: Java 11+ instalado
# ─────────────────────────────────────────────────────────────────

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
JAR="$SCRIPT_DIR/EstoqueMultiArmazem.jar"

if ! command -v java &> /dev/null; then
    echo "❌  Java não encontrado. Instale Java 11 ou superior."
    echo "    Ubuntu/Debian: sudo apt install default-jre"
    echo "    macOS:         brew install openjdk"
    echo "    Windows:       https://adoptium.net"
    exit 1
fi

JAVA_VER=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}' | cut -d'.' -f1)
if [ "$JAVA_VER" -lt 11 ] 2>/dev/null; then
    echo "❌  Java 11+ é necessário. Versão encontrada: $JAVA_VER"
    exit 1
fi

exec java \
    -Dfile.encoding=UTF-8 \
    -Dstdout.encoding=UTF-8 \
    -Dstderr.encoding=UTF-8 \
    -jar "$JAR"
