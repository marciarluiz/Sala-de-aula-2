// Atividade 6 - cachorro que late e brinca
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
        System.out.println(nome + " latiu: au au au!");
    }

    void brincar() {
        System.out.println(nome + " está correndo atrás da bolinha no quintal.");
    }

    void exibirDados() {
        System.out.printf("%s, %s, %d ano(s) de idade.%n", nome, raca, idade);
    }
}
