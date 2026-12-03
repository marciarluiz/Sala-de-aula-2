package Cachorro;

public class Cachorro {

    // Atributos
    String nome;
    String raca;
    int idade;

    // Construtor
    public Cachorro() {
        this.nome = " ";
        this.raca = " ";
        this.idade = 0;
    }

    // Método latir
    public void latir() {
        System.out.println(nome + " está latindo: Au au!");
    }

    // Método brincar
    public void brincar() {
        System.out.println(nome + " está brincando!");
    }

    // Método exibirDados
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Raça: " + raca);
        System.out.println("Idade: " + idade + " anos");
    }
}
