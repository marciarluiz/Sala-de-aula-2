public class Aluno extends Pessoa {
    private int matricula;

    public Aluno(String nome, String email, int idade, int matricula) {
        super(nome, email, idade);
        this.matricula = matricula;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public void mostrarEmailHerdado() {
        // O atributo email e protected (#): a subclasse Aluno pode usa-lo diretamente.
        System.out.println("E-mail herdado (protected): " + email);
    }

    @Override
    public void apresentar() {
        super.apresentar();
        System.out.println("Matricula: " + matricula);
    }
}
