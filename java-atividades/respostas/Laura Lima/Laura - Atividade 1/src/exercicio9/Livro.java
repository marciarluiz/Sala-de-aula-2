package exercicio9;
public class Livro {
    String titulo;
    String autor;
    int numeroPaginas;

    public void abrirLivro() {
        System.out.println("O livro '" + titulo + "' foi aberto.");
    }

    public void fecharLivro() {
        System.out.println("O livro '" + titulo + "' foi fechado.");
    }

    public void mostrarDetalhes() {
        System.out.println("Título: " + titulo + " | Autor: " + autor + " | Páginas: " + numeroPaginas);
    }
}