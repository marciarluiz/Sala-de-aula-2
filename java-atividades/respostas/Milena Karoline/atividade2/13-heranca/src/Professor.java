public class Professor extends Pessoa {
    private String disciplina;
    private double salario;

    public Professor(String nome, String cpf, String disciplina, double salario) {
        super(nome, cpf);
        this.disciplina = disciplina;
        this.salario = salario;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public void apresentar() {
        super.apresentar();
        System.out.println("Professor de " + disciplina + " - Salario: R$ " + salario);
    }
}
