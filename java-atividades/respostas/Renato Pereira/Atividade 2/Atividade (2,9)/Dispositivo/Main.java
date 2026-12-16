package Dispositivo;
public class Main {

    public static void main(String[] args) {

        Televisao tv = new Televisao("Samsung", 5);

        Computador pc = new Computador("Dell", "Windows 11");

        System.out.println("=== TELEVISÃO ===");
        tv.ligar();
        tv.exibirEstado();
        tv.desligar();
        tv.exibirEstado();

        System.out.println("\n=== COMPUTADOR ===");
        pc.ligar();
        pc.exibirEstado();
        pc.desligar();
        pc.exibirEstado();
    }
}
