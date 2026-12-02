public class Lampada {
    private String cor;
    private int potencia;
    private boolean ligada;
    public Lampada(String cor, int potencia, boolean ligada) { this.cor = cor; this.potencia = potencia; this.ligada = ligada; }
    public void ligar() { ligada = true; }
    public void desligar() { ligada = false; }
    public void mostrarEstado() { System.out.printf("Lâmpada %s, %d W — %s%n", cor, potencia, ligada ? "ligada" : "desligada"); }
    public static void main(String[] args) {
        Lampada l1 = new Lampada("branca", 12, true);
        Lampada l2 = new Lampada("amarela", 9, false);
        l1.mostrarEstado(); l2.mostrarEstado(); l2.ligar(); l2.mostrarEstado();
    }
}
