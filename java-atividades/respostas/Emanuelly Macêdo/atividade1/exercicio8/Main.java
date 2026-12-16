package atividade1.exercicio8;

public class Main {
     public static void main(String[] args) {

        lâmpada lampada1 = new lâmpada();
        lâmpada lampada2 = new lâmpada();

        lampada1.cor = "Branca";
        lampada1.potencia = 12;

        lampada2.cor = "Amarela";
        lampada2.potencia = 15;

        lampada1.ligar();
        lampada2.desligar();

        lampada1.mostrarEstado();
        lampada2.mostrarEstado();
    }
}

