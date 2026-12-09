public class Main {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        System.out.println("=== Calculadora ===");

        Operacao soma = new Operacao("soma", 10, 2);
        System.out.println(soma.descricao() + " = " + calculadora.somar(10, 2));

        Operacao subtracao = new Operacao("subtracao", 10, 2);
        System.out.println(subtracao.descricao() + " = " + calculadora.subtrair(10, 2));

        Operacao multiplicacao = new Operacao("multiplicacao", 10, 2);
        System.out.println(multiplicacao.descricao() + " = " + calculadora.multiplicar(10, 2));

        Operacao divisao = new Operacao("divisao", 10, 2);
        System.out.print(divisao.descricao() + " = ");
        calculadora.dividir(10, 2).mostrarResultado();

        System.out.println("--- Divisao por zero ---");
        Operacao divisaoPorZero = new Operacao("divisao", 10, 0);
        System.out.print(divisaoPorZero.descricao() + " = ");
        calculadora.dividir(10, 0).mostrarResultado();

        System.out.println("--- Usando calcular(Operacao) ---");
        System.out.print(soma.descricao() + " = ");
        calculadora.calcular(soma).mostrarResultado();
        System.out.print(divisaoPorZero.descricao() + " = ");
        calculadora.calcular(divisaoPorZero).mostrarResultado();
    }
}
