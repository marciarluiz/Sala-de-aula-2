public class Conta {
    public String titular;      // + público
    private double saldo;       // - privado
    protected String codigo;    // # protegido

    public Conta(String titular, String codigo, double saldoInicial) {
        this.titular = titular;
        this.codigo = codigo;
        this.saldo = Math.max(0.0, saldoInicial);
    }

    public double getSaldo() {
        return saldo;
    }
}

class ContaEspecial extends Conta {
    public ContaEspecial(String titular, String codigo, double saldoInicial) {
        super(titular, codigo, saldoInicial);
    }

    public void exibirCodigo() {
        // Acesso permitido porque 'codigo' é protected (#) e ContaEspecial herda de Conta
        System.out.println("Código da conta: " + this.codigo);
    }
}