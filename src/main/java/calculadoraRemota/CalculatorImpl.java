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
        if (b == 0) throw new RemoteException("Divisão por zero");
        return a / b;
    }

    public static void main(String[] args) {
        try {
            // opcionalmente porta e nome podem vir via args
            int port = (args.length >= 1) ? Integer.parseInt(args[0]) : 1099;
            String serviceName = (args.length >= 2) ? args[1] : "CalculatorService";

            // Configura propriedades do sistema para RMI
            System.setProperty("java.rmi.server.hostname", "localhost");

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
}
