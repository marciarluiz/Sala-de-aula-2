public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Thor", 3, "Vira-lata");
        Gato gato = new Gato("Lua", 2, "Preto");

        cachorro.exibirDados();
        cachorro.emitirSom();

        gato.exibirDados();
        gato.emitirSom();
    }
}
