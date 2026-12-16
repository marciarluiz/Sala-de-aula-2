public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("Sony", 98, 4);

        tv.exibirInformacoes();
        tv.aumentarVolume();
        tv.aumentarVolume();
        tv.aumentarVolume(); // passa do limite e é barrado
        tv.diminuirVolume();
        tv.mudarCanal(9);
        tv.exibirInformacoes();
    }
}
