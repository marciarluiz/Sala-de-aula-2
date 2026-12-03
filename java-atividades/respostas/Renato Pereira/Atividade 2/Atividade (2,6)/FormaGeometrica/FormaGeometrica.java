package FormaGeometrica;
public abstract class FormaGeometrica {

    public abstract double calcularArea();

    public void exibirResultado() {
        System.out.println("Área da figura: " + calcularArea());
    }
}
