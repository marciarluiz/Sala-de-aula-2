public class App {
    public static void main(String[] args) throws Exception {
        Calculadora calculadora = new Calculadora(2,2);
        System.out.println(calculadora.somar());
        System.out.println(calculadora.subtrair());
        System.out.println(calculadora.dividir());
        System.out.println(calculadora.multiplicar());
    }
}
