package atividade06;

public abstract class FormaGeometrica {

    public abstract double calcularArea();

    public void exibirResultado() {
        System.out.printf("%s - Area: %.2f%n", getClass().getSimpleName(), calcularArea());
    }
}
