package ex09;

public class Dispositivo {
    private String marca;
    private boolean ligado;

    public Dispositivo(String marca) {
        this.marca = marca;
        this.ligado = false;
    }

    public String getMarca() {
        return marca;
    }

    public boolean isLigado() {
        return ligado;
    }

    public void ligar() {
        ligado = true;
        System.out.println(marca + " ligado.");
    }

    public void desligar() {
        ligado = false;
        System.out.println(marca + " desligado.");
    }

    public void exibirEstado() {
        System.out.println("Marca: " + marca + " | ligado: " + ligado);
    }
}