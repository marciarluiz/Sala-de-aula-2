public class Main {
    public static void main(String[] args) {
        Calculadora c = new Calculadora();
        System.out.println(c.somar(12, 4));
        System.out.println(c.subtrair(12, 4));
        System.out.println(c.multiplicar(12, 4));
        System.out.println(c.dividir(12, 4));
        try { c.dividir(12, 0); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }
}
