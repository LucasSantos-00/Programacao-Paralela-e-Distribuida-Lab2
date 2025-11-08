#!/bin/bash

# Navega para o diretorio raiz do projeto
cd "$(dirname "$0")/../../.."

echo "========================================"
echo "   Calculadora Remota - Cliente Socket"
echo "========================================"
echo ""

echo "Compilando o projeto..."
mvn clean compile

if [ $? -ne 0 ]; then
    echo "Erro na compilação!"
    exit 1
fi

echo ""
echo "Conectando ao servidor Socket..."
echo ""

java -cp target/classes calculadoraRemota.CalcClientSocket "$@"

