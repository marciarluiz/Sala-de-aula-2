package atividade08;

public class Lampada {
    private String cor;
    private int potencia; // em watts
    private boolean ligada;

    public Lampada(String cor, int potencia, boolean ligada) {
        this.cor = cor;
        this.potencia = potencia;
        this.ligada = ligada;
    }

    public void ligar() {
        ligada = true;
        System.out.println("Lâmpada " + cor + " ligada.");
    }

    public void desligar() {
        ligada = false;
        System.out.println("Lâmpada " + cor + " desligada.");
    }

    public void mostrarEstado() {
        System.out.println("Cor: " + cor);
        System.out.println("Potência: " + potencia + "W");
        System.out.println("Estado: " + (ligada ? "ligada" : "desligada"));
        System.out.println("-----");
    }
}
