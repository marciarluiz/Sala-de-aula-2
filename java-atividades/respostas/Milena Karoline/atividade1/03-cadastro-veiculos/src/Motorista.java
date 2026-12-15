public class Motorista {
    private String nome;
    private String cnh;
    private Carro carro;

    public Motorista(String nome, String cnh, Carro carro) {
        this.nome = nome;
        this.cnh = cnh;
        this.carro = carro;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnh() {
        return cnh;
    }

    public void setCnh(String cnh) {
        this.cnh = cnh;
    }

    public Carro getCarro() {
        return carro;
    }

    public void setCarro(Carro carro) {
        this.carro = carro;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("CNH: " + cnh);
        System.out.println("Carro: " + carro.getModelo());
    }
}
