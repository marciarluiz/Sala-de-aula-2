public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro();
        cachorro.emitirSom();

        Dono dono = new Dono("Ana", cachorro);
        dono.chamarCachorro();
    }
}
