public abstract class FormaGeometrica {
    public abstract double calcularArea();

    public void exibirResultado() {
        System.out.println(getClass().getSimpleName() + " - Área: " + calcularArea());
    }
}
