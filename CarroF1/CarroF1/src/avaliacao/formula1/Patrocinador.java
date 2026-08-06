package avaliacao.formula1;

public class Patrocinador {
    public String nome;
    public double valorp;

    Patrocinador(String nome, double  valorp){
        this.nome = nome;
        this.valorp = valorp;
    }

    public String getNome() {
        return nome;
    }

    public double getValorp() {
        return valorp;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setValorp(double valorp) {
        this.valorp = valorp;
    }
}
