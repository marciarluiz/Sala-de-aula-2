public class Calculadora {
    public double somar(double a, double b) { return a + b; }
    public double subtrair(double a, double b) { return a - b; }
    public double multiplicar(double a, double b) { return a * b; }
    public double dividir(double a, double b) {
        if (b == 0) throw new IllegalArgumentException("Não é possível dividir por zero.");
        return a / b;
    }
    public static void main(String[] args) {
        Calculadora c = new Calculadora();
        System.out.println("Soma: " + c.somar(8, 4));
        System.out.println("Subtração: " + c.subtrair(8, 4));
        System.out.println("Multiplicação: " + c.multiplicar(8, 4));
        System.out.println("Divisão: " + c.dividir(8, 4));
        try { c.dividir(8, 0); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }
}
