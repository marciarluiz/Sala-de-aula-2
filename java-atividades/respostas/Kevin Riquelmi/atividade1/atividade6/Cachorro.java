public class Cachorro {
    String nome;
    String raca;
    int idade;

    Cachorro(String nome, String raca, int idade) {
        this.nome = nome;
        this.raca = raca;
        this.idade = idade;
    }

    void latir() {
        System.out.println(nome + ": Au au!");
    }

    void brincar() {
        System.out.println(nome + " está brincando!");
    }

    void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Raça: " + raca);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("--------------------");
    }
}
