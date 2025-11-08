package calculadoraRemota;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class CalcClient {
    public static void main(String[] args) {
        String host = (args.length >= 1) ? args[0] : "localhost";
        int port = (args.length >= 2) ? Integer.parseInt(args[1]) : 1099;
        String serviceName = (args.length >= 3) ? args[2] : "CalculatorService";

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Conectando ao servidor RMI em " + host + ":" + port + "...");
            Registry registry = LocateRegistry.getRegistry(host, port);
            calculadora calc = (calculadora) registry.lookup(serviceName);
            System.out.println("Conectado com sucesso ao servidor!");
            
            boolean running = true;
            while (running) {
                System.out.println("\n--- Calculadora Remota ---");
                System.out.println("1) Soma");
                System.out.println("2) Subtração");
                System.out.println("3) Multiplicação");
                System.out.println("4) Divisão");
                System.out.println("0) Sair");
                System.out.print("Escolha: ");
                
                String input = sc.nextLine().trim();
                if (input.isEmpty()) {
                    System.out.println("Por favor, digite uma opção válida.");
                    continue;
                }
                
                int opt;
                try {
                    opt = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Opção inválida. Por favor, digite um número.");
                    continue;
                }
                
                if (opt == 0) {
                    running = false;
                    continue;
                }
                
                if (opt < 1 || opt > 4) {
                    System.out.println("Opção inválida. Escolha entre 1-4 ou 0 para sair.");
                    continue;
                }
                
                System.out.print("Operando A: ");
                double a;
                try {
                    a = Double.parseDouble(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Erro: Operando A deve ser um número válido.");
                    continue;
                }
                
                System.out.print("Operando B: ");
                double b;
                try {
                    b = Double.parseDouble(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Erro: Operando B deve ser um número válido.");
                    continue;
                }
                
                try {
                    double result;
                    switch (opt) {
                        case 1: 
                            result = calc.add(a, b);
                            System.out.println("Resultado: " + a + " + " + b + " = " + result);
                            break;
                        case 2: 
                            result = calc.sub(a, b);
                            System.out.println("Resultado: " + a + " - " + b + " = " + result);
                            break;
                        case 3: 
                            result = calc.mul(a, b);
                            System.out.println("Resultado: " + a + " * " + b + " = " + result);
                            break;
                        case 4: 
                            result = calc.div(a, b);
                            System.out.println("Resultado: " + a + " / " + b + " = " + result);
                            break;
                    }
                } catch (RemoteException ex) {
                    System.err.println("Erro na operação remota: " + ex.getMessage());
                } catch (Exception ex) {
                    System.err.println("Erro inesperado: " + ex.getMessage());
                    ex.printStackTrace();
                }
            }
            System.out.println("Cliente encerrado.");
        } catch (java.rmi.ConnectException e) {
            System.err.println("Erro: Não foi possível conectar ao servidor RMI em " + host + ":" + port);
            System.err.println("Certifique-se de que o servidor está rodando.");
        } catch (java.rmi.NotBoundException e) {
            System.err.println("Erro: Serviço '" + serviceName + "' não encontrado no registro RMI.");
            System.err.println("Certifique-se de que o servidor está rodando e registrou o serviço.");
        } catch (NumberFormatException e) {
            System.err.println("Erro: Porta deve ser um número válido");
        } catch (Exception e) {
            System.err.println("Erro inesperado:");
            e.printStackTrace();
        }
    }
}
