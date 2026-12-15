package atividade8;

public class Lampada {

    String cor;
    int potencia;
    boolean ligada;

    public void ligar() {
        ligada = true;
        System.out.println("Lâmpada ligada!");
    }

    public void desligar() {
        ligada = false;
        System.out.println("Lâmpada desligada!");
    }

    public void mostrarEstado() {
        System.out.println("Cor: " + cor);
        System.out.println("Potência: " + potencia + "W");
        System.out.println("Ligada: " + ligada);
    }

    public static void main(String[] args) {

        Lampada lampada1 = new Lampada();
        lampada1.cor = "Branca";
        lampada1.potencia = 15;
        lampada1.ligada = true;

        Lampada lampada2 = new Lampada();
        lampada2.cor = "Amarela";
        lampada2.potencia = 20;
        lampada2.ligada = false;

        lampada1.mostrarEstado();
        System.out.println();

        lampada2.mostrarEstado();
    }
}