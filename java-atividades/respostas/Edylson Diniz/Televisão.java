public class Televisao {

    // Atributos
    private String marca;
    private int volume; // de 0 a 100
    private int canal;

    // Getters e Setters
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
        if (volume >= 0 && volume <= 100) {
            this.volume = volume;
        } else {
            System.out.println("Volume inválido. Use valores de 0 a 100.");
        }
    }

    public int getCanal() {
        return canal;
    }

    public void setCanal(int canal) {
        if (canal > 0) {
            this.canal = canal;
        } else {
            System.out.println("Canal inválido.");
        }
    }

    // Métodos
    public void aumentarVolume() {
        if (volume + 5 > 100) {
            volume = 100;
            System.out.println("Volume no máximo: " + volume);
        }
