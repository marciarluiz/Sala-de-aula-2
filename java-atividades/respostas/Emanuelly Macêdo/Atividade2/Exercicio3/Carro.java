package Atividade2.Exercicio3;

public class Carro extends Veiculo {
    private int numeroPortas;

    public Carro(String marca, String modelo, int ano,
                 int numeroPortas) {
        super(marca, modelo, ano);
        this.numeroPortas = numeroPortas;
    }
    public void ligar() {
        System.out.println("Carro ligado!");
    }
}
