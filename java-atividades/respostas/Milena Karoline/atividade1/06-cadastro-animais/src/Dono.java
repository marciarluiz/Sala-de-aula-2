public class Dono {
    private String nome;
    private String telefone;
    private Cachorro cachorro;

    public Dono(String nome, String telefone, Cachorro cachorro) {
        this.nome = nome;
        this.telefone = telefone;
        this.cachorro = cachorro;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Cachorro getCachorro() {
        return cachorro;
    }

    public void setCachorro(Cachorro cachorro) {
        this.cachorro = cachorro;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Telefone: " + telefone);
        System.out.println("Cachorro: " + cachorro.getNome());
    }
}
