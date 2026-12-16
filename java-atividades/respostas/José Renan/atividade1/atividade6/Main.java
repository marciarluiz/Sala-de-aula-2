public class Main {
    public static void main(String[] args) {
        Cachorro bob = new Cachorro("Bob", "Vira-lata caramelo", 4);
        Cachorro mel = new Cachorro("Mel", "Shih Tzu", 2);
        Cachorro zeus = new Cachorro("Zeus", "Pastor Alemão", 6);
        bob.exibirDados(); bob.latir(); bob.brincar();
        mel.exibirDados(); mel.latir(); mel.brincar();
        zeus.exibirDados(); zeus.latir(); zeus.brincar();
    }
}
