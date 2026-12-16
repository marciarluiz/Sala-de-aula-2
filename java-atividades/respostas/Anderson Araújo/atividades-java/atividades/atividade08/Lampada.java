public class Lampada {
    String cor;
    int potencia; // em watts
    boolean ligada;

    public Lampada(String cor, int potencia) {
        this.cor = cor;
        this.potencia = potencia;
        this.ligada = false;
    }

    public void ligar() {
        ligada = true;
    }

    public void desligar() {
        ligada = false;
    }

    public void mostrarEstado() {
        System.out.println("Lâmpada " + cor + " de " + potencia + "W está "
                + (ligada ? "LIGADA" : "DESLIGADA") + ".");
    }

    public static void main(String[] args) {
        Lampada l1 = new Lampada("branca", 12);
        Lampada l2 = new Lampada("amarela", 40);

        l1.ligar();     // l1 ligada
        l2.desligar();  // l2 desligada

        l1.mostrarEstado();
        l2.mostrarEstado();

        System.out.println("\nInvertendo os estados:");
        l1.desligar();
        l2.ligar();
        l1.mostrarEstado();
        l2.mostrarEstado();
    }
}
