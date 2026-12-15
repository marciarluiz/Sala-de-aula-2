package lampadaInteligente;

public class Lampada {
    public String cor;
    public int potencia;
    public boolean ligado;

    public Lampada(
            String cor,
            int potencia,
            boolean ligado) {

        this.cor = cor;
        this.potencia = potencia;
        this.ligado = ligado;
    }

    public void ligar() {
        ligado = true;
    }

    public void desligar() {
        ligado = false;
    }

    public void mostrarEstado() {
        System.out.println("===== Mostrar lâmpada =====");
        System.out.println("Cor: " + cor);
        System.out.println("Potencia: " + potencia + "v");
        System.out.println("ligado? " + (ligado ? "Sim" : "Não"));
        System.out.println();
    }
}
