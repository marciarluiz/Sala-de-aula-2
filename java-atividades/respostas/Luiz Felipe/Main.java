package atividade2.exercicio6;

public class Main {

    public static void main(String[] args) {

        Circulo circulo = new Circulo(5);

        Retangulo retangulo = new Retangulo(10, 4);

        System.out.println("=== CÍRCULO ===");
        circulo.exibirResultado();

        System.out.println();

        System.out.println("=== RETÂNGULO ===");
        retangulo.exibirResultado();
    }
}
