public class Lampada {
    private String cor;
    private int potencia;
    private boolean ligada;

    public Lampada(String cor, int potencia) {
        this.cor = cor;
        this.potencia = potencia;
        this.ligada = false;
    }

    public Lampada(String cor, int potencia, boolean ligada) {
        this.cor = cor;
        this.potencia = potencia;
        this.ligada = ligada;
    }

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
        }
    }

    public boolean isLigada() {
        return ligada;
    }

    public void setLigada(boolean ligada) {
        this.ligada = ligada;
    }

    public void ligar() {
        ligada = true;
        System.out.println("Lampada " + cor + " ligada.");
    }

    public void desligar() {
        ligada = false;
        System.out.println("Lampada " + cor + " desligada.");
    }

    public void mostrarEstado() {
        String estado = ligada ? "ligada" : "desligada";
        System.out.println("Lampada " + cor + " (" + potencia + "W): " + estado);
    }

    @Override
    public String toString() {
        String estado = ligada ? "ligada" : "desligada";
        return "Lampada [cor=" + cor + ", potencia=" + potencia + "W, estado=" + estado + "]";
    }
}
