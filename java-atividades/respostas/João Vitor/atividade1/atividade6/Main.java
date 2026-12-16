public class Main {
    public static void main(String[] args) {
        Cachorro[] cachorros = {
            new Cachorro("Nina", "Golden Retriever", 1),
            new Cachorro("Fred", "Dachshund", 7),
            new Cachorro("Amora", "Border Collie", 2)
        };

        for (Cachorro cachorro : cachorros) {
            cachorro.exibirDados();
            cachorro.latir();
            cachorro.brincar();
            System.out.println();
        }
    }
}
