public class Livro {
    private String titulo;
    private String autor;
    private int numeroPaginas;
    private boolean aberto;

    public Livro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
        this.aberto = false;
    }

    public void abrirLivro() {
        aberto = true;
        System.out.println("Você abriu \"" + titulo + "\".");
    }

    public void fecharLivro() {
        aberto = false;
        System.out.println("Você fechou \"" + titulo + "\".");
    }

    public void mostrarDetalhes() {
        System.out.printf("\"%s\", de %s, %d páginas (%s)%n",
                titulo, autor, numeroPaginas, aberto ? "aberto" : "fechado");
    }
}
