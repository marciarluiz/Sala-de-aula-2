public class Calculadora {

    // Métodos
    public double somar(double a, double b) {
        return a + b;
    }

    public double subtrair(double a, double b) {
        return a - b;
    }

    public double multiplicar(double a, double b) {
        return a * b;
    }

    // Desafio: tratamento da divisão por zero
    public double dividir(double a, double b) {
        if (b == 0) {
            System.out.println("Erro: divisão por zero não é permitida.");
            return Double.NaN;
        }
        return a / b;
    }

    // Método main
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        double a = 20;
        double b = 4;

        System.out.println("=== Calculadora ===\n");
        System.out.println("Valores: a = " + a + " e b = " + b + "\n");

        System.out.println("Soma: " + calc.somar(a, b));
        System.out.println("Subtração: " + calc.subtrair(a, b));
        System.out.println("Multiplicação: " + calc.multiplicar(a, b));
        System.out.println("Divisão: " + calc.dividir(a, b));

        System.out.println("\n=== Teste: divisão por zero ===\n");

        double resultado = calc.dividir(10, 0);
        if (Double.isNaN(resultado)) {
            System.out.println("A operação não foi realizada.");
        } else {
            System.out.println("Divisão: " + resultado);
        }
    }
}
