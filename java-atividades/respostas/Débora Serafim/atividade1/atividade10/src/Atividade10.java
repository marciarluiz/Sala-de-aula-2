class Calculadora {

    double somar(double a, double b) {
        return a + b;
    }

    double subtrair(double a, double b) {
        return a - b;
    }

    double multiplicar(double a, double b) {
        return a * b;
    }

    double dividir(double a, double b) {
        // Desafio: impede a divisão quando o divisor é zero
        if (b == 0) {
            System.out.println("Erro: não é possível dividir por zero.");
            return 0;
        }
        return a / b;
    }
}

public class Atividade10 {
    public static void main(String[] args) {
        // 2. Cria o objeto da classe Calculadora
        Calculadora calc = new Calculadora();

        double a = 10;
        double b = 5;

        // 3 e 4. Realiza as operações e exibe os resultados
        System.out.println("Números: " + a + " e " + b);
        System.out.println("Soma: " + calc.somar(a, b));
        System.out.println("Subtração: " + calc.subtrair(a, b));
        System.out.println("Multiplicação: " + calc.multiplicar(a, b));
        System.out.println("Divisão: " + calc.dividir(a, b));

        // Desafio: teste da divisão por zero
        System.out.println("-----------------------------");
        System.out.println("Testando divisão por zero:");
        calc.dividir(10, 0);
    }
}