package atividade09;

public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("LG", true, 12);
        Computador pc = new Computador("Lenovo", true, "Ubuntu Linux");

        tv.exibirEstado();
        tv.ligar();
        tv.exibirEstado();
        tv.desligar();
        tv.exibirEstado();

        System.out.println();

        pc.exibirEstado();
        pc.ligar();
        pc.exibirEstado();
        pc.desligar();
        pc.exibirEstado();
    }
}