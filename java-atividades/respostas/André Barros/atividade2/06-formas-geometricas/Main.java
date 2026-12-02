abstract class FormaGeometrica {
    public abstract double calcularArea();
    public void exibirResultado() { System.out.printf("Área: %.2f%n", calcularArea()); }
}
class Circulo extends FormaGeometrica {
    private double raio;
    public Circulo(double raio) { if (raio <= 0) throw new IllegalArgumentException("Raio deve ser positivo."); this.raio = raio; }
    @Override public double calcularArea() { return Math.PI * raio * raio; }
}
class Retangulo extends FormaGeometrica {
    private double base, altura;
    public Retangulo(double base, double altura) { if (base <= 0 || altura <= 0) throw new IllegalArgumentException("Medidas devem ser positivas."); this.base = base; this.altura = altura; }
    @Override public double calcularArea() { return base * altura; }
}
public class Main {
    public static void main(String[] args) { Circulo c = new Circulo(3); Retangulo r = new Retangulo(4, 6); c.exibirResultado(); r.exibirResultado(); }
}
