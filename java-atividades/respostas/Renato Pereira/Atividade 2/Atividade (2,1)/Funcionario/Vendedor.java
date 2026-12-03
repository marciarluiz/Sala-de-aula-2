package Funcionario;
public class Vendedor extends Funcionario {

    private double comissao;

    // Construtor
    public Vendedor(String nome, double salario, double comissao) {
        super(nome, salario);
        this.comissao = comissao;
    }

    // Sobrescrevendo o método calcularSalario
    @Override
    public double calcularSalario() {
        return getSalario() + comissao;
    }
}
