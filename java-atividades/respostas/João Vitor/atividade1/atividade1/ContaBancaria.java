// Atividade 1 - conta bancária com depósito, saque e consulta
public class ContaBancaria {
    String titular;
    int numeroConta;
    double saldo;

    // Só entra dinheiro se o valor for positivo
    void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.printf("Crédito de R$ %.2f confirmado na conta.%n", valor);
        } else {
            System.out.println("Não foi possível depositar: valor precisa ser maior que zero.");
        }
    }

    // O saque só acontece se houver saldo suficiente
    void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.printf("Débito de R$ %.2f confirmado na conta.%n", valor);
        } else {
            System.out.println("Não foi possível sacar: confira o valor e o saldo disponível.");
        }
    }

    void exibirSaldo() {
        System.out.println("== Resumo da conta ==");
        System.out.println("Cliente: " + titular);
        System.out.println("Número da conta: " + numeroConta);
        System.out.printf("Saldo disponível: R$ %.2f%n", saldo);
    }
}
