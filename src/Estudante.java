import java.util.ArrayList;
import java.util.Scanner;
public class Estudante{
    private Scanner ler;
    private String nome;
    ArrayList<Double> notas;

    Estudante(String nome){
        this.nome = nome;
        this.notas = new ArrayList<Double>();
        this.ler = new Scanner(System.in);
    }

    public void inserirnotas() {
        System.out.print("Digite nome do estudante: ");
        ler.nextLine();

        System.out.print("Digite as cinco notas do estudante ");
        for (int i=0; i<=4; i++) {
            notas.add(Double.parseDouble(ler.nextLine()));
        }

        ler.close();// sempre necessário fechar para não dar problema
    }
    public String getNome(){
        return nome;
    }
    public String setNome(){
        return nome;
    }
    public ArrayList<Double> getNotas(){
        return notas;
    }
    public ArrayList<Double> setnotas(){
        return notas;
    }
}