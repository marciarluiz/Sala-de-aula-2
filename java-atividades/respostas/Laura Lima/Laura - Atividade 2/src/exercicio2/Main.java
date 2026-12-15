package exercicio2;

public class Main {
    public static void main(String[] args) {
        Cachorro c = new Cachorro("Rex", 3, "Labrador");
        Gato g = new Gato("Mingau", 2, "Branco");

        c.exibirDados();
        c.emitirSom();

        System.out.println("---");

        g.exibirDados();
        g.emitirSom();
    }
}