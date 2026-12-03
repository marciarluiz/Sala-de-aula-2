package Atividade_01;

public class Gerente extends Funcionario {

    private double bonus;

    // Construtor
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

    // Sobrescrita do método
    @Override
    public double calcularSalario() {
        return getSalario() + bonus;
    }
}
