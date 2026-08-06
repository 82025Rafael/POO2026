package avaliacao.formula1;

public class Piloto extends Pessoa {
    private int vitorias;
    public Piloto(int idade, String nome, String nacio, int vitorias ){
     super(idade, nome, nacio );
     this.vitorias = vitorias;
    }

    public int getVitorias(){
        return this.vitorias;
    }
    public void setVitorias(int vitorias) {
         this.vitorias = vitorias;
    }
}
