package atividade03;

public class Moto extends Veiculo {
    private int cilindros;

    public Moto(String marca, String modelo, int ano, int cilindros) {
        super(marca, modelo, ano);
        this.cilindros = cilindros;
    }

    public int getCilindros() {
        return cilindros;
    }

    public void setCilindros(int cilindros) {
        this.cilindros = cilindros;
    }

    @Override
    public void ligar() {
        System.out.println("Moto ligada!");
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("=== Moto ===");
        super.exibirInformacoes();
        System.out.println("Cilindros: " + cilindros);
    }
}
