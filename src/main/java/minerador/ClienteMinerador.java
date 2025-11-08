package minerador;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class ClienteMinerador {
    private ServicoMinerador servico;
    private int idCliente;
    private Scanner scanner;
    
    public ClienteMinerador(String host, int porta, String nomeServico, int idCliente) throws Exception {
        Registry registry = LocateRegistry.getRegistry(host, porta);
        this.servico = (ServicoMinerador) registry.lookup(nomeServico);
        this.idCliente = idCliente;
        this.scanner = new Scanner(System.in);
    }
    
    public void executar() {
        boolean executando = true;
        
        while (executando) {
            exibirMenu();
            System.out.print("Escolha uma opcao: ");
            String opcao = scanner.nextLine().trim();
            
            try {
                switch (opcao) {
                    case "1":
                        obterIdTransacao();
                        break;
                    case "2":
                        obterDesafio();
                        break;
                    case "3":
                        obterStatusTransacao();
                        break;
                    case "4":
                        obterVencedor();
                        break;
                    case "5":
                        obterSolucao();
                        break;
                    case "6":
                        minerar();
                        break;
                    case "0":
                        executando = false;
                        System.out.println("\n[CLIENTE] Encerrando conexao...");
                        break;
                    default:
                        System.out.println("\n[CLIENTE] Opcao invalida! Escolha uma opcao de 0 a 6.");
                }
            } catch (NumberFormatException e) {
                System.err.println("\n[CLIENTE] Erro: Por favor, digite um numero valido.");
            } catch (Exception e) {
                System.err.println("\n[CLIENTE] Erro: " + e.getMessage());
                if (e.getCause() != null) {
                    System.err.println("  Causa: " + e.getCause().getMessage());
                }
            }
            
            if (executando) {
                System.out.print("\n[CLIENTE] Pressione Enter para continuar...");
                scanner.nextLine();
            }
        }
    }
    
    private void exibirMenu() {
        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║     MINERADOR DE CRIPTOMOEDAS - RMI              ║");
        System.out.println("║            ClienteID: " + String.format("%-28d", idCliente) + "║");
        System.out.println("╠══════════════════════════════════════════════════╣");
        System.out.println("║  1. Obter ID de Transacao Atual                 ║");
        System.out.println("║  2. Obter Desafio de uma Transacao              ║");
        System.out.println("║  3. Verificar Status de uma Transacao           ║");
        System.out.println("║  4. Obter Vencedor de uma Transacao             ║");
        System.out.println("║  5. Obter Solucao de uma Transacao              ║");
        System.out.println("║  6. Mineracao Automatica (Mine)                 ║");
        System.out.println("║  0. Sair                                         ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
    }
    
    private void obterIdTransacao() throws RemoteException {
        System.out.println("\n[CLIENTE] Buscando ID de transacao atual...");
        int idTransacao = servico.obterIdTransacao();
        System.out.println("[CLIENTE] ID de transacao atual: " + idTransacao);
    }
    
    private void obterDesafio() throws RemoteException {
        System.out.print("\n[CLIENTE] Digite o ID de transacao: ");
        String entrada = scanner.nextLine().trim();
        try {
            int idTransacao = Integer.parseInt(entrada);
            System.out.println("[CLIENTE] Buscando desafio da transacao " + idTransacao + "...");
            int desafio = servico.obterDesafio(idTransacao);
            if (desafio == -1) {
                System.out.println("[CLIENTE] ID de transacao invalido!");
            } else {
                System.out.println("[CLIENTE] Desafio da transacao " + idTransacao + ": " + desafio + " (dificuldade: " + desafio + "/20)");
            }
        } catch (NumberFormatException e) {
            System.out.println("[CLIENTE] Erro: ID de transacao deve ser um numero valido");
        }
    }
    
    private void obterStatusTransacao() throws RemoteException {
        System.out.print("\n[CLIENTE] Digite o ID de transacao: ");
        String entrada = scanner.nextLine().trim();
        try {
            int idTransacao = Integer.parseInt(entrada);
            System.out.println("[CLIENTE] Verificando status da transacao " + idTransacao + "...");
            int status = servico.obterStatusTransacao(idTransacao);
            if (status == -1) {
                System.out.println("[CLIENTE] ID de transacao invalido!");
            } else if (status == 0) {
                System.out.println("[CLIENTE] Transacao " + idTransacao + ": RESOLVIDA");
            } else {
                System.out.println("[CLIENTE] Transacao " + idTransacao + ": PENDENTE (aguardando solucao)");
            }
        } catch (NumberFormatException e) {
            System.out.println("[CLIENTE] Erro: ID de transacao deve ser um numero valido");
        }
    }
    
    private void obterVencedor() throws RemoteException {
        System.out.print("\n[CLIENTE] Digite o ID de transacao: ");
        String entrada = scanner.nextLine().trim();
        try {
            int idTransacao = Integer.parseInt(entrada);
            System.out.println("[CLIENTE] Buscando vencedor da transacao " + idTransacao + "...");
            int vencedor = servico.obterVencedor(idTransacao);
            if (vencedor == -1) {
                System.out.println("[CLIENTE] ID de transacao invalido!");
            } else if (vencedor == 0) {
                System.out.println("[CLIENTE] Transacao " + idTransacao + " ainda nao tem vencedor (desafio pendente)");
            } else {
                System.out.println("[CLIENTE] Vencedor da transacao " + idTransacao + ": ClienteID " + vencedor);
            }
        } catch (NumberFormatException e) {
            System.out.println("[CLIENTE] Erro: ID de transacao deve ser um numero valido");
        }
    }
    
    private void obterSolucao() throws RemoteException {
        System.out.print("\n[CLIENTE] Digite o ID de transacao: ");
        String entrada = scanner.nextLine().trim();
        try {
            int idTransacao = Integer.parseInt(entrada);
            System.out.println("[CLIENTE] Buscando informacoes da transacao " + idTransacao + "...");
            String solucao = servico.obterSolucao(idTransacao);
            System.out.println("\n[CLIENTE] Informacoes da transacao " + idTransacao + ":");
            System.out.println("  " + solucao);
        } catch (NumberFormatException e) {
            System.out.println("[CLIENTE] Erro: ID de transacao deve ser um numero valido");
        }
    }
    
    private void minerar() throws RemoteException {
        System.out.println("\n[CLIENTE] Iniciando processo de mineracao...");
        System.out.println("═══════════════════════════════════════════════════════════");
        
        System.out.println("\n[PASSO 1] Buscando ID de transacao atual no servidor...");
        int idTransacao = servico.obterIdTransacao();
        System.out.println("[PASSO 1] ID de transacao atual: " + idTransacao);
        
        System.out.println("\n[PASSO 2] Buscando desafio associado a transacao " + idTransacao + "...");
        int desafio = servico.obterDesafio(idTransacao);
        System.out.println("[PASSO 2] Desafio: " + desafio + " (dificuldade: " + desafio + "/20)");
        
        System.out.println("\n[PASSO 3] Iniciando mineracao local (buscando solucao)...");
        System.out.println("[PASSO 3] Isso pode levar algum tempo dependendo da dificuldade do desafio");
        System.out.println("[PASSO 3] Desafios maiores (15-20) podem levar varios minutos");
        
        String solucao = buscarSolucao(desafio);
        
        if (solucao == null) {
            System.out.println("\n[CLIENTE] Nao foi possivel encontrar uma solucao no tempo limite (60 segundos)");
            System.out.println("[CLIENTE] Tente novamente ou aguarde uma transacao com desafio menor");
            return;
        }
        
        System.out.println("\n[PASSO 4] Solucao encontrada: " + solucao);
        
        System.out.println("\n[PASSO 5] Submetendo solucao ao servidor...");
        System.out.println("[PASSO 5] ID de transacao: " + idTransacao + " | ClienteID: " + idCliente + " | Solucao: " + solucao);
        int resultado = servico.submeterDesafio(idTransacao, idCliente, solucao);
        
        System.out.println("\n[PASSO 6] Resposta do servidor:");
        System.out.println("═══════════════════════════════════════════════════════════");
        switch (resultado) {
            case 1:
                System.out.println("[RESULTADO] SUCESSO! Solucao aceita!");
                System.out.println("[RESULTADO] Voce venceu esta transacao (ID: " + idTransacao + ")");
                System.out.println("[RESULTADO] Nova transacao foi gerada automaticamente");
                break;
            case 0:
                System.out.println("[RESULTADO] Solucao rejeitada (solucao invalida)");
                System.out.println("[RESULTADO] A solucao nao resolve o desafio corretamente");
                break;
            case 2:
                System.out.println("[RESULTADO] Desafio ja foi solucionado por outro cliente");
                System.out.println("[RESULTADO] Outro cliente encontrou a solucao antes de voce");
                break;
            case -1:
                System.out.println("[RESULTADO] ID de transacao invalido");
                System.out.println("[RESULTADO] A transacao nao existe mais ou foi invalidada");
                break;
            default:
                System.out.println("[RESULTADO] Resposta desconhecida do servidor: " + resultado);
        }
        System.out.println("═══════════════════════════════════════════════════════════");
    }
    
    private String buscarSolucao(int desafio) {
        int numThreads = Runtime.getRuntime().availableProcessors();
        System.out.println("[MINERACAO] Iniciando " + numThreads + " threads de mineracao (uma por CPU)");
        System.out.println("[MINERACAO] Testando solucoes em paralelo...");
        
        BuscadorSolucao[] buscadores = new BuscadorSolucao[numThreads];
        Thread[] threads = new Thread[numThreads];
        
        for (int i = 0; i < numThreads; i++) {
            buscadores[i] = new BuscadorSolucao(desafio, i, numThreads);
            threads[i] = new Thread(buscadores[i]);
            threads[i].start();
        }
        
        String solucao = null;
        boolean encontrada = false;
        long tempoInicio = System.currentTimeMillis();
        long timeout = 60000;
        
        while (!encontrada) {
            if (System.currentTimeMillis() - tempoInicio > timeout) {
                System.out.println("[MINERACAO] Timeout atingido (60 segundos)! Interrompendo busca...");
                for (BuscadorSolucao b : buscadores) {
                    b.parar();
                }
                break;
            }
            
            for (BuscadorSolucao buscador : buscadores) {
                if (buscador.foiEncontrada()) {
                    solucao = buscador.getSolucao();
                    encontrada = true;
                    for (BuscadorSolucao b : buscadores) {
                        b.parar();
                    }
                    break;
                }
            }
            
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                break;
            }
        }
        
        for (Thread thread : threads) {
            try {
                thread.join(1000);
            } catch (InterruptedException e) {
                thread.interrupt();
            }
        }
        
        return solucao;
    }
    
    public static void main(String[] args) {
        String host = (args.length >= 1) ? args[0] : "localhost";
        int porta = 1099;
        String nomeServico = (args.length >= 3) ? args[2] : "ServicoMinerador";
        
        try {
            if (args.length >= 2) {
                porta = Integer.parseInt(args[1]);
            }
            
            int idCliente = (args.length >= 4) ? Integer.parseInt(args[3]) : 
                          (int)(Math.random() * 10000);
            
            System.out.println("[CLIENTE] Conectando ao servidor " + host + ":" + porta + "...");
            System.out.println("[CLIENTE] Servico: " + nomeServico);
            ClienteMinerador cliente = new ClienteMinerador(host, porta, nomeServico, idCliente);
            System.out.println("[CLIENTE] Conectado com sucesso!");
            System.out.println("[CLIENTE] ClienteID atribuido: " + idCliente);
            
            cliente.executar();
        } catch (java.rmi.ConnectException e) {
            System.err.println("[ERRO] Nao foi possivel conectar ao servidor RMI em " + host + ":" + porta);
            System.err.println("[ERRO] Verifique se o servidor esta rodando e se a porta esta correta");
        } catch (java.rmi.NotBoundException e) {
            System.err.println("[ERRO] Servico '" + nomeServico + "' nao encontrado no registro RMI");
            System.err.println("[ERRO] Certifique-se de que o servidor esta rodando e registrou o servico corretamente");
        } catch (NumberFormatException e) {
            System.err.println("[ERRO] Porta e ClienteID devem ser numeros validos");
        } catch (Exception e) {
            System.err.println("[ERRO] Erro inesperado ao conectar:");
            e.printStackTrace();
        }
    }
}

