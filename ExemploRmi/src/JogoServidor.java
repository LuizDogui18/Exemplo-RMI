import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.RemoteException;
import java.util.Scanner;

public class JogoServidor {
    public static void main(String[] args) {
        try {

            LocateRegistry.createRegistry(1099);
            System.out.println("Registry RMI iniciado na porta 1099");

            Computador jogo = new Computador();
            Naming.rebind("rmi://localhost:1099/JogoImparPar", jogo);

            System.out.println("Servidor do jogo iniciado!");
            System.out.println("Servico disponivel em: rmi://localhost:1099/JogoImparPar");
            System.out.println();

            iniciarCliente();

        } catch (Exception e) {
            System.err.println("Erro no servidor: " + e.getMessage());
        }
    }

    private static void iniciarCliente() {
        try {
            ImparOuPar jogo = (ImparOuPar) Naming.lookup("rmi://localhost:1099/JogoImparPar");
            Scanner scanner = new Scanner(System.in);

            System.out.println("=== JOGO IMPAR OU PAR (RMI) ===");

            while (true) {
                System.out.println("\n1. Jogar");
                System.out.println("2. Sair");
                System.out.print("Escolha: ");

                int opcao = scanner.nextInt();

                if (opcao == 1) {
                    System.out.print("Escolha (1-PAR / 2-IMPAR): ");
                    int escolha = scanner.nextInt();
                    boolean escolheuPar = (escolha == 1);

                    System.out.print("Digite um numero (0-5): ");
                    int numero = scanner.nextInt();

                    if (numero >= 0 && numero <= 5) {
                        String resultado = jogo.jogar(escolheuPar, numero);
                        System.out.println("\n" + resultado);
                    } else {
                        System.out.println("Numero deve ser entre 0 e 5!");
                    }

                } else if (opcao == 2) {
                    System.out.println("Obrigado por jogar!");
                    break;
                } else {
                    System.out.println("Opcao invalida!");
                }
            }

            scanner.close();

        } catch (Exception e) {
            System.err.println("Erro no cliente: " + e.getMessage());
        }
    }
}
