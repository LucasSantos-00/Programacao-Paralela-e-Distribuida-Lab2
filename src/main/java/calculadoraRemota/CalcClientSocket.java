package calculadoraRemota;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class CalcClientSocket {
    public static void main(String[] args) {
        String host = (args.length >= 1) ? args[0] : "localhost";
        int port = (args.length >= 2) ? Integer.parseInt(args[1]) : 12345;

        try (
            Socket socket = new Socket(host, port);
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
            Scanner scanner = new Scanner(System.in)
        ) {
            System.out.println("Conectando ao servidor " + host + ":" + port + "...");
            
            // Le as mensagens iniciais do servidor
            String line;
            while ((line = input.readLine()) != null) {
                System.out.println(line);
                if (line.contains("Digite 'sair'")) {
                    break;
                }
            }

            System.out.println("\n--- Calculadora Remota (Socket) ---");
            System.out.println("Formato: operacao numero1 numero2");
            System.out.println("Operações: soma, sub, mult, div");
            System.out.println("Digite 'sair' para encerrar\n");

            // Thread para ler respostas do servidor
            Thread readerThread = new Thread(() -> {
                try {
                    String response;
                    while ((response = input.readLine()) != null) {
                        System.out.println(response);
                        if (response.contains("Encerrando")) {
                            break;
                        }
                    }
                } catch (IOException e) {
                    if (!socket.isClosed()) {
                        System.err.println("Erro ao ler do servidor: " + e.getMessage());
                    }
                }
            });
            readerThread.start();

            // Loop principal para enviar comandos
            String userInput;
            while (true) {
                System.out.print("> ");
                userInput = scanner.nextLine().trim();
                
                if (userInput.equalsIgnoreCase("sair")) {
                    output.println("sair");
                    break;
                }
                
                if (!userInput.isEmpty()) {
                    output.println(userInput);
                }
            }

            readerThread.join(1000);
        } catch (ConnectException e) {
            System.err.println("Erro: Não foi possível conectar ao servidor em " + host + ":" + port);
            System.err.println("Certifique-se de que o servidor está rodando.");
        } catch (NumberFormatException e) {
            System.err.println("Erro: Porta deve ser um número válido");
        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

