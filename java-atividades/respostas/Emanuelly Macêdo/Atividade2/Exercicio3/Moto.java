package Atividade2.Exercicio3;

public class Moto extends Veiculo {
    private int cilindradas;

    public Moto(String marca, String modelo, int ano,
                int cilindradas) {
        super(marca, modelo, ano);
        this.cilindradas = cilindradas;
    }

    public void ligar() {
        System.out.println("Moto ligada!");
    }
}
