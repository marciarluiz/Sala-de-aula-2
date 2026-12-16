class Lampada {
    String cor;
    int potencia; // em watts
    boolean ligada;

    void ligar() {
        ligada = true;
    }

    void desligar() {
        ligada = false;
    }

    void mostrarEstado() {
        System.out.println("Lâmpada " + cor + " de " + potencia + "W está "
                + (ligada ? "LIGADA" : "DESLIGADA"));
    }
}

public class Main {
    public static void main(String[] args) {
        Lampada l1 = new Lampada();
        l1.cor = "branca"; l1.potencia = 12;
        Lampada l2 = new Lampada();
        l2.cor = "amarela"; l2.potencia = 9;

        l1.ligar();      // uma ligada
        l2.desligar();   // outra desligada

        l1.mostrarEstado();
        l2.mostrarEstado();

        System.out.println("\nInvertendo os estados:");
        l1.desligar();
        l2.ligar();
        l1.mostrarEstado();
        l2.mostrarEstado();
    }
}
