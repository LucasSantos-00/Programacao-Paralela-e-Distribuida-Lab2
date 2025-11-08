# Scripts Minerador - Linux/Mac

Scripts de execucao para Linux e macOS (.sh)

## Scripts Disponiveis

- **executar-minerador-servidor.sh** - Inicia o servidor RMI do minerador
- **executar-minerador-cliente.sh** - Inicia o cliente RMI do minerador

## Como Usar

### Primeiro, de permissao de execucao (apenas uma vez):
```bash
chmod +x scripts/minerador/linux-mac/*.sh
```

```bash
# Terminal 1 (Servidor)
./scripts/minerador/linux-mac/executar-minerador-servidor.sh

# Terminal 2 (Cliente)
./scripts/minerador/linux-mac/executar-minerador-cliente.sh
```

## Notas

- Os scripts compilam automaticamente o projeto antes de executar
- Certifique-se de ter Maven e Java instalados
- Execute os scripts a partir da raiz do projeto ou de qualquer diretorio
- O servidor deve ser iniciado antes do cliente
- Se os scripts nao funcionarem, verifique as permissoes com `ls -l scripts/minerador/linux-mac/*.sh`

