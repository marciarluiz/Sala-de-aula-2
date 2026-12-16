package atividade1.exercicio10;

public class Main {
     public static void main(String[] args) {

        calculadora calculadora = new calculadora();

        System.out.println("Soma: "
                + calculadora.somar(10, 5));

        System.out.println("Subtração: "
                + calculadora.subtrair(10, 5));

        System.out.println("Multiplicação: "
                + calculadora.multiplicar(10, 5));

        System.out.println("Divisão: "
                + calculadora.dividir(10, 5));

        System.out.println("Divisão por zero: "
                + calculadora.dividir(10, 0));
    }
}

