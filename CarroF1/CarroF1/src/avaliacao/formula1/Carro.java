package avaliacao.formula1;

public class Carro {

    private int numero;
    private int posicao;
    private Equipe n_equipe;
    private Piloto piloto;

    // Construtor do avaliaçao.formula1.Carro

    Carro(int numero,  int posicao, Equipe n_equipe, Piloto piloto) {
        this.numero = numero;
        this.posicao = posicao;
        this.n_equipe = n_equipe;
        this.piloto = piloto;

    }

    public int getNumero() {
        return numero;
    }

    public int getPosicao() {
        return posicao;
    }

    public Equipe getN_equipe() {
        return n_equipe;
    }

    public Piloto getPiloto() {
        return piloto;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setPosicao(int posicao) {
        this.posicao = posicao;
    }

    public void setN_equipe(Equipe n_equipe) {
        this.n_equipe = n_equipe;
    }

    public void setPiloto(Piloto piloto) {
        this.piloto = piloto;
    }
}
