#!/bin/bash
# Script para compilar e executar o RPG

echo "Compilando o jogo..."
javac *.java

if [ $? -eq 0 ]; then
    echo "Compilação concluída! Iniciando o jogo...\n"
    java Game
else
    echo "Erro na compilação."
fi
