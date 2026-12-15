package atividade10;

public class Calculadora {

    public double somar(double a, double b) {
        return a + b;
    }

    public double subtrair(double a, double b) {
        return a - b;
    }

    public double multiplicar(double a, double b) {
        return a * b;
    }

    // Desafio: se o divisor for zero, a divisão não é realizada
    // e o método retorna NaN (Not a Number).
    public double dividir(double a, double b) {
        if (b == 0) {
            System.out.println("Erro: não é possível dividir por zero.");
            return Double.NaN;
        }
        return a / b;
    }
}
