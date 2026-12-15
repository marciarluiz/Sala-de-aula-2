public class Main {
    public static void main(String[] args) {
        Cachorro c1 = new Cachorro("Rex", "Labrador", 3);
        Cachorro c2 = new Cachorro("Luna", "Poodle", 2);
        Cachorro c3 = new Cachorro("Thor", "Bulldog", 5);

        c1.exibirDados();
        c1.latir();
        c1.brincar();

        c2.exibirDados();
        c2.latir();
        c2.brincar();

        c3.exibirDados();
        c3.latir();
        c3.brincar();
    }
}
