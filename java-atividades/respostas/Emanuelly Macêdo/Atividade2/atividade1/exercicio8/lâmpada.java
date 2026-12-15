package atividade1.exercicio8;

public class lâmpada {String cor;
    int potencia;
    boolean ligada;

    void ligar() {
        ligada = true;
    }

    void desligar() {
        ligada = false;
    }

    void mostrarEstado() {
        System.out.println("Cor: " + cor);
        System.out.println("Potência: " + potencia);
        System.out.println("Ligada: " + ligada);
    }
}
    

