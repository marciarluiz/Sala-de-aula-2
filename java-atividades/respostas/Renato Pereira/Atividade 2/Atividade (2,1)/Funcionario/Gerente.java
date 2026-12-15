package Funcionario;
public class Gerente extends Funcionario {

    private double bonus;

    // Construtor
    public Gerente(String nome, double salario, double bonus) {
        super(nome, salario);
        this.bonus = bonus;
    }

    // Sobrescrevendo o método calcularSalario
    @Override
    public double calcularSalario() {
        return getSalario() + bonus;
    }
}