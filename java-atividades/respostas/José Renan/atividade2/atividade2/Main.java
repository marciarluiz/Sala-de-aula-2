public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Bob", 4, "Vira-lata caramelo");
        Gato gato = new Gato("Mia", 2, "cinza");
        cachorro.exibirDados(); cachorro.emitirSom();
        gato.exibirDados(); gato.emitirSom();
    }
}