class BuscadorSolucao implements Runnable {
    private int desafio;
    private int idThread;
    private int numThreads;
    private String solucao;
    private boolean encontrada;
    private boolean parar;
    private java.security.MessageDigest md;
    
    public BuscadorSolucao(int desafio, int idThread, int numThreads) {
        this.desafio = desafio;
        this.idThread = idThread;
        this.numThreads = numThreads;
        this.encontrada = false;
        this.parar = false;
        try {
            this.md = java.security.MessageDigest.getInstance("SHA-1");
        } catch (java.security.NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void run() {
        long contador = idThread;
        long iteracoes = 0;
        
        while (!parar && !encontrada) {
            String candidato = String.valueOf(contador);
            if (validarSolucao(candidato, desafio)) {
                solucao = candidato;
                encontrada = true;
                System.out.println("[MINERACAO] Thread " + idThread + " encontrou solucao apos " + String.format("%,d", iteracoes) + " tentativas!");
                break;
            }
            
            contador += numThreads;
            iteracoes++;
            
            if (iteracoes % 100000 == 0 && iteracoes > 0) {
                System.out.println("[MINERACAO] Thread " + idThread + ": " + String.format("%,d", iteracoes) + " tentativas realizadas...");
            }
        }
    }
    
    private boolean validarSolucao(String solucao, int desafio) {
        if (md == null) return false;
        
        try {
            md.reset();
            md.update(solucao.getBytes());
            byte[] hash = md.digest();
            
            int bitsVerificados = 0;
            for (byte b : hash) {
                if (bitsVerificados >= desafio) {
                    break;
                }
                
                for (int bit = 7; bit >= 0 && bitsVerificados < desafio; bit--) {
                    int mask = 1 << bit;
                    if ((b & mask) != 0) {
                        return false;
                    }
                    bitsVerificados++;
                }
            }
            
            return bitsVerificados >= desafio;
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean foiEncontrada() {
        return encontrada;
    }
    
    public String getSolucao() {
        return solucao;
    }
    
    public void parar() {
        this.parar = true;
    }
}