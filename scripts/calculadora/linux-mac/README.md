# Scripts Calculadora - Linux/Mac

Scripts de execucao para Linux e macOS (.sh)

## Scripts Disponiveis

- **executar-servidor.sh** - Inicia o servidor RMI
- **executar-cliente.sh** - Inicia o cliente RMI
- **executar-servidor-socket.sh** - Inicia o servidor Socket
- **executar-cliente-socket.sh** - Inicia o cliente Socket

## Como Usar

### Primeiro, de permissao de execucao (apenas uma vez):
```bash
chmod +x scripts/calculadora/linux-mac/*.sh
```

### RMI:
```bash
# Terminal 1 (Servidor)
./scripts/calculadora/linux-mac/executar-servidor.sh

# Terminal 2 (Cliente)
./scripts/calculadora/linux-mac/executar-cliente.sh
```

### Socket:
```bash
# Terminal 1 (Servidor)
./scripts/calculadora/linux-mac/executar-servidor-socket.sh

# Terminal 2 (Cliente)
./scripts/calculadora/linux-mac/executar-cliente-socket.sh
```

## Notas

- Os scripts compilam automaticamente o projeto antes de executar
- Certifique-se de ter Maven e Java instalados
- Execute os scripts a partir da raiz do projeto ou de qualquer diretorio
- Se os scripts nao funcionarem, verifique as permissoes com `ls -l scripts/calculadora/linux-mac/*.sh`

