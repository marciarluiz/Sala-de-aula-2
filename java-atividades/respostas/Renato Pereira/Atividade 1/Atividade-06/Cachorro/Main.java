package Cachorro;
public class Main {

    public static void main(String[] args) {

        // Criando os objetos
        Cachorro cachorro1 = new Cachorro();
        Cachorro cachorro2 = new Cachorro();
        Cachorro cachorro3 = new Cachorro();

        // Informações do primeiro cachorro
        cachorro1.nome = "Rex";
        cachorro1.raca = "Pastor Alemão";
        cachorro1.idade = 4;

        // Informações do segundo cachorro
        cachorro2.nome = "Thor";
        cachorro2.raca = "Labrador";
        cachorro2.idade = 2;

        // Informações do terceiro cachorro
        cachorro3.nome = "Bob";
        cachorro3.raca = "Poodle";
        cachorro3.idade = 3;

        // Exibindo e executando métodos do primeiro cachorro
        System.out.println("=== CACHORRO 1 ===");
        cachorro1.exibirDados();
        cachorro1.latir();
        cachorro1.brincar();

        System.out.println("------------------------");

        // Exibindo e executando métodos do segundo cachorro
        System.out.println("=== CACHORRO 2 ===");
        cachorro2.exibirDados();
        cachorro2.latir();
        cachorro2.brincar();

        System.out.println("------------------------");

        // Exibindo e executando métodos do terceiro cachorro
        System.out.println("=== CACHORRO 3 ===");
        cachorro3.exibirDados();
        cachorro3.latir();
        cachorro3.brincar();
    }
}
