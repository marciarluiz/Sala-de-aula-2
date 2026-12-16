public class Circulo extends FormaGemetrica {
    
    private double raio;

    public Circulo(double raio){
        this.raio = raio;
    }

    @Override 
    public double calcularArea(){
        return Math.PI * Math.pow(raio, 2);
    }

    public void exibirResultado(){

        double area = calcularArea();
        System.out.println("Area do circulo : " + area);
    }
}
