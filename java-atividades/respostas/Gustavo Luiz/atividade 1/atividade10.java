public class Calculadora {

    // 1. Método para somar
    public double somar(double a, double b) {
        return a + b;
    }

    // 1. Método para subtrair
    public double subtrair(double a, double b) {
        return a - b;
    }

    // 1. Método para multiplicar
    public double multiplicar(double a, double b) {
        return a * b;
    }

    // 1. Método para dividir (com tratamento do DESAFIO: divisão por zero)
    public double dividir(double a, double b) {
        if (b == 0) {
            System.out.println(">> Erro: Não é possível realizar divisão por zero!");
            return 0.0; // Retorna 0 ou um valor padrão para evitar exceção
        }
        return a / b;
    }

    // Método principal (main) para executar e testar as operações
    public static void main(String[] args) {
        // 2. Criando um objeto da classe Calculadora
        Calculadora calc = new Calculadora();

        double x = 15.0;
        double y = 3.0;

        System.out.println("=== OPERAÇÕES BÁSICAS (Números: " + x + " e " + y + ") ===");
        
        // 3 e 4. Realizando as operações e exibindo os resultados
        double resultadoSoma = calc.somar(x, y);
        System.out.println("Soma (+): " + resultadoSoma);

        double resultadoSubtracao = calc.subtrair(x, y);
        System.out.println("Subtração (-): " + resultadoSubtracao);

        double resultadoMultiplicacao = calc.multiplicar(x, y);
        System.out.println("Multiplicação (*): " + resultadoMultiplicacao);

        double resultadoDivisao = calc.dividir(x, y);
        System.out.println("Divisão (/): " + resultadoDivisao);

        // Testando o DESAFIO: Tentando dividir por zero
        System.out.println("\n=== TESTANDO O DESAFIO (Divisão por zero) ===");
        double a = 10.0;
        double b = 0.0;
        
        System.out.println("Tentando dividir " + a + " por " + b + ":");
        double resultadoInvalido = calc.dividir(a, b);
        System.out.println("Resultado retornado: " + resultadoInvalido);
    }
}