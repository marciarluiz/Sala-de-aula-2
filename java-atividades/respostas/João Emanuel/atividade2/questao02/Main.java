public class Main {
    public static void main(String[] args) {
        Cachorro c = new Cachorro("Toby", 3, "Poodle");
        Gato g = new Gato("Luna", 2, "Cinza");
        c.exibirDados(); c.emitirSom();
        g.exibirDados(); g.emitirSom();
    }
}
