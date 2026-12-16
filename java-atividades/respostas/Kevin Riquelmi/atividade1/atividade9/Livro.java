public class Livro {
    String titulo;
    String autor;
    int numeroPaginas;
    boolean aberto;

    Livro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
        this.aberto = false;
    }

    void abrirLivro() {
        aberto = true;
        System.out.println("Livro \"" + titulo + "\" aberto!");
    }

    void fecharLivro() {
        aberto = false;
        System.out.println("Livro \"" + titulo + "\" fechado!");
    }

    void mostrarDetalhes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Páginas: " + numeroPaginas);
        System.out.println("Aberto: " + (aberto ? "Sim" : "Não"));
        System.out.println("--------------------");
    }
}
