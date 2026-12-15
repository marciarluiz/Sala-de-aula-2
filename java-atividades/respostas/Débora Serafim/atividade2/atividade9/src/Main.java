public class Main {
    public static void main(String[] args) {
        Televisao televisao = new Televisao("Samsung", false, 5);
        Computador computador = new Computador("Dell", false, "Windows 11");

        televisao.exibirEstado();
        televisao.ligar();
        televisao.exibirEstado();
        televisao.desligar();
        televisao.exibirEstado();

        System.out.println();

        computador.exibirEstado();
        computador.ligar();
        computador.exibirEstado();
        computador.desligar();
        computador.exibirEstado();
    }
}