package calculadoraRemota;

import java.io.*;
import java.net.*;

public class CalcServer {
    public static void main(String[] args) {
        int port = (args.length >= 1) ? Integer.parseInt(args[0]) : 12345; // Porta do servidor
        System.out.println("Servidor de cálculo iniciado na porta " + port);

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {
                System.out.println("Aguardando conexão do cliente...");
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
                    output.println("Encerrando conexão...");
                    break;
                }

                String[] parts = request.split(" ");
                if (parts.length != 3) {
                    output.println("Formato inválido. Use: operacao numero1 numero2");
                    continue;
                }

                String operacao = parts[0].toLowerCase();
                double n1, n2;
                try {
                    n1 = Double.parseDouble(parts[1]);
                    n2 = Double.parseDouble(parts[2]);
                } catch (NumberFormatException e) {
                    output.println("Erro: números inválidos.");
                    continue;
                }

                double resultado;
                switch (operacao) {
                    case "soma": resultado = n1 + n2; break;
                    case "sub": resultado = n1 - n2; break;
                    case "mult": resultado = n1 * n2; break;
                    case "div":
                        if (n2 == 0) {
                            output.println("Erro: divisão por zero.");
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
                System.out.println("Conexão encerrada.");
            } catch (IOException e) {
                System.err.println("Erro ao fechar socket: " + e.getMessage());
            }
        }
    }
}

