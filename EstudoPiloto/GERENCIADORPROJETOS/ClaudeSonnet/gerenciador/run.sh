#!/bin/bash
# ── Kanflow — Build & Run ──────────────────────────────
# Requer: Java 11+ e javac instalados

set -e

SRC_DIR="src"
OUT_DIR="out"

echo "🔨 Compilando..."
mkdir -p "$OUT_DIR"

javac -d "$OUT_DIR" \
  "$SRC_DIR/model/Board.java" \
  "$SRC_DIR/model/TaskList.java" \
  "$SRC_DIR/model/Card.java" \
  "$SRC_DIR/repository/IdGenerator.java" \
  "$SRC_DIR/repository/BoardRepository.java" \
  "$SRC_DIR/service/BoardService.java" \
  "$SRC_DIR/ui/ConsoleUI.java" \
  "$SRC_DIR/Main.java"

echo "✅ Compilado com sucesso!"
echo "🚀 Iniciando Kanflow..."
echo ""

java -cp "$OUT_DIR" Main
