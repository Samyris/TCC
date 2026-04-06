@echo off
:: ============================================================
::  SISTEMA DE PEDIDOS - RESTAURANTE
::  Script de execução para Windows
:: ============================================================
title Sistema de Pedidos - Restaurante

where java >nul 2>&1
if %errorlevel% neq 0 (
    echo Java nao encontrado. Instale o Java 11+ em: https://adoptium.net
    pause
    exit /b 1
)

echo.
echo   Iniciando Sistema de Pedidos...
echo.

java -jar "%~dp0restaurante.jar"

pause
