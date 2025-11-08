# Scripts de Execucao

Scripts organizados por projeto e sistema operacional.

## Estrutura

```
scripts/
├── calculadora/
│   ├── windows/
│   │   ├── executar-servidor.bat
│   │   ├── executar-cliente.bat
│   │   ├── executar-servidor-socket.bat
│   │   └── executar-cliente-socket.bat
│   └── linux-mac/
│       ├── executar-servidor.sh
│       ├── executar-cliente.sh
│       ├── executar-servidor-socket.sh
│       └── executar-cliente-socket.sh
└── minerador/
    ├── windows/
    │   ├── executar-minerador-servidor.bat
    │   └── executar-minerador-cliente.bat
    └── linux-mac/
        ├── executar-minerador-servidor.sh
        └── executar-minerador-cliente.sh
```

## Projetos Disponiveis

### 1. Calculadora Remota
- **RMI**: Servidor e cliente usando Java RMI
- **Socket**: Servidor e cliente usando Java Sockets

### 2. Minerador de Criptomoedas
- **RMI**: Servidor e cliente usando Java RMI com sistema de mineracao

## Como Usar

### Windows

**Calculadora:**
```bash
scripts\calculadora\windows\executar-servidor.bat
scripts\calculadora\windows\executar-cliente.bat
```

**Minerador:**
```bash
scripts\minerador\windows\executar-minerador-servidor.bat
scripts\minerador\windows\executar-minerador-cliente.bat
```

### Linux/Mac

**Calculadora:**
```bash
chmod +x scripts/calculadora/linux-mac/*.sh
./scripts/calculadora/linux-mac/executar-servidor.sh
./scripts/calculadora/linux-mac/executar-cliente.sh
```

**Minerador:**
```bash
chmod +x scripts/minerador/linux-mac/*.sh
./scripts/minerador/linux-mac/executar-minerador-servidor.sh
./scripts/minerador/linux-mac/executar-minerador-cliente.sh
```

## Notas

- Todos os scripts compilam automaticamente o projeto antes de executar
- Execute os scripts a partir da raiz do projeto
- Os scripts navegam automaticamente para o diretorio raiz do projeto

