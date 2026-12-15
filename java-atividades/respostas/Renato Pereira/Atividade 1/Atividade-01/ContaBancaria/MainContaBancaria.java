package ContaBancaria;
public class MainContaBancaria {

    public static void main(String[] args) {

        // Criando o objeto
        ContaBancaria conta1 = new ContaBancaria();

        // Exibindo saldo inicial
        conta1.exibirSaldo();

        // Realizando depósito
        conta1.depositar(500.00);

        // Realizando saque
        conta1.sacar(150.00);

        // Exibindo saldo atualizado
        conta1.exibirSaldo();
    }
}

