
public class Main {
    public static void main(String[] args) {

        Cachorro cachorro = new Cachorro("Rex", 3, "Labrador");
        Gato gato = new Gato("Mia", 2, "Branco");

        System.out.println("CACHORRO");
        cachorro.exibirDados();
        cachorro.emitirSom();

        System.out.println("GATO");
        gato.exibirDados();
        gato.emitirSom();
    }
}
