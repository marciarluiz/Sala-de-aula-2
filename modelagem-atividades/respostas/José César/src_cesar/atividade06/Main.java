package atividade06;

public class Main {
    public static void main(String[] args) {
        Cachorro c1 = new Cachorro("Rex", "Pastor Alemão", 5);
        Cachorro c2 = new Cachorro("Bolinha", "Poodle", 3);
        Cachorro c3 = new Cachorro("Thor", "Labrador", 7);

        c1.latir();
        c1.brincar();
        c1.exibirDados();

        c2.latir();
        c2.brincar();
        c2.exibirDados();

        c3.latir();
        c3.brincar();
        c3.exibirDados();
    }
}
