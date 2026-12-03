package Atividade_03;

public class Moto extends Veiculo {

    private int cilindradas;

    // Construtor
    public Moto(String marca, String modelo, int ano,
                int cilindradas) {
        super(marca, modelo, ano);
        this.cilindradas = cilindradas;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }

    // Sobrescrita do método ligar
    @Override
    public void ligar() {
        System.out.println("Moto ligada!");
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Cilindradas: " + cilindradas);
    }
}
