public class Vendedor extends Funcionario{
    private double comissao;

    public Vendedor(String nome, double salario, double comissao){
        super(nome,salario);
        this.comissao = comissao;
    }

    @Override 
    public void exibirDados() {
        System.out.println("Cargo : Vendedor");
        System.out.println("Nome: " + getNome());
        System.out.println("Salário: " + getSalario());
        System.out.println("Comissão: " + comissao);
    }

    @Override 
    public double calcularSalario(){
        double salarioCalculo = super.calcularSalario();
        double valorBonus = salarioCalculo * (comissao / 100);
        return salarioCalculo + valorBonus;
    }
}
