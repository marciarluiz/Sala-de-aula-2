public class Televisao {
    private String marca;
    private int volume;
    private int canal;

    public Televisao(String marca, int volume, int canal) {
        this.marca = marca;
        setVolume(volume);
        setCanal(canal);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        if (volume < 0) {
            this.volume = 0;
        } else if (volume > 100) {
            this.volume = 100;
        } else {
            this.volume = volume;
        }
    }

    public int getCanal() {
        return canal;
    }

    public void setCanal(int canal) {
        if (canal >= 1) {
            this.canal = canal;
        }
    }

    public void aumentarVolume() {
        if (volume < 100) {
            volume++;
        }
        System.out.println("Volume: " + volume);
    }

    public void diminuirVolume() {
        if (volume > 0) {
            volume--;
        }
        System.out.println("Volume: " + volume);
    }

    public void mudarCanal(int novoCanal) {
        if (novoCanal >= 1) {
            canal = novoCanal;
            System.out.println("Canal alterado para " + canal + ".");
        } else {
            System.out.println("Canal invalido: " + novoCanal + ".");
        }
    }

    public void mostrarEstado() {
        System.out.println("Televisao " + marca + " - volume " + volume + ", canal " + canal);
    }

    @Override
    public String toString() {
        return "Televisao [marca=" + marca + ", volume=" + volume + ", canal=" + canal + "]";
    }
}
