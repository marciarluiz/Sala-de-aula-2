public class Main {
    public static void main(String[] args) {
        // Criando os objetos individualmente, sem vetores ou listas
        Televisao tv = new Televisao("Samsung", 5);
        Computador pc = new Computador("Dell", "Windows 11");

        System.out.println("=== TESTANDO A TELEVISÃO ===");
        tv.exibirEstado();
        System.out.println();
        tv.ligar();
        System.out.println();
        tv.exibirEstado();
        System.out.println();
        tv.desligar();

        System.out.println("\n===========================\n");

        System.out.println("=== TESTANDO O COMPUTADOR ===");
        pc.exibirEstado();
        System.out.println();
        pc.ligar();
        System.out.println();
        pc.exibirEstado();
        System.out.println();
        pc.desligar();
    }
}
