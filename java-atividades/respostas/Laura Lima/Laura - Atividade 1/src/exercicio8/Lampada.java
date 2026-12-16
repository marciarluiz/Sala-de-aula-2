package exercicio8;
public class Lampada {
    String cor;
    int potencia;
    boolean ligada;

    public void ligar() {
        ligada = true;
    }

    public void desligar() {
        ligada = false;
    }

    public void mostrarEstado() {
        String estado = ligada ? "Ligada" : "Desligada";
        System.out.println("Lâmpada " + cor + " (" + potencia + "W) -> Estado: " + estado);
    }
}