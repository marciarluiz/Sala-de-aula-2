package exercicio6;

public abstract class FormaGeometrica {
    public abstract double calcularArea();

    public void exibirResultado() {
        System.out.printf("Área calculada: %.2f%n", calcularArea());
    }
}