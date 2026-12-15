public class Main {
    public static void main(String[] args) {
        Animal animal = new Cachorro(); // Referência da superclasse, objeto da subclasse
        animal.emitirSom(); // Saída: Au au!
    }
}