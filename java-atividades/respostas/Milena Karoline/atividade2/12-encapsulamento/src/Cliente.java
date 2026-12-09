public class Cliente {
    private String nome;
    private String cpf;
    private ContaBancaria conta;

    public Cliente(String nome, String cpf, ContaBancaria conta) {
        this.nome = nome;
        this.cpf = cpf;
        this.conta = conta;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public ContaBancaria getConta() {
        return conta;
    }

    public void setConta(ContaBancaria conta) {
        this.conta = conta;
    }

    public void exibirDados() {
        System.out.println("Cliente: " + nome + " - CPF: " + cpf);
        conta.exibirSaldo();
    }
}
