package minerador;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ServicoMineradorImpl extends UnicastRemoteObject implements ServicoMinerador {
    
    private Map<Integer, Transacao> transacoes;
    private int proximoIdTransacao;
    private Random random;
    
    protected ServicoMineradorImpl() throws RemoteException {
        super();
        this.transacoes = new ConcurrentHashMap<>();
        this.proximoIdTransacao = 0;
        this.random = new Random();
        gerarNovaTransacao();
    }
    
    private synchronized void gerarNovaTransacao() {
        int idTransacao = proximoIdTransacao++;
        int desafio = random.nextInt(20) + 1;
        Transacao transacao = new Transacao(idTransacao, desafio);
        transacoes.put(idTransacao, transacao);
        System.out.println("[SERVIDOR] Nova transacao criada: ID=" + idTransacao + ", Desafio=" + desafio + " (dificuldade: " + desafio + "/20)");
    }
    
    @Override
    public synchronized int obterIdTransacao() throws RemoteException {
        for (int i = proximoIdTransacao - 1; i >= 0; i--) {
            Transacao t = transacoes.get(i);
            if (t != null && !t.estaResolvida()) {
                return i;
            }
        }
        gerarNovaTransacao();
        return proximoIdTransacao - 1;
    }
    
    @Override
    public int obterDesafio(int idTransacao) throws RemoteException {
        Transacao transacao = transacoes.get(idTransacao);
        if (transacao == null) {
            return -1;
        }
        return transacao.getDesafio();
    }
    
    @Override
    public int obterStatusTransacao(int idTransacao) throws RemoteException {
        Transacao transacao = transacoes.get(idTransacao);
        if (transacao == null) {
            return -1;
        }
        return transacao.estaResolvida() ? 0 : 1;
    }
    
    @Override
    public synchronized int submeterDesafio(int idTransacao, int idCliente, String solucao) throws RemoteException {
        Transacao transacao = transacoes.get(idTransacao);
        if (transacao == null) {
            return -1;
        }
        
        if (transacao.estaResolvida()) {
            return 2;
        }
        
        if (validarSolucao(solucao, transacao.getDesafio())) {
            transacao.setSolucao(solucao);
            transacao.setVencedor(idCliente);
            System.out.println("[SERVIDOR] Cliente " + idCliente + " resolveu a transacao " + idTransacao + " com solucao: " + solucao);
            gerarNovaTransacao();
            return 1;
        } else {
            return 0;
        }
    }
    
    @Override
    public int obterVencedor(int idTransacao) throws RemoteException {
        Transacao transacao = transacoes.get(idTransacao);
        if (transacao == null) {
            return -1;
        }
        if (!transacao.estaResolvida()) {
            return 0;
        }
        return transacao.getVencedor();
    }
    
    @Override
    public String obterSolucao(int idTransacao) throws RemoteException {
        Transacao transacao = transacoes.get(idTransacao);
        if (transacao == null) {
            return "ID de transacao invalido";
        }
        
        int status = transacao.estaResolvida() ? 0 : 1;
        String solucao = transacao.getSolucao() != null ? transacao.getSolucao() : "N/A";
        int desafio = transacao.getDesafio();
        
        String statusTexto = status == 0 ? "RESOLVIDA" : "PENDENTE";
        String vencedorTexto = transacao.getVencedor() == -1 ? "Nenhum" : "ClienteID " + transacao.getVencedor();
        
        return String.format("Status: %s | Desafio: %d | Solucao: %s | Vencedor: %s",
                statusTexto, desafio, solucao, vencedorTexto);
    }
    
    private boolean validarSolucao(String solucao, int desafio) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] hash = md.digest(solucao.getBytes());
            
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
        } catch (NoSuchAlgorithmException e) {
            System.err.println("[ERRO] Falha ao calcular hash SHA-1: " + e.getMessage());
            return false;
        }
    }
    
    public static void main(String[] args) {
        try {
            int porta = (args.length >= 1) ? Integer.parseInt(args[0]) : 1099;
            String nomeServico = (args.length >= 2) ? args[1] : "ServicoMinerador";
            
            System.setProperty("java.rmi.server.hostname", "localhost");
            
            try {
                LocateRegistry.createRegistry(porta);
                System.out.println("[SERVIDOR] Registro RMI criado na porta " + porta);
            } catch (Exception ex) {
                System.out.println("[SERVIDOR] Registro RMI ja esta em execucao na porta " + porta);
            }
            
            ServicoMineradorImpl obj = new ServicoMineradorImpl();
            Registry registry = LocateRegistry.getRegistry(porta);
            registry.rebind(nomeServico, obj);
            System.out.println("[SERVIDOR] Servico '" + nomeServico + "' registrado com sucesso no registro RMI");
            System.out.println("[SERVIDOR] Servidor pronto para receber conexoes de clientes");
            System.out.println("[SERVIDOR] Servidor rodando na porta " + porta + " - Pressione Ctrl+C para encerrar");
            
            while (true) {
                Thread.sleep(1000);
            }
        } catch (NumberFormatException e) {
            System.err.println("[ERRO] A porta deve ser um numero valido");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("[ERRO] Falha ao iniciar o servidor RMI:");
            e.printStackTrace();
        }
    }
}

