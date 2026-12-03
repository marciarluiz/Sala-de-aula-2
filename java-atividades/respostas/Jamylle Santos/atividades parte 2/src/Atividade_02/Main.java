package Atividade_02;

public class Main {
    public static void main(String[] args) {

        // Criando os objetos
        Cachorro cachorro = new Cachorro("Rex", 5, "Labrador");

        Gato gato = new Gato("Mel", 3, "Branco");

        // Exibindo os dados do cachorro
        System.out.println("CACHORRO");
        cachorro.exibirDados();
        cachorro.emitirSom();

        System.out.println("--------------------");

        // Exibindo os dados do gato
        System.out.println("GATO");
        gato.exibirDados();
        gato.emitirSom();
    }
}
