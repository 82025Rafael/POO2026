import java.util.Scanner;
Public Class Estudante{
    Scanner ler = new Scanner(System.li);
    private String nome;
    private double[4] notas;

    Estudante(String nome,double notas){
        this.nome = nome
        this.notas = new double[4];
    }
    public static void Inserirnotas() {
        System.out.print("Digite nome do estudante: ");
        Scanner nome = scanner.nextLine();

        System.out.print("Digite as cinco notas do estudante ");
        for (i = 0; i < 4; i++) {
            System.out.print("Digite o número da posição do vetor " + i + ":");
            vetor[i] = scanner.nextLine();
        }

        scanner.close() // sempre necessário fechar para não dar problema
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