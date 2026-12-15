class Cachorro {
    String nome;
    String raca;
    int idade;

    void latir() {
        System.out.println(nome + " diz: Au au!");
    }

    void brincar() {
        System.out.println(nome + " está brincando com a bolinha.");
    }

    void exibirDados() {
        System.out.println("Nome: " + nome + " | Raça: " + raca + " | Idade: " + idade + " ano(s)");
    }
}

public class Main {
    public static void main(String[] args) {
        Cachorro c1 = new Cachorro();
        c1.nome = "Rex";  c1.raca = "Pastor Alemão"; c1.idade = 4;
        Cachorro c2 = new Cachorro();
        c2.nome = "Mel";  c2.raca = "Poodle";        c2.idade = 2;
        Cachorro c3 = new Cachorro();
        c3.nome = "Thor"; c3.raca = "Labrador";      c3.idade = 6;

        c1.latir();  c1.brincar();
        c2.latir();  c2.brincar();
        c3.latir();  c3.brincar();

        System.out.println();
        c1.exibirDados();
        c2.exibirDados();
        c3.exibirDados();
    }
}
