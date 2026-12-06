public class Main {
    public static void main(String[] args) {
        Lampada l1 = new Lampada("Branca", 60, true);
        Lampada l2 = new Lampada("Amarela", 40, false);

        l1.mostrarEstado();
        l2.mostrarEstado();

        l2.ligar();
        l1.desligar();

        l1.mostrarEstado();
        l2.mostrarEstado();
    }
}
