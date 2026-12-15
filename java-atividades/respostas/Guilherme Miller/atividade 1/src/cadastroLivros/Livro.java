package cadastroLivros;

public class Livro {
    public String titulo;
    public String autor;
    public int numeroPaginas;

    public Livro(
            String titulo,
            String autor,
            int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    public void abrirLivro() {
        System.out.println("O Livro '" + titulo + "' foi aberto!");
    }

    public void fecharLivro() {
        System.out.println("O Livro '" + titulo + "' foi fechado!");
    }

    public void mostrarDetalhes() {
        System.out.println("==== Dados do livro ====");
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Número de páginas: " + numeroPaginas);
        System.out.println();
    }
}