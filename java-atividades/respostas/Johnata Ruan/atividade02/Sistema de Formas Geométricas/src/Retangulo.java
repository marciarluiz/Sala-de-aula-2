public class Retangulo extends FormaGemetrica{

    private double base;
    private double altura;

    public Retangulo(double altura, double base){
        this.altura = altura;
        this.base = base;
    }

    @Override 
    public double calcularArea(){
        return base * altura;
    }

    public void exibirResultado(){

        double area = calcularArea();
        System.out.println("Area do Retangulo : " + area);
    }
}
