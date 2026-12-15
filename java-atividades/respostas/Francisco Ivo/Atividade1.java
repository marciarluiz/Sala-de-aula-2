// classe da conta bancaria
class ContaBancaria {
    String titular;
    String numeroConta;
    double saldo;

    // metodo pra depositar dinheiro
    void depositar(double valor) {
        if (valor > 0) {
            saldo = saldo + valor;
            System.out.println("Deposito de R$ " + valor + " realizado.");
        } else {
            System.out.println("Valor invalido.");
        }
    }

    // metudo pra sacar dinheiro
    void sacar(double valor) {
        // se o valor for maior que o saldo nao deixa sacar
        if (valor > saldo) {
            System.out.println("Saldo insuficiente.");
        } else {
            saldo = saldo - valor;
            System.out.println("Saque de R$ " + valor + " realizado.");
        }
    }

    // mostra os dados da conta na tela
    void exibirSaldo() {
        System.out.println("Titular: " + titular);
        System.out.println("Conta: " + numeroConta);
        System.out.println("Saldo: R$ " + saldo);
    }
}

public class Atividade1 {
    public static void main(String[] args) {

        // criando a primeira conta
        ContaBancaria conta1 = new ContaBancaria();
        conta1.titular = "Maria Silva";
        conta1.numeroConta = "12345-6";
        conta1.saldo = 0;

        // criando a segunda conta
        ContaBancaria conta2 = new ContaBancaria();
        conta2.titular = "Joao Pedro";
        conta2.numeroConta = "98765-4";
        conta2.saldo = 0;

        // operacoes da conta1
        conta1.depositar(1000);
        conta1.sacar(250);
        conta1.sacar(5000); // tentando sacar mais doque tem
        conta1.exibirSaldo();

        System.out.println("-----------------");

        // operacoes da conta2 (o saldo dela e separado da conta1)
        conta2.depositar(300);
        conta2.sacar(100);
        conta2.exibirSaldo();
    }
}
