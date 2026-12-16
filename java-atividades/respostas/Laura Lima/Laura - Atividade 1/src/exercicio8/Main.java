package exercicio8;
public class Main {
    public static void main(String[] args) {
        Lampada l1 = new Lampada();
        l1.cor = "Branca Fria";
        l1.potencia = 15;
        l1.ligar();

        Lampada l2 = new Lampada();
        l2.cor = "Amarela Quente";
        l2.potencia = 9;
        l2.desligar();

        l1.mostrarEstado();
        l2.mostrarEstado();
    }
}