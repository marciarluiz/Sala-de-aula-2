public class Livro {
    String titulo;
    String autor;
    int numeroPaginas;
    boolean aberto;

    public Livro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    public void abrirLivro() {
        aberto = true;
        System.out.println("Livro \"" + titulo + "\" aberto.");
    }

    public void fecharLivro() {
        aberto = false;
        System.out.println("Livro \"" + titulo + "\" fechado.");
    }

    public void mostrarDetalhes() {
        System.out.println("Título: " + titulo + " | Autor: " + autor
                + " | Páginas: " + numeroPaginas + " | " + (aberto ? "aberto" : "fechado"));
    }

    public static void main(String[] args) {
        Livro l1 = new Livro("Dom Casmurro", "Machado de Assis", 256);
        Livro l2 = new Livro("O Cortiço", "Aluísio Azevedo", 208);
        Livro l3 = new Livro("Capitães da Areia", "Jorge Amado", 280);

        l1.mostrarDetalhes();
        l2.mostrarDetalhes();
        l3.mostrarDetalhes();

        System.out.println();
        l1.abrirLivro();
        l1.mostrarDetalhes();
        l1.fecharLivro();
        l1.mostrarDetalhes();
        l2.abrirLivro();
        l2.mostrarDetalhes();
    }
}
