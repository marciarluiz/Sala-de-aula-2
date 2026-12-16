
package atividadee8;

public class Pagamento {

    private double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

    public void pagamento() {
        System.out.println("Realizando pagamento...");
    }

    public void comprovante() {
        System.out.println("Valor do pagamento: R$ " + valor);
    }

    public double getValor() {
        return valor;
    }
}