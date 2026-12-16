/*
 * Atividade 2 - Teste com um cachorro e um gato.
 */
public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Thor", 5, "Golden Retriever");
        Gato gato = new Gato("Nina", 3, "preta e branca");

        cachorro.exibirDados();
        System.out.print("   Som: ");
        cachorro.emitirSom();

        gato.exibirDados();
        System.out.print("   Som: ");
        gato.emitirSom();
    }
}
