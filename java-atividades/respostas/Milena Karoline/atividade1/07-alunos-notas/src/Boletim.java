public class Boletim {
    private Aluno aluno;
    private Disciplina disciplina;

    public Boletim(Aluno aluno, Disciplina disciplina) {
        this.aluno = aluno;
        this.disciplina = disciplina;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public Disciplina getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(Disciplina disciplina) {
        this.disciplina = disciplina;
    }

    public void exibirBoletim() {
        System.out.println("Boletim - Disciplina: " + disciplina.getNome());
        aluno.exibirResultado();
    }
}
