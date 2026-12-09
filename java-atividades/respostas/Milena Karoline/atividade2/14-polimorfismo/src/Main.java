public class Main {
    public static void main(String[] args) {
        // Polimorfismo: o mesmo metodo emitirSom() se comporta
        // de forma diferente em cada tipo de animal.
        Animal cachorro = new Cachorro("Rex");
        Animal gato = new Gato("Mimi");
        Animal animal = new Animal("Bicho");

        cachorro.emitirSom();
        gato.emitirSom();
        animal.emitirSom();
    }
}
