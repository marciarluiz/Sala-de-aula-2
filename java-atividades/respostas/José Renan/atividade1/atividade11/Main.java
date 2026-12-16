public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("LG", 35, 8);
        tv.exibirInformacoes();
        tv.aumentarVolume();
        tv.aumentarVolume();
        tv.diminuirVolume();
        tv.mudarCanal(12);
        tv.exibirInformacoes();
    }
}
