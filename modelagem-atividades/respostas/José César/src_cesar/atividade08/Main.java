package atividade08;

public class Main {
    public static void main(String[] args) {
        Lampada lampada1 = new Lampada("branca", 60, true);   // ligada
        Lampada lampada2 = new Lampada("amarela", 40, false); // desligada

        lampada1.mostrarEstado();
        lampada2.mostrarEstado();

        // Demonstração dos métodos
        lampada1.desligar();
        lampada2.ligar();

        lampada1.mostrarEstado();
        lampada2.mostrarEstado();
    }
}
