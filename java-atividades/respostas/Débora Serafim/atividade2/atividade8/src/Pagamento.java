public class Pagamento {
    private double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void pagamento() {
        System.out.println("Pagamento realizado");
    }

    public void comprovante() {
        System.out.println("Valor: R$ " + String.format("%.2f", valor));
    }
}