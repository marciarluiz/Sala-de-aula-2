public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("Samsung", 20, 5);

        tv.exibirInformacoes();
        tv.aumentarVolume();
        tv.aumentarVolume();
        tv.diminuirVolume();
        tv.mudarCanal(10);
        tv.exibirInformacoes();
    }
}
