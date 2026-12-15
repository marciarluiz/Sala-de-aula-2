package atividade9;

public class Livro {

    String titulo;
    String autor;
    int numeroPaginas;
    boolean aberto;

    public void abrirLivro() {
        aberto = true;
        System.out.println("Livro aberto!");
    }

    public void fecharLivro() {
        aberto = false;
        System.out.println("Livro fechado!");
    }

    public void mostrarDetalhes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Número de páginas: " + numeroPaginas);
        System.out.println("Aberto: " + aberto);
    }

    public static void main(String[] args) {

        Livro livro1 = new Livro();
        livro1.titulo = "Dom Casmurro";
        livro1.autor = "Machado de Assis";
        livro1.numeroPaginas = 256;

        Livro livro2 = new Livro();
        livro2.titulo = "O Pequeno Príncipe";
        livro2.autor = "Antoine de Saint-Exupéry";
        livro2.numeroPaginas = 96;

        Livro livro3 = new Livro();
        livro3.titulo = "Harry Potter";
        livro3.autor = "J.K. Rowling";
        livro3.numeroPaginas = 300;

        livro1.abrirLivro();
        livro1.mostrarDetalhes();
        livro1.fecharLivro();

        System.out.println();

        livro2.abrirLivro();
        livro2.mostrarDetalhes();
        livro2.fecharLivro();

        System.out.println();

        livro3.abrirLivro();
        livro3.mostrarDetalhes();
        livro3.fecharLivro();
    }
}