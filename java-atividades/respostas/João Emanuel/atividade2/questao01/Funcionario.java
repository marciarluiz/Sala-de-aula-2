public class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public double getSalario() { return salario; }

    public double calcularSalario() { return salario; }

    public void exibirDados() { System.out.printf("%s | salário: R$ %.2f%n", nome, calcularSalario()); }
}
