package Lampada;

public 
public class Main{
    public static void main(String[] args) {

        // Criando dois objetos da classe Lampada
        Lampada lampada1 = new Lampada("Branca", 15, true);
        Lampada lampada2 = new Lampada("Amarela", 9, false);

        // Mostrando o estado das lâmpadas
        System.out.println("LÂMPADA 1:");
        lampada1.mostrarEstado();

        System.out.println("LÂMPADA 2:");
        lampada2.mostrarEstado();
    }
}
 
