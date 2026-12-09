public class Dono {
    private String nome;
    private Cachorro cachorro;

    public Dono(String nome, Cachorro cachorro) {
        this.nome = nome;
        this.cachorro = cachorro;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Cachorro getCachorro() {
        return cachorro;
    }

    public void setCachorro(Cachorro cachorro) {
        this.cachorro = cachorro;
    }

    public void chamarCachorro() {
        System.out.println(nome + " chamou o cachorro:");
        cachorro.emitirSom();
    }
}
