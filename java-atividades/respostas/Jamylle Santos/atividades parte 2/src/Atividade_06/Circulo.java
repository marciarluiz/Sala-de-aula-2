package Atividade_06;

public class Circulo extends FormaGeometrica {

    private double raio;

    // Construtor
    public Circulo(double raio) {
        super();
        this.raio = raio;
    }

    // Getter e setter
    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    // Sobrescrita do método calcularArea
    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }
}
