package ex02;

public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Thor", 3, "Labrador");
        Gato gato = new Gato("Mimi", 2, "cinza");

        cachorro.exibirDados();
        cachorro.emitirSom();

        gato.exibirDados();
        gato.emitirSom();
    }
}