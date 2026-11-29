package atividadee2;

public class Main {
    
    public static void main(String[] args) {
        // Criando um objeto Cachorro
        Cachorro cachorro = new Cachorro("Aragão", 12, "Labrador");

        // Criando um objeto Gato
        Gato gato = new Gato("Rany", 2, "Branca");

        // Exibindo informações do cachorro
        System.out.println("=== DADOS DOCACHORRO ===");
        cachorro.padDados();
        System.out.println("Raça: " + cachorro.getRaca());
        cachorro.emitirSom();

        System.out.println();

        // Exibindo informações do gato
        System.out.println("=== DADOS DOGATO ===");
        gato.padDados();
        System.out.println("Cor: " + gato.getCor());
        gato.emitirSom();
    }
    
}
