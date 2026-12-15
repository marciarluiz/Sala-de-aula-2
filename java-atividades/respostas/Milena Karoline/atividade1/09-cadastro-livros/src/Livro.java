public class Livro {
    private String titulo;
    private Autor autor;
    private Editora editora;
    private int numeroPaginas;
    private boolean aberto;

    public Livro(String titulo, Autor autor, Editora editora, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
        this.numeroPaginas = numeroPaginas;
        this.aberto = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public Editora getEditora() {
        return editora;
    }

    public void setEditora(Editora editora) {
        this.editora = editora;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        if (numeroPaginas > 0) {
            this.numeroPaginas = numeroPaginas;
        }
    }

    public boolean isAberto() {
        return aberto;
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
        String estado = aberto ? "aberto" : "fechado";
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor.getNome() + " (" + autor.getNacionalidade() + ")");
        System.out.println("Editora: " + editora.getNome() + " - " + editora.getCidade());
        System.out.println("Numero de paginas: " + numeroPaginas);
        System.out.println("Estado: " + estado);
    }

    @Override
    public String toString() {
        return "Livro [titulo=" + titulo + ", autor=" + autor.getNome()
                + ", editora=" + editora.getNome() + ", numeroPaginas=" + numeroPaginas + "]";
    }
}
