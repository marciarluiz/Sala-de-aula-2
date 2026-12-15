public class ContaBancaria {
    // Atributos da classe
    String titular;
    int numeroConta;
    double saldo;

    // Método para depositar um valor
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso!");
        } else {
            System.out.println("O valor do depósito deve ser maior que zero.");
        }
    }

    // Método para sacar um valor (verifica se há saldo suficiente)
    public void sacar(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
        } else {
            System.out.println("Saldo insuficiente ou valor de saque inválido.");
        }
    }

    // Método para exibir o saldo atual
    public void exibirSaldo() {
        System.out.println("Titular: " + titular + " | Conta: " + numeroConta + " | Saldo Atual: R$ " + saldo);
    }

    // Método principal (main) para testar o funcionamento
    public static void main(String[] args) {
        // 2. Criando o objeto da classe
        ContaBancaria conta1 = new ContaBancaria();

        // Inicializando os atributos da conta
        conta1.titular = "Ana Souza";
        conta1.numeroConta = 98765;
        conta1.saldo = 1000.0; // Saldo inicial

        // Exibindo o saldo inicial
        System.out.println("--- Informações Iniciais ---");
        conta1.exibirSaldo();

        // 3. Realizando operações de depósito e saque
        System.out.println("\n--- Operação de Depósito ---");
        conta1.depositar(350.50);
        conta1.exibirSaldo();

        System.out.println("\n--- Operação de Saque ---");
        conta1.sacar(200.0);
        conta1.exibirSaldo();
    }
}