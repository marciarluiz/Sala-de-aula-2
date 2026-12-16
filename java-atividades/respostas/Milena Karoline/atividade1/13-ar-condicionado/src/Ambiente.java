public class Ambiente {
    private String nome;
    private ArCondicionado arCondicionado;

    public Ambiente(String nome, ArCondicionado arCondicionado) {
        this.nome = nome;
        this.arCondicionado = arCondicionado;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArCondicionado getArCondicionado() {
        return arCondicionado;
    }

    public void setArCondicionado(ArCondicionado arCondicionado) {
        this.arCondicionado = arCondicionado;
    }

    public void mostrarAmbiente() {
        System.out.println("Ambiente: " + nome);
        arCondicionado.mostrarEstado();
    }

    @Override
    public String toString() {
        return "Ambiente [nome=" + nome + ", arCondicionado=" + arCondicionado + "]";
    }
}
