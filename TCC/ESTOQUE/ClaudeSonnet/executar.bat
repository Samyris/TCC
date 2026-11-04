@echo off
chcp 65001 >nul
:: ─────────────────────────────────────────────────────────────────
::  Sistema de Controle de Estoque Multi-Armazéns
::  Requisito: Java 11+ instalado
:: ─────────────────────────────────────────────────────────────────

where java >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERRO] Java nao encontrado. Instale Java 11+
    echo        Download: https://adoptium.net
    pause
    exit /b 1
)

java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -jar "%~dp0EstoqueMultiArmazem.jar"
pause
