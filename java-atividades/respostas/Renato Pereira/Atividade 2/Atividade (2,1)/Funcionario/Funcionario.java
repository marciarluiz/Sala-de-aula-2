package Funcionario;
public class Funcionario {

    private String nome;
    private double salario;

    // Construtor
    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    // Método para calcular salário
    public double calcularSalario() {
        return salario;
    }

    // Método para exibir dados
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Salário: R$ " + calcularSalario());
        System.out.println("----------------------");
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }
}
