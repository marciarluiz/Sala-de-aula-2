public class Pagamento {
    private double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

    public void processarPagamento() { System.out.println("Pagamento realizado"); }

    public void exibirComprovante() { System.out.printf("Valor: R$ %.2f%n", valor); }
}
