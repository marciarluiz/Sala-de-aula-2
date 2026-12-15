package atividadee6;

public abstract class FormaGeometrica {

    // Método abstrato
    public abstract double calcularArea();

    // Método para exibir o resultado
    public void exibirResultado() {
        System.out.println("Área: " + calcularArea());
    }
}
