public class Televisao {
    String marca;
    int volume;
    int canal;

    void aumentarVolume() {
        volume = volume + 10;
        if (volume > 100) {
            volume = 100;
            System.out.println("Volume máximo atingido!");
        }
    }

    void diminuirVolume() {
        volume = volume - 10;
        if (volume < 0) {
            volume = 0;
            System.out.println("Volume mínimo atingido!");
        }
    }

    void mudarCanal(int novoCanal) {
        canal = novoCanal;
    }

    void exibirInformacoes() {
        System.out.println(marca + " - volume: " + volume + " - canal: " + canal);
    }

    public static void main(String[] args) {
        Televisao tv = new Televisao();
        tv.marca = "Samsung";
        tv.volume = 90;
        tv.canal = 3;

        tv.exibirInformacoes();
        tv.aumentarVolume();
        tv.exibirInformacoes();
        tv.aumentarVolume();
        tv.exibirInformacoes();

        tv.mudarCanal(12);
        tv.exibirInformacoes();

        tv.volume = 10;
        tv.diminuirVolume();
        tv.diminuirVolume();
        tv.exibirInformacoes();
    }
}