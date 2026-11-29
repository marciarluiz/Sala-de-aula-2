public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Rex", 3 ,"Labrador");
        Gato gato = new Gato("Mel", 2 ,"Preta");

        System.out.println("=== Dados do Cachorro ===");
        cachorro.exibirDados();

        System.out.println("\n=== Dados do Gato ===");
        gato.exibirDados();
    }
}
