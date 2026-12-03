package Calculadora;
public class Main {
    public static void main(String[] args) {

        // Criando um objeto da classe Calculadora
        Calculadora calc = new Calculadora();

        // Definindo os números
        double num1 = 20;
        double num2 = 5;

        // Realizando as operações
        System.out.println("Soma: " + calc.somar(num1, num2));

        System.out.println("Subtração: " + calc.subtrair(num1, num2));

        System.out.println("Multiplicação: " + calc.multiplicar(num1, num2));

        System.out.println("Divisão: " + calc.dividir(num1, num2));

        // Testando a divisão por zero
        System.out.println("Teste de divisão por zero:");
        calc.dividir(num1, 0);
    }
}
