package atividadee6;

public class Retangulo extends FormaGeometrica {

    // Atributos
    private double base;
    private double altura;

    // Construtor
    public Retangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    // Getters e Setters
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

    // Sobrescrevendo calcularArea()
    @Override
    public double calcularArea() {
        return base * altura;
    }

    // Sobrescrevendo exibirResultado()
    @Override
    public void exibirResultado() {
        System.out.println("Área do retângulo: " + calcularArea());
    }
}