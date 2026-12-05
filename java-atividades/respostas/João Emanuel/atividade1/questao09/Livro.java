public class Livro {
    private String titulo;
    private String autor;
    private int numeroPaginas;

    public Livro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    public void abrirLivro() { System.out.println("Abrindo " + titulo); }

    public void fecharLivro() { System.out.println("Fechando " + titulo); }

    public void mostrarDetalhes() { System.out.println("titulo: " + titulo + " | " + "autor: " + autor + " | " + "numeroPaginas: " + numeroPaginas); }
}
