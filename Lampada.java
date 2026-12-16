package atividade08;

public class Lampada {
    String cor;
    int potencia; // em watts
    boolean ligada;

    void ligar() {
        ligada = true;
    }

    void desligar() {
        ligada = false;
    }

    void mostrarEstado() {
        System.out.println("Cor: " + cor);
        System.out.println("Potência: " + potencia + "W");
        System.out.println("Estado: " + (ligada ? "Ligada" : "Desligada"));
        System.out.println("--------------------");
    }
}
