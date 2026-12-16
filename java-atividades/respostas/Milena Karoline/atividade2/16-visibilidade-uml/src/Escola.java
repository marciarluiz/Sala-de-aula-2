public class Escola {
    private String nome;
    private String cidade;

    public Escola(String nome, String cidade) {
        this.nome = nome;
        this.cidade = cidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public void matricular(Aluno aluno) {
        System.out.println("Escola " + nome + " (" + cidade + ") matriculou o aluno " + aluno.getNome() + ".");
    }
}
