package MaterialBiblioteca;
public class Livro extends MaterialBiblioteca {

    private String autor;

    public Livro(String titulo, int anoPublicacao, String autor) {
        super(titulo, anoPublicacao);
        this.autor = autor;
    }

    @Override
    public int calcularPrazoEmprestimo() {
        return 14;
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Autor: " + autor);
        System.out.println("Prazo de empréstimo: "
                + calcularPrazoEmprestimo() + " dias");
    }
}
