package Pagamento;
public class Pagamento {

    private double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public void pagamento() {
        System.out.println("Pagamento realizado.");
    }

    public void provante() {
        System.out.println("Valor do pagamento: R$ " + valor);
    }
}
