// Atividade 11 - televisão com volume entre 0 e 100
public class Televisao {
    String marca;
    int volume;
    int canal;

    Televisao(String marca, int volume, int canal) {
        this.marca = marca;
        this.volume = Math.max(0, Math.min(100, volume));
        this.canal = canal;
    }

    void aumentarVolume() {
        if (volume < 100) {
            volume++;
            System.out.println("Volume subiu para " + volume + ".");
        } else {
            System.out.println("Volume já está no máximo permitido (100).");
        }
    }

    void diminuirVolume() {
        if (volume > 0) {
            volume--;
            System.out.println("Volume desceu para " + volume + ".");
        } else {
            System.out.println("Volume já está no mínimo permitido (0).");
        }
    }

    void mudarCanal(int novoCanal) {
        canal = novoCanal;
        System.out.println("Agora você está assistindo ao canal " + canal + ".");
    }

    void exibirInformacoes() {
        System.out.printf("TV %s | canal %d | volume %d%n", marca, canal, volume);
    }
}
