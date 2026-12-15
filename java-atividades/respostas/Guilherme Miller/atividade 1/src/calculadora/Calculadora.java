package calculadora;

public class Calculadora {
    public double a;
    public double b;

    public Calculadora(
            double a,
            double b) {
        this.a = a;
        this.b = b;
    }

    public void somar() {
        System.out.println(a + " + " + b + " = " + (a + b));
    }

    public void subtrair() {
        System.out.println(a + " - " + b + " = " + (a - b));
    }

    public void multiplicar() {
        System.out.println(a + " * " + b + " = " + (a * b));
    }

    public void dividir() {
        if (b == 0) {
            System.out.println("Divisão inválida!");
            return;
        }

        System.out.println(a + " / " + b + " = " + (a / b));
    }
}
