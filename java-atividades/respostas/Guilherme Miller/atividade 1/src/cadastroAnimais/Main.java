package cadastroAnimais;

public class Main {
    public static void main(String[] args) {
        Cachorro c1 = new Cachorro("pandora", "vira-lata", 2);
        Cachorro c2 = new Cachorro("Marcão", "Pitbull", 4);
        Cachorro c3 = new Cachorro("belinha", "poodle", 12);

        c1.latir();
        c2.brincar();
        c3.brincar();

        c1.exibirDados();
        c2.exibirDados();
        c3.exibirDados();
    }
}
