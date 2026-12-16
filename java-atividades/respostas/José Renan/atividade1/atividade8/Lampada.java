public class Lampada {
    private String cor;
    private int potencia;
    private boolean ligada;

    public Lampada(String cor, int potencia, boolean ligada) {
        this.cor = cor;
        this.potencia = potencia;
        this.ligada = ligada;
    }

    public void ligar() {
        ligada = true;
        System.out.println("A lâmpada " + cor.toLowerCase() + " acendeu.");
    }

    public void desligar() {
        ligada = false;
        System.out.println("A lâmpada " + cor.toLowerCase() + " apagou.");
    }

    public void mostrarEstado() {
        System.out.printf("Lâmpada %s de %dW: %s%n", cor, potencia, ligada ? "acesa" : "apagada");
    }
}
