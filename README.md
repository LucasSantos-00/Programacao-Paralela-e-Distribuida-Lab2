# Projeto de Programação Paralela e Distribuída - Laboratório 2

## Autores

**Nomes:**  
- Lucas Silva A Dos Santos  
- Luiz Fernando Crispim  
- Matheus Aguiar

---

## 📄 Relatório Técnico

O relatório técnico completo está disponível no arquivo:

**📄 [RELATORIO_TECNICO.md](RELATORIO_TECNICO.md)**

O relatório contém:

- **Metodologia de Implementação:** Detalhamento das arquiteturas RMI e Socket, sistema de mineração, validação SHA-1 e processamento paralelo
- **Testes e Resultados:** Testes realizados em ambos os projetos, cenários testados e resultados obtidos
- **Instruções de Compilação e Execução:** Guia completo para compilar e executar os projetos em diferentes plataformas
- **Análise de Resultados:** Comparação entre tecnologias, análise de performance e robustez dos sistemas
- **Conclusão:** Resumo dos principais resultados e aprendizados

O relatório está formatado em Markdown e pode ser convertido para PDF utilizando ferramentas como Pandoc ou editores online.

---

## Resumo do Projeto

Este projeto implementa dois sistemas distribuídos desenvolvidos em Java, demonstrando diferentes abordagens de comunicação remota e processamento paralelo:

### 1. Calculadora Remota

Sistema de calculadora distribuída implementado em duas versões:

- **Versão RMI:** Utiliza Java RMI (Remote Method Invocation) para comunicação remota entre cliente e servidor. Oferece interface interativa com menu para realizar operações matemáticas básicas (soma, subtração, multiplicação e divisão).

- **Versão Socket:** Implementação baseada em Java Sockets TCP/IP, permitindo múltiplos clientes simultâneos através de processamento multithreaded. Comunicação através de comandos de texto no formato "operacao numero1 numero2".

**Características:**
- Suporte a operações matemáticas básicas
- Tratamento de erros (divisão por zero, entradas inválidas)
- Interface de usuário amigável
- Suporte a múltiplos clientes (versão Socket)

### 2. Minerador de Criptomoedas

Sistema completo de mineração de criptomoedas simulado utilizando Java RMI:

**Funcionalidades Principais:**
- Sistema de transações com desafios criptográficos
- Validação de soluções usando algoritmo SHA-1
- Mineração paralela com múltiplas threads
- Competição entre múltiplos clientes
- Seis métodos RPC para interação com o sistema

**Componentes:**
- Servidor RMI que mantém tabela de transações
- Desafios criptográficos com níveis de dificuldade (1-20)
- Cliente com menu interativo e operação de mineração automática
- Processamento paralelo para busca de soluções

**Sistema de Mineração:**
- Utiliza todas as CPUs disponíveis
- Cada thread testa diferentes ranges de números
- Timeout de 60 segundos para evitar busca infinita
- Primeiro cliente a encontrar solução vence a transação

---

## Tecnologias Utilizadas

- **Java JDK 17**
- **Java RMI** (Remote Method Invocation)
- **Java Sockets** (TCP/IP)
- **Maven** (Gerenciamento de dependências)
- **SHA-1** (Algoritmo de hash para validação criptográfica)

---

## Estrutura do Projeto

```
Projeto/
├── src/main/java/
│   ├── calculadoraRemota/     # Projeto Calculadora
│   │   ├── calculadora.java
│   │   ├── CalculatorImpl.java
│   │   ├── CalcClient.java
│   │   ├── CalcServer.java
│   │   └── CalcClientSocket.java
│   └── minerador/              # Projeto Minerador
│       ├── ServicoMinerador.java
│       ├── ServicoMineradorImpl.java
│       ├── ClienteMinerador.java
│       └── Transacao.java
├── scripts/                    # Scripts de execução
│   ├── calculadora/
│   │   ├── windows/
│   │   └── linux-mac/
│   └── minerador/
│       ├── windows/
│       └── linux-mac/
└── RELATORIO_TECNICO.md        # Relatório técnico completo
```

