package Atividade_07;

public class Livro extends MaterialBiblioteca {

    private String autor;

    // Construtor
    public Livro(String titulo, int anoPublicacao,
                 String autor) {
        super(titulo, anoPublicacao);
        this.autor = autor;
    }

    // Getter e setter
    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    // Prazo de empréstimo de 14 dias
    @Override
    public int calcularPrazoEmprestimo() {
        return 14;
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Autor: " + autor);
    }
}
