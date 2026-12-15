public class Emprestimo {
    private int codigo;
    private String livro;
    private Usuario usuario;

    public Emprestimo(int codigo, String livro, Usuario usuario) {
        this.codigo = codigo;
        this.livro = livro;
        this.usuario = usuario;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getLivro() {
        return livro;
    }

    public void setLivro(String livro) {
        this.livro = livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void exibir() {
        System.out.println("Emprestimo " + codigo + ": livro '" + livro + "' - Usuario: " + usuario.getNome());
    }
}
