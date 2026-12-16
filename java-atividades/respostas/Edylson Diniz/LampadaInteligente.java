public class Lampada {

    // Atributos
    private String cor;
    private int potencia; // em watts
    private boolean ligada;

    // Getters e Setters
    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        if (potencia > 0) {
            this.potencia = potencia;
        } else {
            System.out.println("Potência inválida.");
        }
    }

    public boolean isLigada() {
        return ligada;
    }

    // Métodos
    public void ligar() {
        if (ligada) {
            System.out.println("A lâmpada " + cor + " já está ligada.");
        } else {
            ligada = true;
            System.out.println("A lâmpada " + cor + " foi ligada.");
        }
    }

    public void desligar() {
        if (!ligada) {
            System.out.println("A lâmpada " + cor + " já está
