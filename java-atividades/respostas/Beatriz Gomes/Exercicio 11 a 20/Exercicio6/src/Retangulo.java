public class Retangulo extends FormaGeometrica {
    private double base;
    private double altura;

    public Retangulo(double base, double altura) {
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
        System.out.println("=== RETANGULO ===");
        System.out.println("Base:" + base);
        System.out.println("Altura:" + altura);
        System.out.println("Area:" + calcularArea());
    }
    
    
}
