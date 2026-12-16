public class Main {
    public static void main(String[] args) {
        Lampada lampada1 = new Lampada("branca", 60, true);
        Lampada lampada2 = new Lampada("amarela", 40, false);

        Interruptor interruptor1 = new Interruptor(1, lampada1);
        Interruptor interruptor2 = new Interruptor(2, lampada2);

        Comodo sala = new Comodo("Sala de estar");
        sala.adicionarLampada(lampada1);
        sala.adicionarLampada(lampada2);

        System.out.println("=== Lampada Inteligente ===");
        sala.mostrarComodo();

        System.out.println("--- Usando os interruptores ---");
        interruptor2.ligarLampada();
        interruptor1.desligarLampada();

        System.out.println("--- Estado final ---");
        sala.mostrarComodo();
    }
}
