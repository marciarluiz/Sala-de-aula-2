public class Gerente extends Funcionario {
    private double bonus;
    public Gerente(String nome , double salario, double bonus) {
        super(nome, salario);
        this.bonus = bonus;
    }
    public double getBonus() {
        return bonus;
    }
    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
    @Override 
    public double calcularSalario() {
        return getSalario() + this.bonus;
    }
    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Bonus:" + bonus);
        System.out.println("Salario Total (com bonus): R$" + calcularSalario());
    }

}
