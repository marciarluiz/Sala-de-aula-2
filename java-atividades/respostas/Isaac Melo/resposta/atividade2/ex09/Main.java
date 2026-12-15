package ex09;

public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("Samsung", 5);
        Computador pc = new Computador("Dell", "Windows 11");

        tv.exibirEstado();
        tv.ligar();
        tv.exibirEstado();
        tv.desligar();
        tv.exibirEstado();

        pc.exibirEstado();
        pc.ligar();
        pc.exibirEstado();
        pc.desligar();
    }
}