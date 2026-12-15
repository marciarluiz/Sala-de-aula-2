package Atividade_06;

public abstract class FormaGeometrica {

    // Método abstrato
    public abstract double calcularArea();

    // Método para exibir o resultado
    public void exibirResultado() {
        System.out.printf("Área: %.2f%n", calcularArea());
    }
}
