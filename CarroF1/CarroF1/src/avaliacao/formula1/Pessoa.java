package avaliacao.formula1;

public class Pessoa {
    private int idade;
    private String nome;
    private String nacio;

    Pessoa (int idade, String nome, String nacio) {
        this.idade = idade;
        this.nome = nome;
        this. nacio = nacio;
    }

    public String getNacio() {
        return nacio;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setNacio(String nacio) {
        this.nacio = nacio;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}
