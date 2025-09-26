import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ImparOuPar extends Remote {
    boolean ehPar(int numero) throws RemoteException;
    String jogar(boolean escolhaJogador, int numeroJogador) throws RemoteException;
}