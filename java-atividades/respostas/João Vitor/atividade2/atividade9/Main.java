/*
 * Atividade 9 - Ligando e desligando a TV e o computador.
 */
public class Main {
    public static void main(String[] args) {
        Televisao televisao = new Televisao("Philips", 8);
        Computador computador = new Computador("Acer", "Linux Mint");

        televisao.ligar();
        televisao.exibirEstado();
        televisao.desligar();
        televisao.exibirEstado();

        computador.ligar();
        computador.exibirEstado();
        computador.desligar();
        computador.exibirEstado();
    }
}
