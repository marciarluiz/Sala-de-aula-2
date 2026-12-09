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
        System.out.println("--- Vendedor ---");
        System.out.println("Nome: " + getNome());
        System.out.println("Salário base: R$ " + getSalario());
        System.out.println("Comissão: R$ " + comissao);
        System.out.println("Salário total: R$ " + calcularSalario());
    }
}
