package atividadee6;

public class Circulo extends FormaGeometrica {

    // Atributo
    private double raio;

    // Construtor
    public Circulo(double raio) {
        this.raio = raio;
    }

    // Getter e Setter
    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    // Sobrescrevendo calcularArea()
    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    // Sobrescrevendo exibirResultado()
    @Override
    public void exibirResultado() {
        System.out.println("Área do círculo: " + calcularArea());
    }
}