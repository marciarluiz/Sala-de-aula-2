package Atividade_06;

public class Retangulo extends FormaGeometrica {

    private double base;
    private double altura;

    // Construtor
    public Retangulo(double base, double altura) {
        super();
        this.base = base;
        this.altura = altura;
    }

    // Getters e setters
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

    // Sobrescrita do método calcularArea
    @Override
    public double calcularArea() {
        return base * altura;
    }
}
