package atividade1.exercicio6;

public class Main {public static void main(String[] args) {

        cachorro cachorro1 = new cachorro();
        cachorro cachorro2 = new cachorro();
        cachorro cachorro3 = new cachorro();

        cachorro1.nome = "Rex";
        cachorro1.raca = "Labrador";
        cachorro1.idade = 3;

        cachorro2.nome = "Bob";
        cachorro2.raca = "Poodle";
        cachorro2.idade = 2;

        cachorro3.nome = "Thor";
        cachorro3.raca = "Pastor Alemão";
        cachorro3.idade = 4;

        cachorro1.latir();
        cachorro1.brincar();

        cachorro2.latir();
        cachorro2.brincar();

        cachorro3.latir();
        cachorro3.brincar();

        cachorro1.exibirDados();
        cachorro2.exibirDados();
        cachorro3.exibirDados();
    }
}
    

