/*
 * Atividade 1 - Sistema de Funcionários
 * Autor: João Vitor Pereira Maciel
 * Classe base com os dados comuns a todos os funcionários.
 */
public class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    // Sem acréscimos, o valor recebido é o próprio salário.
    public double calcularSalario() {
        return salario;
    }

    public void exibirDados() {
        System.out.printf(">> %s | salário base: R$ %.2f%n", nome, salario);
    }
}
