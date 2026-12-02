class Transporte {
    private String modelo; private int capacidadePassageiros;
    public Transporte(String modelo, int capacidadePassageiros) { this.modelo = modelo; this.capacidadePassageiros = capacidadePassageiros; }
    public void mover() { System.out.println("Transporte em movimento."); }
    public void exibirInformacoes() { System.out.printf("%s — capacidade: %d passageiros%n", modelo, capacidadePassageiros); }
}
class Onibus extends Transporte {
    private double tarifa;
    public Onibus(String modelo, int capacidade, double tarifa) { super(modelo, capacidade); this.tarifa = tarifa; }
    @Override public void mover() { System.out.println("Ônibus transportando passageiros"); }
    @Override public void exibirInformacoes() { super.exibirInformacoes(); System.out.printf("Tarifa: R$ %.2f%n", tarifa); }
}
class Bicicleta extends Transporte {
    private String tipo;
    public Bicicleta(String modelo, int capacidade, String tipo) { super(modelo, capacidade); this.tipo = tipo; }
    @Override public void mover() { System.out.println("Bicicleta em movimento"); }
    @Override public void exibirInformacoes() { super.exibirInformacoes(); System.out.println("Tipo: " + tipo); }
}
public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Urbano", 40, 5.50), onibus2 = new Onibus("Intermunicipal", 45, 12);
        Bicicleta bike1 = new Bicicleta("Aro 29", 1, "montanha"), bike2 = new Bicicleta("Urbana", 1, "passeio");
        onibus1.exibirInformacoes(); onibus1.mover(); onibus2.exibirInformacoes(); onibus2.mover();
        bike1.exibirInformacoes(); bike1.mover(); bike2.exibirInformacoes(); bike2.mover();
    }
}
