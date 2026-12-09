public abstract class FormaGeometrica {

    public FormaGeometrica() {
    }

    public abstract double calcularArea();

    public void exibirResultado() {
        System.out.println("Área: " + calcularArea());
    }
}
