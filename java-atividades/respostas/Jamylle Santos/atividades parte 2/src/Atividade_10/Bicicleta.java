package Atividade_10;

public class Bicicleta extends Transporte {

    private String tipo;

    // Construtor
    public Bicicleta(String modelo, int capacidadePassageiros,
                     String tipo) {
        super(modelo, capacidadePassageiros);
        this.tipo = tipo;
    }

    // Getter e setter
    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    // Sobrescrita do método mover
    @Override
    public void mover() {
        System.out.println("Bicicleta em movimento");
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Tipo: " + tipo);
    }
}
