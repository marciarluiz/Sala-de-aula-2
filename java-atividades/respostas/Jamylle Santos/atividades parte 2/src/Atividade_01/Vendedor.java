package Atividade_01;

public class Vendedor extends Funcionario {

    private double comissao;

    // Construtor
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

    // Sobrescrita do método
    @Override
    public double calcularSalario() {
        return getSalario() + comissao;
    }
}

