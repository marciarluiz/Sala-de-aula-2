public class Main {
    public static void main(String[] args) {
        Lampada azul = new Lampada("Azul", 9, false);
        Lampada verde = new Lampada("Verde", 12, true);
        azul.mostrarEstado();
        verde.mostrarEstado();
        azul.ligar();
        verde.desligar();
        azul.mostrarEstado();
        verde.mostrarEstado();
    }
}
