public class Sistema {
    private String nome;
    private String versao;

    public Sistema(String nome, String versao) {
        this.nome = nome;
        this.versao = versao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getVersao() {
        return versao;
    }

    public void setVersao(String versao) {
        this.versao = versao;
    }

    public void iniciar() {
        System.out.println("Sistema " + nome + " versao " + versao + " iniciado.");
    }

    public void exibirInformacoes() {
        System.out.println("Sistema: " + nome + " - Versao: " + versao);
    }
}
