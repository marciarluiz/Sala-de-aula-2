 public class Livro extends MaterialBiblioteca {
    private String autor;

    public Livro(String titulo, int anoPublicacao, String autor) {
        super(titulo, anoPublicacao);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    @Override
    public int calcularPrazoEmprestimo() {
        return 14; // Livros podem ser emprestados por 14 dias
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Autor: " + autor);
        System.out.println("Prazo de Empréstimo: " + calcularPrazoEmprestimo() + " dias");
    }
}
    

