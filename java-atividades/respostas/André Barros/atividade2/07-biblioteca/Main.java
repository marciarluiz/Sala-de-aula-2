class MaterialBiblioteca {
    private String titulo; private int anoPublicacao;
    public MaterialBiblioteca(String titulo, int anoPublicacao) { this.titulo = titulo; this.anoPublicacao = anoPublicacao; }
    public int calcularPrazoEmprestimo() { return 0; }
    public void exibirInformacoes() { System.out.printf("%s (%d) — prazo: %d dias%n", titulo, anoPublicacao, calcularPrazoEmprestimo()); }
}
class Livro extends MaterialBiblioteca {
    private String autor;
    public Livro(String titulo, int anoPublicacao, String autor) { super(titulo, anoPublicacao); this.autor = autor; }
    @Override public int calcularPrazoEmprestimo() { return 14; }
    @Override public void exibirInformacoes() { super.exibirInformacoes(); System.out.println("Autor: " + autor); }
}
class Revista extends MaterialBiblioteca {
    private int edicao;
    public Revista(String titulo, int anoPublicacao, int edicao) { super(titulo, anoPublicacao); this.edicao = edicao; }
    @Override public int calcularPrazoEmprestimo() { return 7; }
    @Override public void exibirInformacoes() { super.exibirInformacoes(); System.out.println("Edição: " + edicao); }
}
public class Main {
    public static void main(String[] args) {
        Livro l1 = new Livro("Capitães da Areia", 1937, "Jorge Amado"), l2 = new Livro("Quarto de Despejo", 1960, "Carolina Maria de Jesus");
        Revista r1 = new Revista("Ciência Hoje", 2025, 410), r2 = new Revista("Mundo Estranho", 2024, 300);
        l1.exibirInformacoes(); l2.exibirInformacoes(); r1.exibirInformacoes(); r2.exibirInformacoes();
    }
}
