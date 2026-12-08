public class Livro {
    String titulo;
    String autor;
    int numeroPaginas;

    void abrirLivro() {
        System.out.println("Abrindo o livro " + titulo);
    }

    void fecharLivro() {
        System.out.println("Fechando o livro " + titulo);
    }

    void mostrarDetalhes() {
        System.out.println("Título: " + titulo + ", autor: " + autor + ", páginas: " + numeroPaginas);
    }

    public static void main(String[] args) {
        Livro livro1 = new Livro();
        livro1.titulo = "Dom Casmurro";
        livro1.autor = "Machado de Assis";
        livro1.numeroPaginas = 256;

        Livro livro2 = new Livro();
        livro2.titulo = "Capitães da Areia";
        livro2.autor = "Jorge Amado";
        livro2.numeroPaginas = 280;

        Livro livro3 = new Livro();
        livro3.titulo = "Código Limpo";
        livro3.autor = "Robert C. Martin";
        livro3.numeroPaginas = 464;

        livro1.mostrarDetalhes();
        livro2.mostrarDetalhes();
        livro3.mostrarDetalhes();

        livro1.abrirLivro();
        livro1.fecharLivro();
        livro2.abrirLivro();
        livro2.fecharLivro();
        livro3.abrirLivro();
        livro3.fecharLivro();
    }
}