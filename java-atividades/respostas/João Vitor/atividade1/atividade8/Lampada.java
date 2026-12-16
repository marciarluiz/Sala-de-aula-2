// Atividade 8 - lâmpada que acende e apaga
public class Lampada {
    String cor;
    int potencia;
    boolean ligada;

    Lampada(String cor, int potencia, boolean ligada) {
        this.cor = cor;
        this.potencia = potencia;
        this.ligada = ligada;
    }

    void ligar() {
        ligada = true;
        System.out.println("A lâmpada " + cor.toLowerCase() + " acendeu.");
    }

    void desligar() {
        ligada = false;
        System.out.println("A lâmpada " + cor.toLowerCase() + " apagou.");
    }

    void mostrarEstado() {
        System.out.printf("Lâmpada %s de %dW: %s%n", cor, potencia,
                ligada ? "acesa" : "apagada");
    }
}
