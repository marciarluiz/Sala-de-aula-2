public class Main {
    public static void main(String[] args) {

        Cachorro cachorro1 = new Cachorro();
        Cachorro cachorro2 = new Cachorro();
        Cachorro cachorro3 = new Cachorro();

        cachorro1.nome = "Bob";
        cachorro1.idade = 3;
        cachorro1.raca = "Labrador";

        cachorro2.nome = "Rex";
        cachorro2.idade = 5;
        cachorro2.raca = "Poodle";

        cachorro3.nome = "Mel";
        cachorro3.idade = 2;
        cachorro3.raca = "Golden Retriever";

        cachorro1.exibirDados();
        cachorro1.latir();
        cachorro1.brincar();

        System.out.println();

        cachorro2.exibirDados();
        cachorro2.latir();
        cachorro2.brincar();

        System.out.println();

        cachorro3.exibirDados();
        cachorro3.latir();
        cachorro3.brincar();
    }
}
