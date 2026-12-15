public class Canal {
    private int numero;
    private String nome;

    public Canal(int numero, String nome) {
        this.numero = numero;
        this.nome = nome;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        if (numero >= 1) {
            this.numero = numero;
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Canal [numero=" + numero + ", nome=" + nome + "]";
    }
}
