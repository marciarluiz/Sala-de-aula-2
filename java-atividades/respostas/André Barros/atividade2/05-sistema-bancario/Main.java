class ContaBancaria {
    private String titular; private double saldo;
    public ContaBancaria(String titular, double saldo) { this.titular = titular; this.saldo = Math.max(0, saldo); }
    public double getSaldo() { return saldo; }
    public void depositar(double valor) { if (valor > 0) saldo += valor; }
    protected void debitar(double valor) { saldo -= valor; }
    public boolean sacar(double valor) { if (valor <= 0 || valor > saldo) return false; debitar(valor); return true; }
    public void exibirSaldo() { System.out.printf("%s — saldo R$ %.2f%n", titular, saldo); }
}
class ContaCorrente extends ContaBancaria {
    private double taxaSaque;
    public ContaCorrente(String titular, double saldo, double taxaSaque) { super(titular, saldo); this.taxaSaque = taxaSaque; }
    @Override public boolean sacar(double valor) { if (valor <= 0 || valor + taxaSaque > getSaldo()) return false; debitar(valor + taxaSaque); return true; }
}
class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;
    public ContaPoupanca(String titular, double saldo, double taxaRendimento) { super(titular, saldo); this.taxaRendimento = taxaRendimento; }
    @Override public boolean sacar(double valor) { return super.sacar(valor); }
    public void aplicarRendimento() { if (taxaRendimento > 0) depositar(getSaldo() * taxaRendimento / 100.0); }
}
public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("André", 500, 2.50); cc.depositar(100); System.out.println("Saque CC: " + cc.sacar(50)); cc.exibirSaldo();
        ContaPoupanca cp = new ContaPoupanca("Joana", 800, 1); cp.aplicarRendimento(); System.out.println("Saque poupança: " + cp.sacar(50)); cp.exibirSaldo();
    }
}
