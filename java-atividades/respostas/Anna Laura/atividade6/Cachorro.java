package atividade6;
public class Cachorro {
    String nome;
    String raca;
    int idade;

    public Cachorro() {
    }

    public void latir() {
        System.out.println("O cachorro esta latindo!");
    }

    public void brincar() {
        System.out.println("O cachorro esta brincando");
    }

    public void exibirDados() {
        System.out.println("Nome:" + nome);
        System.out.println("Raça:" + raca);
        System.out.println("Idade:" + idade);
    }

    public static void main(String[] args) {
        Cachorro cachorro1 = new Cachorro();
        cachorro1.nome = "Rex";
        cachorro1.raca = "Pastor Alemão";
        cachorro1.idade = 5;
        cachorro1.latir();
        cachorro1.brincar();
        cachorro1.exibirDados();

        Cachorro cachorro2 = new Cachorro();
        cachorro2.nome = "Luna";
        cachorro2.raca = "Golden Retriever";
        cachorro2.idade = 3;
        cachorro2.latir();
        cachorro2.brincar();
        cachorro2.exibirDados();

        Cachorro cachorro3 = new Cachorro();
        cachorro3.nome = "Max";
        cachorro3.raca = "Bulldog";
        cachorro3.idade = 2;
        cachorro3.latir();
        cachorro3.brincar();
        cachorro3.exibirDados();
    }
}

