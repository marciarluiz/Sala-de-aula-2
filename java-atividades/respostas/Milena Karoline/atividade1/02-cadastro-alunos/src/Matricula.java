public class Matricula {
    private String numero;
    private String dataMatricula;
    private Aluno aluno;

    public Matricula(String numero, String dataMatricula, Aluno aluno) {
        this.numero = numero;
        this.dataMatricula = dataMatricula;
        this.aluno = aluno;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getDataMatricula() {
        return dataMatricula;
    }

    public void setDataMatricula(String dataMatricula) {
        this.dataMatricula = dataMatricula;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public void exibirDados() {
        System.out.println("Matricula: " + numero);
        System.out.println("Data da matricula: " + dataMatricula);
        System.out.println("Aluno: " + aluno.getNome());
    }
}
