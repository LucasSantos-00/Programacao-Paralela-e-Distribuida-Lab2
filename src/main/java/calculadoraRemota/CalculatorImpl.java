package calculadoraRemota;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalculatorImpl extends UnicastRemoteObject implements calculadora {

    protected CalculatorImpl() throws RemoteException {
        super();
    }

    @Override
    public double add(double a, double b) throws RemoteException {
        return a + b;
    }

    @Override
    public double sub(double a, double b) throws RemoteException {
        return a - b;
    }

    @Override
    public double mul(double a, double b) throws RemoteException {
        return a * b;
    }

    @Override
    public double div(double a, double b) throws RemoteException {
        if (b == 0) throw new RemoteException("Divisao por zero");
        return a / b;
    }

    public static void main(String[] args) {
        try {
            // opcionalmente hostname, porta e nome podem vir via args -> fora da maquina
            String hostname = (args.length >= 1) ? args[0] : obterEnderecoIP();
            int port = (args.length >= 2) ? Integer.parseInt(args[1]) : 1099;
            String serviceName = (args.length >= 3) ? args[2] : "CalculatorService";

            // Configura propriedades do sistema para RMI (local = somente mauqina -> maquina)
            // Se hostname nao for localhost -> configura para aceitar conexoes remotas
            // O registry ja aceita conexoes para qualquer ip
            if (!hostname.equals("localhost")) {
                System.setProperty("java.rmi.server.hostname", hostname);
            }
            System.out.println("[SERVIDOR] Configurado para aceitar conexoes:");
            System.out.println("[SERVIDOR]   - Local: localhost:" + port);
            if (!hostname.equals("localhost")) {
                System.out.println("[SERVIDOR]   - Rede: " + hostname + ":" + port);
            }

            // cria registry local se preciso
            try {
                LocateRegistry.createRegistry(port);
                System.out.println("RMI registry criado na porta " + port);
            } catch (Exception ex) {
                System.out.println("RMI registry já em execução na porta " + port);
            }

            CalculatorImpl obj = new CalculatorImpl();
            Registry registry = LocateRegistry.getRegistry(port);
            registry.rebind(serviceName, obj);
            System.out.println("CalculatorService bound no registro RMI. Pronto para receber chamadas.");
            System.out.println("Servidor rodando na porta " + port + ". Pressione Ctrl+C para encerrar.");
            System.out.println("Clientes podem conectar usando:");
            System.out.println("  - Local: localhost:" + port);
            if (!hostname.equals("localhost")) {
                System.out.println("  - Rede: " + hostname + ":" + port);
            }

            // Mantém o servidor rodando
            while (true) {
                Thread.sleep(1000);
            }
        } catch (NumberFormatException e) {
            System.err.println("Erro: Porta deve ser um número válido");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Erro ao iniciar o servidor RMI:");
            e.printStackTrace();
        }
    }
    
    private static String obterEnderecoIP() {
        try {
            java.util.Enumeration<java.net.NetworkInterface> interfaces = java.net.NetworkInterface.getNetworkInterfaces();
            while (interfaces.hasMoreElements()) {
                java.net.NetworkInterface networkInterface = interfaces.nextElement();
                if (networkInterface.isUp() && !networkInterface.isLoopback()) {
                    java.util.Enumeration<java.net.InetAddress> addresses = networkInterface.getInetAddresses();
                    while (addresses.hasMoreElements()) {
                        java.net.InetAddress addr = addresses.nextElement();
                        if (!addr.isLoopbackAddress() && addr instanceof java.net.Inet4Address) {
                            return addr.getHostAddress();
                        }
                    }
                }
            }
        } catch (Exception e) {
            // Se nao conseguir obter IP, usa localhost
        }
        return "localhost";
    }
}
