public class Aluno extends Pessoa {
    private String curso;

    public Aluno(String nome, int idade, String curso) {
        super(nome, idade);
        this.curso = curso;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void estudar() {
        System.out.println(getNome() + " esta estudando " + curso + ".");
    }

    @Override
    public void apresentar() {
        super.apresentar();
        System.out.println("Sou aluno do curso de " + curso + ".");
    }
}
