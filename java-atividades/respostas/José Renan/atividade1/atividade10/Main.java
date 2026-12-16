public class Main {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        System.out.println("18 + 6 = " + calculadora.somar(18, 6));
        System.out.println("18 - 6 = " + calculadora.subtrair(18, 6));
        System.out.println("18 x 6 = " + calculadora.multiplicar(18, 6));
        System.out.println("18 / 6 = " + calculadora.dividir(18, 6));
        System.out.println("18 / 0 = " + calculadora.dividir(18, 0));
    }
}
