// Atividade 10 - calculadora com as quatro operações básicas
public class Calculadora {

    double somar(double a, double b) {
        return a + b;
    }

    double subtrair(double a, double b) {
        return a - b;
    }

    double multiplicar(double a, double b) {
        return a * b;
    }

    // Dividir por zero não é permitido: avisa e devolve zero
    double dividir(double a, double b) {
        if (b == 0) {
            System.out.println("Operação inválida: não existe divisão por zero.");
            return 0;
        }
        return a / b;
    }
}
