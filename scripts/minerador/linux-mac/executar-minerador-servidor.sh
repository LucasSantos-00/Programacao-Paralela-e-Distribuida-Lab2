#!/bin/bash

# Navega para o diretorio raiz do projeto
cd "$(dirname "$0")/../../.."

echo "========================================"
echo "   Minerador de Criptomoedas - Servidor RMI"
echo "========================================"
echo ""

echo "Compilando o projeto..."
mvn clean compile

if [ $? -ne 0 ]; then
    echo "Erro na compilação!"
    exit 1
fi

echo ""
echo "Iniciando o servidor Minerador RMI..."
echo "Pressione Ctrl+C para encerrar o servidor."
echo ""

java -cp target/classes minerador.ServicoMineradorImpl "$@"

