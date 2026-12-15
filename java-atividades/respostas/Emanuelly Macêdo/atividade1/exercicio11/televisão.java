package atividade1.exercicio11;

public class televisão { String marca;
    int volume;
    int canal;

    void aumentarVolume() {
        if (volume < 100) {
            volume++;
        }
    }

    void diminuirVolume() {
        if (volume > 0) {
            volume--;
        }
    }

    void mudarCanal(int novoCanal) {
        canal = novoCanal;
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Volume: " + volume);
        System.out.println("Canal: " + canal);
    }
}
    

