package atividade1.exercicio9;

public class livros {
    String titulo;
    String autor;
    int numeroPaginas;
    boolean aberto;

    void abrirlivro() {
        aberto = true;
        System.out.println("Livro aberto!");
    }

    void fecharlivro() {
        aberto = false;
        System.out.println("Livro fechado!");
    }

    void mostrarDetalhes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Páginas: " + numeroPaginas);
        System.out.println("Aberto: " + aberto);
    }
}

