package ex06;

public class Circulo extends FormaGeometrica {
    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * Math.pow(raio, 2);
    }

    @Override
    public void exibirResultado() {
        System.out.print("Círculo com raio " + raio + " -> ");
        super.exibirResultado();
    }
}