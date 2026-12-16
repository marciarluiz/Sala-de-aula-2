package exercicio9;

public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("Samsung", false, 7);
        Computador pc = new Computador("Dell", false, "Windows 11");

        tv.exibirEstado();
        tv.ligar();
        tv.exibirEstado();
        tv.desligar();

        System.out.println("---");

        pc.exibirEstado();
        pc.ligar();
        pc.exibirEstado();
        pc.desligar();
    }
}