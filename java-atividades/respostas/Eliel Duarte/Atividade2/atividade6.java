// ===== Main.java =====
class Main {
    public static void main(String[] args) {
        Circulo circulo = new Circulo(5.0);
        Retangulo retangulo = new Retangulo(4.0, 6.0);

        circulo.exibirResultado();
        System.out.println();
        retangulo.exibirResultado();
    }
}

// ===== FormaGeometrica.java =====
abstract class FormaGeometrica {

    public abstract double calcularArea();

    public void exibirResultado() {
        System.out.println("Área: " + String.format("%.2f", calcularArea()));
    }
}

// ===== Circulo.java =====
class Circulo extends FormaGeometrica {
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
        return Math.PI * raio * raio;
    }

    @Override
    public void exibirResultado() {
        System.out.println("Círculo de raio " + raio);
        super.exibirResultado();
    }
}

// ===== Retangulo.java =====
class Retangulo extends FormaGeometrica {
    private double base;
    private double altura;

    public Retangulo(double base, double altura) {
        super();
        this.base = base;
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }

    @Override
    public void exibirResultado() {
        System.out.println("Retângulo de base " + base + " e altura " + altura);
        super.exibirResultado();
    }
}
