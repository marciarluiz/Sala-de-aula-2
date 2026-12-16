public abstract class FormaGeometrica {
    public abstract double calcularArea();

    public void exibirResultado() {
        System.out.printf("Area calculada: %.2f%n", calcularArea());
    }
}