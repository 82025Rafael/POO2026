package avaliacao.formula1;

import java.util.ArrayList;
public class Equipe {

    private int ano;
    private String nome;
    private String nacio;
    private  ArrayList<Patrocinador> pats;

    Equipe(int ano, String nacio, String nome, ArrayList<Patrocinador> pats) {
        this.ano = ano;
        this.nacio = nacio;
        this.nome = nome;
        this.pats =  pats;
    }

    public int getAno() {
        return ano;
    }

    public String getNacio() {
        return nacio;
    }

    public String getNome() {
        return nome;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setNacio(String nacio) {
        this.nacio = nacio;
    }

    public void setPats(ArrayList<Patrocinador> pats) {
        this.pats = pats;
    }

    public ArrayList<Patrocinador> getPats() {
        return pats;
    }
}
