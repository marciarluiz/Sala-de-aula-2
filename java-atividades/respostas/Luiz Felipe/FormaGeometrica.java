package atividade2.exercicio6;

public abstract class FormaGeometrica {

    public abstract double calcularArea();

    public void exibirResultado() {
        System.out.println("Área: " + calcularArea());
    }
}
