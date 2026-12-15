public class Pagamento {
    private double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public void realizarPagamento() {
        System.out.println("Pagamento realizado");
    }

    public void emitirComprovante() {
        System.out.println("Valor: R$ " + valor);
    }
}
