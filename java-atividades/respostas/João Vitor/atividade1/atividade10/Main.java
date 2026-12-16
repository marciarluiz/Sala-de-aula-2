public class Main {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        double x = 24;
        double y = 8;

        System.out.println("Soma: 24 + 8 = " + calc.somar(x, y));
        System.out.println("Subtração: 24 - 8 = " + calc.subtrair(x, y));
        System.out.println("Multiplicação: 24 * 8 = " + calc.multiplicar(x, y));
        System.out.println("Divisão: 24 / 8 = " + calc.dividir(x, y));
        System.out.println("Divisão: 24 / 0 = " + calc.dividir(x, 0));
    }
}
