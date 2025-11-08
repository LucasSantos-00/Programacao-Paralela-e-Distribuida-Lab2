# Scripts Calculadora - Windows

Scripts de execucao para Windows (.bat)

## Scripts Disponiveis

- **executar-servidor.bat** - Inicia o servidor RMI
- **executar-cliente.bat** - Inicia o cliente RMI
- **executar-servidor-socket.bat** - Inicia o servidor Socket
- **executar-cliente-socket.bat** - Inicia o cliente Socket

## Como Usar

### RMI:
```bash
# Terminal 1 (Servidor)
scripts\calculadora\windows\executar-servidor.bat

# Terminal 2 (Cliente)
scripts\calculadora\windows\executar-cliente.bat
```

### Socket:
```bash
# Terminal 1 (Servidor)
scripts\calculadora\windows\executar-servidor-socket.bat

# Terminal 2 (Cliente)
scripts\calculadora\windows\executar-cliente-socket.bat
```

## Notas

- Os scripts compilam automaticamente o projeto antes de executar
- Certifique-se de ter Maven e Java instalados
- Execute os scripts a partir da raiz do projeto ou de qualquer diretorio

