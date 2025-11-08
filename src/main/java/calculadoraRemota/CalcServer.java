package calculadoraRemota;

import java.io.*;
import java.net.*;

public class CalcServer {
    public static void main(String[] args) {
        int port = (args.length >= 1) ? Integer.parseInt(args[0]) : 12345;
        String enderecoIP = obterEnderecoIP();
        System.out.println("Servidor de calculo iniciado na porta " + port);
        System.out.println("Servidor acessivel em:");
        System.out.println("  - Local: localhost:" + port);
        if (!enderecoIP.equals("localhost")) {
            System.out.println("  - Rede: " + enderecoIP + ":" + port);
        }

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {
                System.out.println("Aguardando conexao do cliente...");
                Socket clientSocket = serverSocket.accept();
                System.out.println("Cliente conectado: " + clientSocket.getInetAddress());

                // Cria uma thread para tratar cada cliente
                new Thread(new ClientHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("Erro no servidor: " + e.getMessage());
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

class ClientHandler implements Runnable {
    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true)
        ) {
            output.println("Conectado ao servidor de calculo!");
            output.println("Formato esperado: operacao numero1 numero2 (ex: soma 5 3)");
            output.println("Digite 'sair' para encerrar.");

            String request;
            while ((request = input.readLine()) != null) {
                if (request.equalsIgnoreCase("sair")) {
                    output.println("Encerrando conexao...");
                    break;
                }

                String[] parts = request.split(" ");
                if (parts.length != 3) {
                    output.println("Formato invalido. Use: operaçao numero1 numero2");
                    continue;
                }

                String operacao = parts[0].toLowerCase();
                double n1, n2;
                try {
                    n1 = Double.parseDouble(parts[1]);
                    n2 = Double.parseDouble(parts[2]);
                } catch (NumberFormatException e) {
                    output.println("Erro: numeros invalidos.");
                    continue;
                }

                double resultado;
                switch (operacao) {
                    case "soma": resultado = n1 + n2; break;
                    case "sub": resultado = n1 - n2; break;
                    case "mult": resultado = n1 * n2; break;
                    case "div":
                        if (n2 == 0) {
                            output.println("Erro: divisao por zero.");
                            continue;
                        }
                        resultado = n1 / n2;
                        break;
                    default:
                        output.println("Operação desconhecida: " + operacao);
                        continue;
                }

                output.println("Resultado: " + resultado);
            }

        } catch (IOException e) {
            System.err.println("Erro com o cliente: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                socket.close();
                System.out.println("Conexao encerrada.");
            } catch (IOException e) {
                System.err.println("Erro ao fechar socket: " + e.getMessage());
            }
        }
    }
}

