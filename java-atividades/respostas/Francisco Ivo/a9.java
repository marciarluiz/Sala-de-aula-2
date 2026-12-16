
class Livro {
    String titulo;
    String autor;
    int numeroPaginas;
    boolean aberto;

    void abrirLivro() {
        aberto = true;
        System.out.println(titulo + " foi aberto.");
    }

    void fecharLivro() {
        aberto = false;
        System.out.println(titulo + " foi fechado.");
    }

    void mostrarDetalhes() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Paginas: " + numeroPaginas);

        if (aberto) {
            System.out.println("Estado: Aberto");
        } else {
            System.out.println("Estado: Fechado");
        }

        System.out.println("----------------");
    }
}

public class Atividade9 {
    public static void main(String[] args) {
        Livro livro1 = new Livro();
        livro1.titulo = "Harry Potter";
        livro1.autor = "J.K. Rowling";
        livro1.numeroPaginas = 300;

        Livro livro2 = new Livro();
        livro2.titulo = "O Hobbit";
        livro2.autor = "J.R.R. Tolkien";
        livro2.numeroPaginas = 310;

        Livro livro3 = new Livro();
        livro3.titulo = "Percy Jackson";
        livro3.autor = "Rick Riordan";
        livro3.numeroPaginas = 250;

        livro1.abrirLivro();
        livro2.abrirLivro();
        livro3.fecharLivro();

        livro1.mostrarDetalhes();
        livro2.mostrarDetalhes();
        livro3.mostrarDetalhes();
    }
}
