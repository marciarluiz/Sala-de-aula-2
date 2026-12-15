public class Transacao {
    private String tipo;
    private double valor;

    public Transacao(String tipo, double valor) {
        this.tipo = tipo;
        this.valor = valor;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void registrar(ContaBancaria conta) {
        if (tipo.equals("deposito")) {
            conta.depositar(valor);
        } else if (tipo.equals("saque")) {
            conta.sacar(valor);
        } else {
            System.out.println("Tipo de transacao invalido.");
        }
    }
}
