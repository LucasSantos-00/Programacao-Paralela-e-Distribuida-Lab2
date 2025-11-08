#!/bin/bash

# Navega para o diretorio raiz do projeto
cd "$(dirname "$0")/../../.."

echo "========================================"
echo "   Minerador de Criptomoedas - Cliente RMI"
echo "========================================"
echo ""

echo "Compilando o projeto..."
mvn clean compile

if [ $? -ne 0 ]; then
    echo "Erro na compilação!"
    exit 1
fi

echo ""
echo "Conectando ao servidor Minerador RMI..."
echo ""

java -cp target/classes minerador.ClienteMinerador "$@"

