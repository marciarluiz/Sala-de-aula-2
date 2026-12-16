
class Cachorro {
    String nome;
    String raca;
    int idade;

    void latir() {
        System.out.println(nome + " diz: Au au!");
    }

    void brincar() {
        System.out.println(nome + " esta brincando com a bolinha.");
    }

    void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Raca: " + raca);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("-----------------");
    }
}

public class Atividade6 {
    public static void main(String[] args) {
        Cachorro cachorro1 = new Cachorro();
        cachorro1.nome = "Rex";
        cachorro1.raca = "Pastor Alemao";
        cachorro1.idade = 4;

        Cachorro cachorro2 = new Cachorro();
        cachorro2.nome = "Bolinha";
        cachorro2.raca = "Poodle";
        cachorro2.idade = 2;

        Cachorro cachorro3 = new Cachorro();
        cachorro3.nome = "Thor";
        cachorro3.raca = "Labrador";
        cachorro3.idade = 6;

        cachorro1.latir();
        cachorro1.brincar();

        cachorro2.latir();
        cachorro2.brincar();

        cachorro3.latir();
        cachorro3.brincar();

        System.out.println("-----------------");

        cachorro1.exibirDados();
        cachorro2.exibirDados();
        cachorro3.exibirDados();
    }
}
