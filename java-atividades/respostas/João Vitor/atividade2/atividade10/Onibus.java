/*
 * Atividade 10 - Ônibus cobra tarifa dos passageiros.
 */
public class Onibus extends Transporte {
    private double tarifa;

    public Onibus(String modelo, int capacidadePassageiros, double tarifa) {
        super(modelo, capacidadePassageiros);
        this.tarifa = tarifa;
    }

    public double getTarifa() {
        return tarifa;
    }

    public void setTarifa(double tarifa) {
        this.tarifa = tarifa;
    }

    @Override
    public void mover() {
        System.out.println("Ônibus transportando passageiros");
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.printf("   Tarifa da passagem: R$ %.2f%n", tarifa);
    }
}
