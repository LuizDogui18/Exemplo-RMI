import java.io.Serializable;

public class Jogador implements Serializable {
    private String nome;
    private int numeroJogado;

    public Jogador(String nome) {
        this.nome = nome;
    }

    public String getNome() { return nome; }
    public int getNumeroJogado() { return numeroJogado; }
    public void setNumeroJogado(int numeroJogado) { this.numeroJogado = numeroJogado; }
}