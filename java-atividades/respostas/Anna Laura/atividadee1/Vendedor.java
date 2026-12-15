
package atividadee1;

public class Vendedor extends Funcionario {

    private double comissao;

    // Construtor
    public Vendedor(String nome, double salario, double comissao) {
        super(nome, salario);
        this.comissao = comissao;
    }

    // Get e Set da comissão
    public double getComissao() {
        return comissao;
    }

    public void setComissao(double comissao) {
        this.comissao = comissao;
    }

    // Sobrescrevendo o cálculo do salário
    @Override
    public double calcularSalario() {
        return getSalario() + comissao;
    }
}
