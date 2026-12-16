/*
 * Atividade 6 - Área do círculo: pi vezes o raio ao quadrado.
 */
public class Circulo extends FormaGeometrica {
    private double raio;

    public Circulo(double raio) {
        super();
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * Math.pow(raio, 2);
    }

    @Override
    public void exibirResultado() {
        System.out.printf("Círculo (raio %.2f): ", raio);
        super.exibirResultado();
    }
}
