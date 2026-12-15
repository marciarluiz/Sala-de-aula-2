package atividade02;

public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Thor", 6, "Pastor Alemão");
        Gato gato = new Gato("Luna", 3, "Cinza");

        cachorro.exibirDados();
        cachorro.emitirSom();

        System.out.println();

        gato.exibirDados();
        gato.emitirSom();
    }
}