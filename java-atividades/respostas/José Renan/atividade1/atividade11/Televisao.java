public class Televisao {
    private String marca;
    private int volume;
    private int canal;

    public Televisao(String marca, int volume, int canal) {
        this.marca = marca;
        this.volume = Math.max(0, Math.min(100, volume));
        this.canal = canal;
    }

    public void aumentarVolume() {
        if (volume < 100) {
            volume++;
            System.out.println("Volume agora em " + volume);
        } else {
            System.out.println("Volume já está em 100, o limite máximo.");
        }
    }

    public void diminuirVolume() {
        if (volume > 0) {
            volume--;
            System.out.println("Volume agora em " + volume);
        } else {
            System.out.println("Volume já está em 0, o limite mínimo.");
        }
    }

    public void mudarCanal(int novoCanal) {
        canal = novoCanal;
        System.out.println("Passou para o canal " + canal);
    }

    public void exibirInformacoes() {
        System.out.printf("TV %s | canal %d | volume %d%n", marca, canal, volume);
    }
}
