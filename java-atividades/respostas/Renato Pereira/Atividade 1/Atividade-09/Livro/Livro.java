package Livro;
public class Livro {
    String titulo;
    String autor;
    int numeroPaginas;
    boolean aberto = false;

    // Construtor
    public Livro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    // Método para abrir o livro
    public void abrirLivro() {
        aberto = true;
        System.out.println("O livro foi aberto!");
    }

    // Método para fechar o livro
    public void fecharLivro() {
        aberto = false;
        System.out.println("O livro foi fechado!");
    }

    // Método para mostrar os detalhes
    public void mostrarDetalhes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Número de páginas: " + numeroPaginas);

        if (aberto) {
            System.out.println("Estado: Livro aberto");
        } else {
            System.out.println("Estado: Livro fechado");
        }

        System.out.println("----------------------");
    }
}
