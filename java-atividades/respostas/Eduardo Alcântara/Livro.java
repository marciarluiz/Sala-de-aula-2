class Livro {
    String titulo;
    String autor;
    int numeroPaginas;
    boolean aberto;

    void abrirLivro() {
        if (aberto) {
            System.out.println("\"" + titulo + "\" já está aberto.");
        } else {
            aberto = true;
            System.out.println("Abrindo o livro \"" + titulo + "\".");
        }
    }

    void fecharLivro() {
        if (!aberto) {
            System.out.println("\"" + titulo + "\" já está fechado.");
        } else {
            aberto = false;
            System.out.println("Fechando o livro \"" + titulo + "\".");
        }
    }

    void mostrarDetalhes() {
        System.out.println("Título: " + titulo + " | Autor: " + autor + " | Páginas: " + numeroPaginas);
    }
}

public class Main {
    public static void main(String[] args) {
        Livro l1 = new Livro();
        l1.titulo = "Dom Casmurro"; l1.autor = "Machado de Assis"; l1.numeroPaginas = 256;
        Livro l2 = new Livro();
        l2.titulo = "Clean Code"; l2.autor = "Robert C. Martin"; l2.numeroPaginas = 464;
        Livro l3 = new Livro();
        l3.titulo = "O Hobbit"; l3.autor = "J. R. R. Tolkien"; l3.numeroPaginas = 310;

        l1.mostrarDetalhes();
        l2.mostrarDetalhes();
        l3.mostrarDetalhes();

        System.out.println();
        l1.abrirLivro();
        l1.fecharLivro();
        l2.abrirLivro();
        l3.fecharLivro(); // já estava fechado
    }
}
