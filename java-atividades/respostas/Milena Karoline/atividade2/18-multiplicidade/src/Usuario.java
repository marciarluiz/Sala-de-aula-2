public class Usuario {
    private String nome;
    private int codigo;

    public Usuario(String nome, int codigo) {
        this.nome = nome;
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void exibir() {
        System.out.println("Usuario: " + nome + " - Codigo: " + codigo);
    }
}
