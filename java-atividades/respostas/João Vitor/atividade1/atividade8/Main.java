public class Main {
    public static void main(String[] args) {
        Lampada quarto = new Lampada("Roxa", 15, false);
        Lampada sala = new Lampada("Vermelha", 25, true);

        quarto.mostrarEstado();
        sala.mostrarEstado();

        quarto.ligar();
        sala.desligar();

        quarto.mostrarEstado();
        sala.mostrarEstado();
    }
}
