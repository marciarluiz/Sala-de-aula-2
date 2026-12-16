public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("LG", 12);
        Computador pc = new Computador("Lenovo", "Ubuntu 24.04");
        tv.ligar(); tv.exibirEstado(); tv.desligar(); tv.exibirEstado();
        pc.ligar(); pc.exibirEstado(); pc.desligar(); pc.exibirEstado();
    }
}
