public class Carro extends Veiculo {
    private int numeroPortas;

    public Carro(String marca, String modelo, int ano, int numeroPortas) {
        super(marca, modelo, ano);
        this.numeroPortas = numeroPortas;
    }
    public int getNumeroPortas() {
        return numeroPortas;

    }
    public void setNumeroPortas(int numeroPortas) {
        this.numeroPortas = numeroPortas;
    }
    @Override 
    public void ligar() {
        System.out.println("O carro esta ligado.");

    }
    @Override 
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Numero de Portas: " + numeroPortas);
        System.out.println("Status:");
        ligar();
    }
    
}
