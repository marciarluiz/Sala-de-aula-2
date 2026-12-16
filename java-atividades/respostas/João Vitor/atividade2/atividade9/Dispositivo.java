/*
 * Atividade 9 - Sistema de Dispositivos Eletrônicos
 * Autor: João Vitor Pereira Maciel
 */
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

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public boolean isLigado() {
        return ligado;
    }

    protected void setLigado(boolean ligado) {
        this.ligado = ligado;
    }

    public void ligar() {
        ligado = true;
        System.out.println("Dispositivo " + marca + " ligado.");
    }

    public void desligar() {
        ligado = false;
        System.out.println("Dispositivo " + marca + " desligado.");
    }

    public void exibirEstado() {
        System.out.println("   Estado atual: " + (ligado ? "ligado" : "desligado") + ".");
    }
}
