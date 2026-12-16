public abstract class FormaGeometrica {
    public abstract double calcularArea();

    public void exibirResultado() {
        System.out.printf("Figura: %s | Área: %.2f%n",
                this.getClass().getSimpleName(), calcularArea());
    }
}

public class Circulo extends FormaGeometrica {
    private double raio;

    public Circulo(double raio) {
        this.raio = Math.max(0.0, raio);
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = Math.max(0.0, raio);
    }
}

public class Retangulo extends FormaGeometrica {
    private double base;
    private double altura;

    public Retangulo(double base, double altura) {
        this.base = Math.max(0.0, base);
        this.altura = Math.max(0.0, altura);
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = Math.max(0.0, base);
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = Math.max(0.0, altura);
    }
}

public class SistemaFormasGeometricas {
    public static void main(String[] args) {
        FormaGeometrica circulo = new Circulo(5.0);
        FormaGeometrica retangulo = new Retangulo(4.0, 6.0);

        circulo.exibirResultado();
        retangulo.exibirResultado();
    }
}
