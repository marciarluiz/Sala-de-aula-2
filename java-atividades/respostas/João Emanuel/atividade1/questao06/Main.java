public class Main {
    public static void main(String[] args) {
        Cachorro a = new Cachorro("Toby", "Poodle", 3);
        Cachorro b = new Cachorro("Mel", "Vira-lata", 2);
        Cachorro c = new Cachorro("Rex", "Labrador", 5);
        a.latir(); a.brincar(); a.exibirDados();
        b.latir(); b.brincar(); b.exibirDados();
        c.latir(); c.brincar(); c.exibirDados();
    }
}
