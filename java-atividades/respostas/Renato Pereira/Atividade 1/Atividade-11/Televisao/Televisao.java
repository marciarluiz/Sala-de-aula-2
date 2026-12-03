package Televisao;
public class Televisao {
    String marca;
    int volume;
    int canal;

    // Construtor
    public Televisao(String marca, int volume, int canal) {
        this.marca = marca;

        if (volume >= 0 && volume <= 100) {
            this.volume = volume;
        } else {
            this.volume = 0;
        }

        this.canal = canal;
    }

    // Método para aumentar o volume
    public void aumentarVolume() {
        if (volume < 100) {
            volume++;
        } else {
            System.out.println("Volume máximo atingido!");
        }
    }

    // Método para diminuir o volume
    public void diminuirVolume() {
        if (volume > 0) {
            volume--;
        } else {
            System.out.println("Volume mínimo atingido!");
        }
    }

    // Método para mudar de canal
    public void mudarCanal(int novoCanal) {
        canal = novoCanal;
    }

    // Método para mostrar as informações
    public void mostrarInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Volume: " + volume);
        System.out.println("Canal: " + canal);
        System.out.println("----------------------");
    }
}
