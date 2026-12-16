public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Rex", 5, "Labrador");
        Gato gato = new Gato("Mimi", 3, "Branco");

        cachorro.exibirDados();
        cachorro.emitirSom();
        System.out.println();
        gato.exibirDados();
        gato.emitirSom();
    }
}
