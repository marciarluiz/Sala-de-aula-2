public class Lampada {
    String cor;
    int potencia;
    boolean ligada;

    Lampada(String cor, int potencia, boolean ligada) {
        this.cor = cor;
        this.potencia = potencia;
        this.ligada = ligada;
    }

    void ligar() {
        ligada = true;
        System.out.println("Lâmpada " + cor + " ligada!");
    }

    void desligar() {
        ligada = false;
        System.out.println("Lâmpada " + cor + " desligada!");
    }

    void mostrarEstado() {
        System.out.println("Cor: " + cor);
        System.out.println("Potência: " + potencia + "W");
        System.out.println("Estado: " + (ligada ? "Ligada" : "Desligada"));
        System.out.println("--------------------");
    }
}
