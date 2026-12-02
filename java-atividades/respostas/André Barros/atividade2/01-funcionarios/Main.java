class Funcionario {
    private String nome; private double salario;
    public Funcionario(String nome, double salario) { this.nome = nome; this.salario = salario; }
    public String getNome() { return nome; }
    public double getSalario() { return salario; }
    public double calcularSalario() { return salario; }
    public void exibirDados() { System.out.printf("%s — R$ %.2f%n", nome, calcularSalario()); }
}
class Gerente extends Funcionario {
    private double bonus;
    public Gerente(String nome, double salario, double bonus) { super(nome, salario); this.bonus = bonus; }
    @Override public double calcularSalario() { return getSalario() + bonus; }
}
class Vendedor extends Funcionario {
    private double comissao;
    public Vendedor(String nome, double salario, double comissao) { super(nome, salario); this.comissao = comissao; }
    @Override public double calcularSalario() { return getSalario() + comissao; }
}
public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Paula", 5000, 1000);
        Vendedor vendedor = new Vendedor("Lucas", 2200, 450);
        gerente.exibirDados(); vendedor.exibirDados();
    }
}
