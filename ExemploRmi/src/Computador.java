import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Random;

public class Computador extends UnicastRemoteObject implements ImparOuPar {
    private Random random;

    public Computador() throws RemoteException {
        super();
        this.random = new Random();
    }

    @Override
    public boolean ehPar(int numero) throws RemoteException {
        return numero % 2 == 0;
    }

    @Override
    public String jogar(boolean escolhaJogador, int numeroJogador) throws RemoteException {
        int numeroComputador = random.nextInt(6); // 0 a 5
        int soma = numeroJogador + numeroComputador;

        String resultado = "Voce jogou: " + numeroJogador + "\n";
        resultado += "Computador jogou: " + numeroComputador + "\n";
        resultado += "Soma: " + soma + " (" + (ehPar(soma) ? "PAR" : "IMPAR") + ")\n";

        boolean somaEhPar = ehPar(soma);
        if (escolhaJogador == somaEhPar) {
            resultado += "PARABENS! Voce ganhou!";
        } else {
            resultado += "Computador ganhou! Tente novamente.";
        }

        System.out.println("Jogo realizado - Jogador: " + numeroJogador +
                ", Computador: " + numeroComputador + ", Soma: " + soma);

        return resultado;
    }
}
