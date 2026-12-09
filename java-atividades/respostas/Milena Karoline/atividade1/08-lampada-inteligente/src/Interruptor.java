public class Interruptor {
    private int numero;
    private Lampada lampada;

    public Interruptor(int numero, Lampada lampada) {
        this.numero = numero;
        this.lampada = lampada;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Lampada getLampada() {
        return lampada;
    }

    public void setLampada(Lampada lampada) {
        this.lampada = lampada;
    }

    public void ligarLampada() {
        System.out.println("Interruptor " + numero + ": ligando a lampada.");
        lampada.ligar();
    }

    public void desligarLampada() {
        System.out.println("Interruptor " + numero + ": desligando a lampada.");
        lampada.desligar();
    }

    public void alternar() {
        if (lampada.isLigada()) {
            desligarLampada();
        } else {
            ligarLampada();
        }
    }

    @Override
    public String toString() {
        return "Interruptor [numero=" + numero + ", lampada=" + lampada + "]";
    }
}
