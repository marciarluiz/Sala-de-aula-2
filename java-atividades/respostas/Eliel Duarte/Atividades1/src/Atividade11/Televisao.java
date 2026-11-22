package Atividade11;

public class Televisao {
    private String marca;
    private int volume;
    private int canal;

    public Televisao(String marca, int volume, int canal) {
        this.marca = marca;
        this.volume = volume;
        this.canal = canal;
    }


    public int aumentarVolume() {
        if (this.volume < 100) {
            this.volume++;
        }
        return this.volume;

    }

    public int diminuirVolume() {

        if (this.volume > 0) {
            this.volume--;
        }
        return this.volume;
    }

    public int mudarCanal(int novoCanal) {
        if (novoCanal > 0) {
            this.canal = novoCanal;
        }
        return this.canal;
    }

    public String exibirInformacoes() {
        return "Televisao{" +
                "marca='" + marca + '\'' +
                ", volume=" + this.volume +
                ", canal=" + this.canal +
                '}';
    }
}