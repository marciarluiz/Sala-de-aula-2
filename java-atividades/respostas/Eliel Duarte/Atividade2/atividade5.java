// ===== Main.java =====
class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("João Pereira", 1000.00, 5.00);
        ContaPoupanca poupanca = new ContaPoupanca("Maria Lima", 2000.00, 0.005);

        System.out.println("--- Conta Corrente ---");
        corrente.depositar(500.00);
        corrente.sacar(300.00);
        corrente.sacar(-50.00);
        corrente.sacar(5000.00);
        corrente.exibirSaldo();

        System.out.println();
        System.out.println("--- Conta Poupança ---");
        poupanca.depositar(300.00);
        poupanca.depositar(0);
        poupanca.sacar(800.00);
        poupanca.sacar(10000.00);
        poupanca.exibirSaldo();
    }
}

// ===== ContaBancaria.java =====
class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo < 0 ? 0 : saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    // O saldo nunca pode ficar negativo.
    public void setSaldo(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            System.out.println("Operação inválida: o saldo não pode ficar negativo.");
        }
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Depósito inválido: o valor deve ser positivo.");
            return;
        }
        saldo += valor;
        System.out.println("Depósito de R$ " + String.format("%.2f", valor) + " realizado.");
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Saque inválido: o valor deve ser positivo.");
            return;
        }
        if (valor > saldo) {
            System.out.println("Saldo insuficiente para o saque.");
            return;
        }
        saldo -= valor;
        System.out.println("Saque de R$ " + String.format("%.2f", valor) + " realizado.");
    }

    public void exibirSaldo() {
        System.out.println("Titular: " + titular);
        System.out.println("Saldo atual: R$ " + String.format("%.2f", saldo));
    }
}

// ===== ContaCorrente.java =====
class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    public double getTaxaSaque() {
        return taxaSaque;
    }

    public void setTaxaSaque(double taxaSaque) {
        this.taxaSaque = taxaSaque;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Saque inválido: o valor deve ser positivo.");
            return;
        }
        double total = valor + taxaSaque;
        if (total > getSaldo()) {
            System.out.println("Saldo insuficiente: o saque de R$ " + String.format("%.2f", valor)
                    + " + taxa de R$ " + String.format("%.2f", taxaSaque) + " excede o saldo.");
            return;
        }
        setSaldo(getSaldo() - total);
        System.out.println("Saque de R$ " + String.format("%.2f", valor)
                + " realizado (taxa de R$ " + String.format("%.2f", taxaSaque) + " cobrada).");
    }
}

// ===== ContaPoupanca.java =====
class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    public void setTaxaRendimento(double taxaRendimento) {
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Saque inválido: o valor deve ser positivo.");
            return;
        }
        if (valor > getSaldo()) {
            System.out.println("Saldo insuficiente para o saque.");
            return;
        }
        setSaldo(getSaldo() - valor);
        System.out.println("Saque de R$ " + String.format("%.2f", valor) + " realizado (sem taxa).");
    }
}
