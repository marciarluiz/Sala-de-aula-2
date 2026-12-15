public class Lampada {
    private String cor;
    private int potencia;
    private boolean ligada;

    public Lampada(String cor, int potencia, boolean ligada) {
        this.cor = cor;
        this.potencia = potencia;
        this.ligada = ligada;
    }

    public void ligar() { ligada = true; }

    public void desligar() { ligada = false; }

    public void mostrarEstado() { System.out.println("cor: " + cor + " | " + "potencia: " + potencia + " | " + "ligada: " + ligada); }
}
