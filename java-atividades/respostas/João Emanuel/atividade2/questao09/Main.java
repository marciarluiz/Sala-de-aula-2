public class Main {
    public static void main(String[] args) {
        Televisao t = new Televisao("LG", false, 12);
        Computador c = new Computador("Dell", false, "Linux");
        t.ligar(); t.exibirEstado(); t.desligar(); t.exibirEstado();
        c.ligar(); c.exibirEstado(); c.desligar(); c.exibirEstado();
    }
}
