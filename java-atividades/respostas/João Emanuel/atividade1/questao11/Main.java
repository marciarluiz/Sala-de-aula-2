public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("LG", 99, 5);
        tv.aumentarVolume(); tv.aumentarVolume(); tv.exibirInformacoes();
        tv.diminuirVolume(); tv.mudarCanal(12); tv.exibirInformacoes();
    }
}
