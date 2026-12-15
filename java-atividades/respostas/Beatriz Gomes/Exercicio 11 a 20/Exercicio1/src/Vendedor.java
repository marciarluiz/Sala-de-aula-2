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
        return getSalario() + this.comissao;
    }
    @Override 
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Comissao:" + comissao);
        System.out.println("Salario Total (com comissao): R$" + calcularSalario() );
    }
}
