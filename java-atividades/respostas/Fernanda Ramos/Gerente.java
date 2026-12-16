public class Gerente extends Funcionario{

    private double bonus;

    public Gerente(String nome, double salario, double bonus){
        super(nome , salario);
        this.bonus = bonus;
    }

    @Override 
    public void exibirDados() {
        System.out.println("Cargo : Gerente");
        System.out.println("Nome: " + getNome());
        System.out.println("Salário: " + getSalario());
        System.out.println("Bônus: " + bonus);
    }

    @Override 
    public double calcularSalario(){
        double salarioCalculo = super.calcularSalario();
        double valorBonus = salarioCalculo * (bonus / 100);
        return salarioCalculo + valorBonus;
    }
}
