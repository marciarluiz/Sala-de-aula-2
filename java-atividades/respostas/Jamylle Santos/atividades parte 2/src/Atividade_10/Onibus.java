package Atividade_10;

public class Onibus extends Transporte {

    private double tarifa;

    // Construtor
    public Onibus(String modelo, int capacidadePassageiros,
                  double tarifa) {
        super(modelo, capacidadePassageiros);
        this.tarifa = tarifa;
    }

    // Getter e setter
    public double getTarifa() {
        return tarifa;
    }

    public void setTarifa(double tarifa) {
        this.tarifa = tarifa;
    }

    // Sobrescrita do método mover
    @Override
    public void mover() {
        System.out.println("Ônibus transportando passageiros");
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.printf("Tarifa: R$ %.2f%n", tarifa);
    }
}
