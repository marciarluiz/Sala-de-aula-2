public class Main {
    public static void main(String[] args) {
        Celular pixel = new Celular("Google", "Pixel 8", 58);
        Celular zenfone = new Celular("Asus", "Zenfone 10", 27);

        pixel.ligar();
        pixel.exibirInformacoes();

        zenfone.ligar();
        zenfone.exibirInformacoes();
        zenfone.carregarBateria();
        zenfone.exibirInformacoes();
    }
}