---

## Como Executar

### Compilação

```bash
mvn clean compile
```

### Calculadora Remota

**RMI:**
```bash
# Windows
scripts\calculadora\windows\executar-servidor.bat
scripts\calculadora\windows\executar-cliente.bat

# Linux/Mac
./scripts/calculadora/linux-mac/executar-servidor.sh
./scripts/calculadora/linux-mac/executar-cliente.sh
```

**Acesso de outra máquina na rede:**
- O servidor detecta automaticamente o IP da máquina
- No cliente, passe o IP do servidor como primeiro argumento:
  ```bash
  java -cp target/classes calculadoraRemota.CalcClient [IP_DO_SERVIDOR] [PORTA]
  ```

### Minerador de Criptomoedas

```bash
# Windows
scripts\minerador\windows\executar-minerador-servidor.bat
scripts\minerador\windows\executar-minerador-cliente.bat

# Linux/Mac
./scripts/minerador/linux-mac/executar-minerador-servidor.sh
./scripts/minerador/linux-mac/executar-minerador-cliente.sh
```

**Acesso de outra máquina na rede:**
- O servidor detecta automaticamente o IP da máquina
- No cliente, passe o IP do servidor como primeiro argumento:
  ```bash
  java -cp target/classes minerador.ClienteMinerador [IP_DO_SERVIDOR] [PORTA]
  ```

### Acesso Local e Remoto

**Sim, os projetos suportam acesso tanto local (localhost) quanto remoto (outras máquinas na mesma rede)!**

**Como funciona:**

1. **Servidor:** Ao iniciar, o servidor detecta automaticamente o endereço IP da máquina na rede local e exibe ambos os endereços (localhost e IP da rede)
2. **Cliente:** Pode conectar usando `localhost` (na mesma máquina) ou o IP da rede (de outra máquina)

**Exemplo prático:**

**Máquina 1 (Servidor):**
```bash
java -cp target/classes calculadoraRemota.CalculatorImpl
# Saída:
# [SERVIDOR] Configurado para aceitar conexoes:
# [SERVIDOR]   - Local: localhost:1099
# [SERVIDOR]   - Rede: 192.168.1.100:1099
```

**Conexão Local (mesma máquina):**
```bash
java -cp target/classes calculadoraRemota.CalcClient localhost 1099
```

**Conexão Remota (outra máquina na rede):**
```bash
java -cp target/classes calculadoraRemota.CalcClient 192.168.1.100 1099
```

**Notas importantes:**
- **Acesso local:** Use `localhost` ou `127.0.0.1` para conectar na mesma máquina
- **Acesso remoto:** Use o IP exibido pelo servidor para conectar de outra máquina
- **Firewall:** Certifique-se de que o firewall permite conexões nas portas utilizadas (1099 para RMI, 12345 para Socket)
- **Rede:** As máquinas devem estar na mesma rede local para acesso remoto
- **Socket:** O servidor Socket já aceita conexões de qualquer IP por padrão (local e remoto)
- **RMI:** O registry RMI aceita conexões de qualquer IP por padrão, suportando ambos os acessos

---

## Requisitos

- Java JDK 8 ou superior (recomendado: Java 17)
- Maven 3.6 ou superior
- Sistema Operacional: Windows, Linux ou macOS

---

## Observações

- Todos os scripts compilam automaticamente o projeto antes de executar
- O servidor deve ser iniciado antes do cliente
- Para Linux/Mac, é necessário dar permissão de execução aos scripts (chmod +x)
- O sistema de mineração pode levar tempo dependendo da dificuldade do desafio
- **Acesso remoto:** Os servidores detectam automaticamente o IP da máquina e podem ser acessados de outras máquinas na mesma rede
- **Firewall:** Certifique-se de que as portas 1099 (RMI) e 12345 (Socket) estão abertas no firewall

---

**Desenvolvido para:** Disciplina de Programação Paralela e Distribuída  
**Ano:** 2025

