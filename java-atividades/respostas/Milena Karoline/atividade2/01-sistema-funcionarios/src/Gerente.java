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
        System.out.println("--- Gerente ---");
        System.out.println("Nome: " + getNome());
        System.out.println("Salário base: R$ " + getSalario());
        System.out.println("Bônus: R$ " + bonus);
        System.out.println("Salário total: R$ " + calcularSalario());
    }
}
