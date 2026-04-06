#!/bin/bash
# ============================================================
#  🍴 SISTEMA DE PEDIDOS - RESTAURANTE
#  Script de execução
# ============================================================

DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

# Verifica Java
if ! command -v java &> /dev/null; then
    echo "❌ Java não encontrado. Instale o Java 11+ para continuar."
    echo "   Ubuntu/Debian: sudo apt install default-jdk"
    echo "   Windows: https://adoptium.net"
    exit 1
fi

JAVA_VER=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}' | cut -d'.' -f1)
if [ "$JAVA_VER" -lt 11 ] 2>/dev/null; then
    echo "⚠️  Java $JAVA_VER detectado. Recomenda-se Java 11+."
fi

echo ""
echo "  Iniciando Sistema de Pedidos..."
echo ""

java -jar "$DIR/restaurante.jar"
