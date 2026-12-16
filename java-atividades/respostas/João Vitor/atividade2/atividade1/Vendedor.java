/*
 * Atividade 1 - Vendedor recebe o salário mais a comissão das vendas.
 */
public class Vendedor extends Funcionario {
    private double comissao;

    public Vendedor(String nome, double salario, double comissao) {
        super(nome, salario);
        this.comissao = comissao;
    }

    public double getComissao() {
        return comissao;
    }

    public void setComissao(double comissao) {
        this.comissao = comissao;
    }

    @Override
    public double calcularSalario() {
        return getSalario() + comissao;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.printf("   Cargo: vendedor | comissão: R$ %.2f | total: R$ %.2f%n",
                comissao, calcularSalario());
    }
}
