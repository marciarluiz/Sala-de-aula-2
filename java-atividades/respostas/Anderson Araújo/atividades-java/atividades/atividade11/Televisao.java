public class Televisao {
    String marca;
    int volume; // 0 a 100
    int canal;

    public Televisao(String marca, int volume, int canal) {
        this.marca = marca;
        this.volume = Math.max(0, Math.min(100, volume));
        this.canal = canal;
    }

    public void aumentarVolume() {
        if (volume < 100) {
            volume++;
        } else {
            System.out.println("Volume já está no máximo (100).");
        }
    }

    public void diminuirVolume() {
        if (volume > 0) {
            volume--;
        } else {
            System.out.println("Volume já está no mínimo (0).");
        }
    }

    public void mudarCanal(int novoCanal) {
        if (novoCanal < 1) {
            System.out.println("Canal inválido.");
            return;
        }
        canal = novoCanal;
    }

    public void exibirInformacoes() {
        System.out.println("TV " + marca + " | Volume: " + volume + " | Canal: " + canal);
    }

    public static void main(String[] args) {
        Televisao tv = new Televisao("LG", 98, 5);
        tv.exibirInformacoes();

        System.out.println("\nAumentando o volume 4 vezes:");
        for (int i = 0; i < 4; i++) {
            tv.aumentarVolume(); // as duas últimas devem ser bloqueadas
        }
        tv.exibirInformacoes();

        System.out.println("\nMudando para o canal 12:");
        tv.mudarCanal(12);
        tv.exibirInformacoes();

        System.out.println("\nDiminuindo o volume até o limite:");
        for (int i = 0; i < 102; i++) {
            tv.diminuirVolume(); // últimas chamadas devem ser bloqueadas
        }
        tv.exibirInformacoes();
    }
}
