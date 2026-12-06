public abstract class FormaGeometrica {
    public abstract double calcularArea();

    public void exibirResultado() {
        System.out.println("Área: " + calcularArea());
        System.out.println("--------------------");
    }
}
