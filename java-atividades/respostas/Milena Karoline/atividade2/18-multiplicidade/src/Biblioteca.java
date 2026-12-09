public class Biblioteca {
    private String nome;

    public Biblioteca(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void registrarEmprestimo(Emprestimo emprestimo) {
        System.out.println("Biblioteca " + nome + " registrou o emprestimo " + emprestimo.getCodigo() + " do livro '" + emprestimo.getLivro() + "'.");
    }
}
