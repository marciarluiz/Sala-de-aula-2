public class Brinquedo {
    private String nome;
    private String tipo;
    private Cachorro cachorro;

    public Brinquedo(String nome, String tipo, Cachorro cachorro) {
        this.nome = nome;
        this.tipo = tipo;
        this.cachorro = cachorro;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Cachorro getCachorro() {
        return cachorro;
    }

    public void setCachorro(Cachorro cachorro) {
        this.cachorro = cachorro;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Tipo: " + tipo);
        System.out.println("Cachorro: " + cachorro.getNome());
    }
}
