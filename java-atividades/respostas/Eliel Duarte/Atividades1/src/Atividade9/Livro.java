package Atividade9;

public class Livro {
    private String titulo;
    private String autor;
    private int numeroPaginas;
    private boolean estado;

    public Livro( String titulo, String autor, int numeroPaginas, boolean estado){
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
        this.estado = estado;

    }
    public boolean abrirLivro()
    {
        this.estado = true;
        return true;
    }
    public boolean fecharLivro(){
        this.estado = false;
        return false;

    }

    public String mostrarDetalhes() {
        return "Livro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", numeroPaginas=" + numeroPaginas +
                ", estado=" + estado +
                '}';
    }
}
