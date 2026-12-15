package atividade09;

public class Livro {
    private String titulo;
    private String autor;
    private int numeroPaginas;
    private boolean aberto; // controla se o livro está aberto ou fechado

    public Livro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
        this.aberto = false;
    }

    public void abrirLivro() {
        if (aberto) {
            System.out.println("\"" + titulo + "\" já está aberto.");
        } else {
            aberto = true;
            System.out.println("\"" + titulo + "\" foi aberto.");
        }
    }

    public void fecharLivro() {
        if (!aberto) {
            System.out.println("\"" + titulo + "\" já está fechado.");
        } else {
            aberto = false;
            System.out.println("\"" + titulo + "\" foi fechado.");
        }
    }

    public void mostrarDetalhes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Páginas: " + numeroPaginas);
        System.out.println("Estado: " + (aberto ? "aberto" : "fechado"));
        System.out.println("-----");
    }
}
