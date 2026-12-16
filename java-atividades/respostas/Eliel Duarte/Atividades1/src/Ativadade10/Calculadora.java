package Ativadade10;

public class Calculadora {

    private double a;
    private double b;

    public Calculadora(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public double somar() {
        return this.a + this.b;
    }

    public double subtrair() {
        return this.a - this.b;
    }

    public double multiplicar() {
        return this.a * this.b;
    }

    public double dividir() {
        if (this.b == 0) {
            throw new ArithmeticException("Erro: não pode dividir por zero");
        }
        return this.a / this.b;
    }
}