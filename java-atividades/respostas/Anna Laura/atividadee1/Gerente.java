
package atividadee1;

public class Gerente extends Funcionario {

    private double bonus;

    // Construtor
    public Gerente(String nome, double salario, double bonus) {
        super(nome, salario);
        this.bonus = bonus;
    }

    // Get e Set do bônus
    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    // Sobrescrevendo o cálculo do salário
    @Override
    public double calcularSalario() {
        return getSalario() + bonus;
    }
}
