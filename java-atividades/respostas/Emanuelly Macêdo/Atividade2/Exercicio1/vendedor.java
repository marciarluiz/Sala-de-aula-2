package Atividade2.Exercicio1;

abstract class Funcionario {
    protected double salario;

    public Funcionario(String nome, double salario) {
        this.salario = salario;
    }

    public abstract double calcularSalario();
}

class Vendedor extends Funcionario {
    private double comissao;

    public Vendedor(String nome, double salario, double comissao) {
        super(nome, salario);
        this.comissao = comissao;
    }

    @Override
    public double calcularSalario() {
        return salario + comissao;
    }
}
