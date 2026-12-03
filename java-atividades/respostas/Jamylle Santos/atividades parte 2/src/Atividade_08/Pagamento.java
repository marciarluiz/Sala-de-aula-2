package Atividade_08;

public class Pagamento {

    private double valor;

    // Construtor
    public Pagamento(double valor) {
        this.valor = valor;
    }

    // Getter e setter
    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    // Método para realizar pagamento
    public void realizarPagamento() {
        System.out.println("Pagamento realizado");
    }

    // Método para exibir comprovante
    public void exibirComprovante() {
        System.out.printf("Valor: R$ %.2f%n", valor);
    }
}
