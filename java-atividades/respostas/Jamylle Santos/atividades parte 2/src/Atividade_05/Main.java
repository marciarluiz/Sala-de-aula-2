package Atividade_05;

public class Main {
    public static void main(String[] args) {

        // Criando os objetos
        ContaCorrente corrente =
                new ContaCorrente("Maria", 1000, 5);

        ContaPoupanca poupanca =
                new ContaPoupanca("Pedro", 1000, 0.5);

        // Operações da conta corrente
        System.out.println("CONTA CORRENTE");

        corrente.depositar(500);
        corrente.sacar(200);
        corrente.exibirSaldo();

        System.out.println("--------------------");

        // Operações da conta poupança
        System.out.println("CONTA POUPANÇA");

        poupanca.depositar(500);
        poupanca.sacar(200);
        poupanca.exibirSaldo();

        System.out.println("--------------------");

        // Testando valores inválidos
        System.out.println("TESTE DE VALIDAÇÃO");

        corrente.sacar(5000);
        poupanca.depositar(-100);
        poupanca.sacar(-50);
    }
}
