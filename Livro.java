package atividade09;

public class Livro {
    String titulo;
    String autor;
    int numeroPaginas;
    boolean aberto;

    void abrirLivro() {
        if (aberto) {
            System.out.println("\"" + titulo + "\" já está aberto.");
        } else {
            aberto = true;
            System.out.println("\"" + titulo + "\" foi aberto.");
        }
    }

    void fecharLivro() {
        if (!aberto) {
            System.out.println("\"" + titulo + "\" já está fechado.");
        } else {
            aberto = false;
            System.out.println("\"" + titulo + "\" foi fechado.");
        }
    }

    void mostrarDetalhes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Páginas: " + numeroPaginas);
        System.out.println("Situação: " + (aberto ? "Aberto" : "Fechado"));
        System.out.println("--------------------");
    }
}
