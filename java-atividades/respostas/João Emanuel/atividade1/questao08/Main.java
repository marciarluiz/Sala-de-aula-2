public class Main {
    public static void main(String[] args) {
        Lampada a = new Lampada("Branca", 9, false);
        Lampada b = new Lampada("Amarela", 12, true);
        a.ligar(); b.desligar();
        a.mostrarEstado(); b.mostrarEstado();
    }
}
