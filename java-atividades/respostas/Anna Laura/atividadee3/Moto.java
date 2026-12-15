package atividadee3;

public class Moto extends Veiculo {

    // Atributo próprio
    private int cilindros;

    // Construtor
    public Moto(String marca, String modelo, int ano, int cilindros) {
        super(marca, modelo, ano);
        this.cilindros = cilindros;
    }

    // Getter e Setter
    public int getCilindros() {
        return cilindros;
    }

    public void setCilindros(int cilindros) {
        this.cilindros = cilindros;
    }

    // Sobrescrevendo o método ligar
    @Override
    public void ligar() {
        System.out.println("Moto ligada!");
    }

    // Sobrescrevendo o método ExibirInformacoes
    @Override
    public void ExibirInformacoes() {
        super.ExibirInformacoes();
        System.out.println("Cilindros: " + cilindros);
    }
}