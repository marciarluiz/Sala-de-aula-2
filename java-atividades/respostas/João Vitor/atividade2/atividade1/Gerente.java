/*
 * Atividade 1 - Gerente recebe o salário mais um bônus.
 */
public class Gerente extends Funcionario {
    private double bonus;

    public Gerente(String nome, double salario, double bonus) {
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
        return getSalario() + bonus;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.printf("   Cargo: gerente | bônus: R$ %.2f | total: R$ %.2f%n",
                bonus, calcularSalario());
    }
}
