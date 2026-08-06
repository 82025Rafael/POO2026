package avaliacao.formula1;

import java.util.ArrayList;

public class Teste {
    public static void main(String[] args) {

       //Patrocinadores
        Patrocinador patrocinador1 = new Patrocinador("Toyota",1000);
        Patrocinador patrocinador2 = new Patrocinador("Ford",2000);

        //Lista de patrocinadores
        ArrayList<Patrocinador> lista1 = new ArrayList<Patrocinador>();
        lista1.add(patrocinador1);
        lista1.add(patrocinador2);
        //avaliaçao.formula1.Equipe
        Equipe equipe1 = new Equipe(1987, "brasileira", "gremio", lista1);

        //avaliaçao.formula1.Piloto
        Piloto piloto = new Piloto(29,"Rafa","brasileiro", 12);
        //Engenheiro
        Eng enge = new Eng(23,"Roberto", "Holandes", piloto);

        //avaliaçao.formula1.Carro
        Carro carro1 = new Carro(2, 5, equipe1, piloto);

        //Impressões

        //Patrocinadores
        System.out.print("\nPatrocinadores: ");
        for (Patrocinador elemento: carro1.getN_equipe().getPats()){
            System.out.print("\nValorp: R$ ");
            System.out.print(elemento.getValorp());

            System.out.print("\nNome : ");
            System.out.print(elemento.getNome());
            System.out.print("\n");
        }

        //Lista de patrocinadores

        //Equipe
        System.out.print("\nEquipe: ");
        System.out.print("\nNome: : ");
        System.out.print(equipe1.getNome());
        System.out.print("\nNacionalidade: : ");
        System.out.print(equipe1.getNacio());
        System.out.print("\nano: : ");
        System.out.print(equipe1.getAno());
        System.out.print("\nPats");
        System.out.print(equipe1.getPats());


        //engenheiro
        System.out.print("\nEngenheiro: ");
        System.out.print("\nNome: ");
        System.out.print(enge.getNome());
        System.out.print("\nIdade: ");
        System.out.print(enge.getIdade());
        System.out.print("\nNacionalidade: ");
        System.out.print(enge.getNacio());
        System.out.print("\nPiloto : ");
        System.out.print(enge.getPiloto());

        //infos do piloto
        System.out.print("\nPiloto: ");
        System.out.print("\nVITÓRIAS DO PILOTO : ");
        System.out.print(piloto.getVitorias());
        System.out.print("\nNome do piloto: ");
        System.out.print(piloto.getNome());
        System.out.print("\nIdade do piloto: ");
        System.out.print(piloto.getIdade());
        System.out.print("\nNacionalidade: ");
        System.out.print(piloto.getNacio());

        //Carro

        System.out.print("\nCarro: ");
        System.out.print("\nNumero do carro ");
        System.out.print(carro1.getNumero());
        System.out.print("\nNumero da equipe: ");
        System.out.print(carro1.getN_equipe());
        System.out.print("\nnúmero posição: ");
        System.out.print(carro1.getPosicao());
        System.out.print("\nPiloto: ");
        System.out.print(carro1.getPiloto());
    }
}
