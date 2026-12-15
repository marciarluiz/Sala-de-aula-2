public class Calculadora{
    public double numero1;
    public double numero2;

    public Calculadora(double numero1, double numero2){
        this.numero1 = numero1;
        this.numero2 = numero2;
    }

    public double somar(){
        return this.numero1 + this.numero2;
    }
    public double subtrair(){
        return this.numero1 - this.numero2;
    }
    public double dividir(){
        if(this.numero2 == 0){
            System.out.println("A divisão por 0 não pode ocorrer");
        }
        return this.numero1 / this.numero2;
    }
    public double multiplicar(){
        return this.numero1 * this.numero2;
    }
}