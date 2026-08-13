Public Class Estudante{

    private String nome;
    private double[] notas;

    Estudante(String nome,double notas){
        this.nome = nome
        this.notas = new double[5];
    }
    public String getNome(){
        return nome;
    }
    public String setNome(){
        return nome;
    }
    public String[] getNotas(){
        return notas;
    }
    public String[] setnotas(){
        return notas;
    }
}