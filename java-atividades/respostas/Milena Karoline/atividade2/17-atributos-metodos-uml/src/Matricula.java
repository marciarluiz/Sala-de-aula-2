public class Matricula {
    private int numero;
    private Aluno aluno;
    private Curso curso;

    public Matricula(int numero, Aluno aluno, Curso curso) {
        this.numero = numero;
        this.aluno = aluno;
        this.curso = curso;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public void confirmar() {
        System.out.println("Matricula " + numero + " confirmada: " + aluno.getNome() + " no curso " + curso.getNome() + ".");
    }
}
