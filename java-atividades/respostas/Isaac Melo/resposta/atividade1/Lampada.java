public class Lampada {
    String cor;
    int potencia;
    boolean ligada;

    void ligar() {
        ligada = true;
    }

    void desligar() {
        ligada = false;
    }

    void mostrarEstado() {
        if (ligada) {
            System.out.println("Lâmpada " + cor + " de " + potencia + "W: ligada");
        } else {
            System.out.println("Lâmpada " + cor + " de " + potencia + "W: desligada");
        }
    }

    public static void main(String[] args) {
        Lampada lampada1 = new Lampada();
        lampada1.cor = "branca";
        lampada1.potencia = 60;
        lampada1.ligada = true;

        Lampada lampada2 = new Lampada();
        lampada2.cor = "amarela";
        lampada2.potencia = 40;
        lampada2.ligada = false;

        lampada1.mostrarEstado();
        lampada2.mostrarEstado();

        lampada1.desligar();
        lampada2.ligar();

        lampada1.mostrarEstado();
        lampada2.mostrarEstado();
    }
}