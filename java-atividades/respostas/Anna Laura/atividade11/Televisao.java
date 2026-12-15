package atividade11;

public class Televisao {

    String marca;
    int volume;
    int canal;

    public void aumentarVolume() {
        if (volume < 100) {
            volume++;
        } else {
            System.out.println("Volume máximo atingido!");
        }
    }

    public void diminuirVolume() {
        if (volume > 0) {
            volume--;
        } else {
            System.out.println("Volume mínimo atingido!");
        }
    }

    public void mudarCanal(int novoCanal) {
        canal = novoCanal;
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Volume: " + volume);
        System.out.println("Canal: " + canal);
    }

    public static void main(String[] args) {

        Televisao tv = new Televisao();

        tv.marca = "Samsung";
        tv.volume = 50;
        tv.canal = 10;

        tv.aumentarVolume();
        tv.aumentarVolume();
        tv.diminuirVolume();

        tv.mudarCanal(5);

        tv.exibirInformacoes();
    }
}
