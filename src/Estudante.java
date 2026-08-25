import java.util.ArrayList;
import java.util.Scanner;
public class Estudante{
    private Scanner ler;
    private String nome;
    ArrayList<Double> notas;

    Estudante(String nome,double notas){
        this.nome = nome;
        this.notas = new ArrayList<Double>();
        this.ler = new Scanner(System.in);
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