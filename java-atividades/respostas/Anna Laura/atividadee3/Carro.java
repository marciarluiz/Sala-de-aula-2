package atividadee3;

public class Carro extends Veiculo {

    // Atributo próprio
    private int numeroPortas;

    // Construtor
    public Carro(String marca, String modelo, int ano, int numeroPortas) {
        super(marca, modelo, ano);
        this.numeroPortas = numeroPortas;
    }

    // Getter e Setter
    public int getNumeroPortas() {
        return numeroPortas;
    }

    public void setNumeroPortas(int numeroPortas) {
        this.numeroPortas = numeroPortas;
    }

    // Sobrescrevendo o método ligar
    @Override
    public void ligar() {
        System.out.println("Carro ligado!");
    }

    // Sobrescrevendo o método ExibirInformacoes
    @Override
    public void ExibirInformacoes() {
        super.ExibirInformacoes();
        System.out.println("Número de portas: " + numeroPortas);
    }
}
