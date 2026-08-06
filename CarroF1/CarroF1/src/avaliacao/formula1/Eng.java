package avaliacao.formula1;

public class Eng extends Pessoa {
    private Piloto piloto;
    public Eng(int idade, String nome, String nacio, Piloto piloto ){
        super(idade, nome, nacio);
        this.piloto = piloto;
    }
    public Piloto getPiloto(){
        return this.piloto;
    }
    public void setPiloto(Piloto piloto) {
        this.piloto = piloto;
    }


}
