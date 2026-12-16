public class Televisao {
    String marca;
    int volume;
    int canal;

    Televisao(String marca, int volume, int canal) {
        this.marca = marca;
        this.volume = volume;
        this.canal = canal;
    }

    void aumentarVolume() {
        if (volume < 100) {
            volume++;
            System.out.println("Volume: " + volume);
        } else {
            System.out.println("Volume já está no máximo (100)!");
        }
    }

    void diminuirVolume() {
        if (volume > 0) {
            volume--;
            System.out.println("Volume: " + volume);
        } else {
            System.out.println("Volume já está no mínimo (0)!");
        }
    }

    void mudarCanal(int novoCanal) {
        canal = novoCanal;
        System.out.println("Canal mudado para: " + canal);
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Volume: " + volume);
        System.out.println("Canal: " + canal);
        System.out.println("--------------------");
    }
}
