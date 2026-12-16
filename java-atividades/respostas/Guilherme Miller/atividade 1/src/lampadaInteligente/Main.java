package lampadaInteligente;

public class Main {
    public static void main(String[] args) {
        Lampada l1 = new Lampada("Amarela", 12, false);
        Lampada l2 = new Lampada("Verde", 10, true);

        l1.desligar();
        l2.ligar();

        l1.mostrarEstado();
        l2.mostrarEstado();
    }
}
