package Animal;
public class Main {

    public static void main(String[] args) {

        Cachorro cachorro = new Cachorro("Rex", 3, "Labrador");

        Gato gato = new Gato("Mimi", 2, "Branco");

        System.out.println("=== DADOS DO CACHORRO ===");
        cachorro.exibirDados();
        cachorro.emitirSom();

        System.out.println();

        System.out.println("=== DADOS DO GATO ===");
        gato.exibirDados();
        gato.emitirSom();
    }
}
