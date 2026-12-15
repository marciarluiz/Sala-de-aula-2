package Atividade2.Exercicio1;

public class funcionario {
    protected String nome;
    protected double salario;

    public funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public double calcularSalario() {
        return salario;
    }
}

