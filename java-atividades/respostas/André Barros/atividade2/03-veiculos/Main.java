class Veiculo {
    private String marca, modelo; private int ano;
    public Veiculo(String marca, String modelo, int ano) { this.marca = marca; this.modelo = modelo; this.ano = ano; }
    public void ligar() { System.out.println("Veículo ligado."); }
    public void exibirInformacoes() { System.out.printf("%s %s, %d%n", marca, modelo, ano); }
}
class Carro extends Veiculo {
    private int numeroPortas;
    public Carro(String marca, String modelo, int ano, int numeroPortas) { super(marca, modelo, ano); this.numeroPortas = numeroPortas; }
    @Override public void ligar() { System.out.println("Carro ligado!"); }
    @Override public void exibirInformacoes() { super.exibirInformacoes(); System.out.println("Portas: " + numeroPortas); }
}
class Moto extends Veiculo {
    private int cilindradas;
    public Moto(String marca, String modelo, int ano, int cilindradas) { super(marca, modelo, ano); this.cilindradas = cilindradas; }
    @Override public void ligar() { System.out.println("Moto ligada!"); }
    @Override public void exibirInformacoes() { super.exibirInformacoes(); System.out.println("Cilindradas: " + cilindradas); }
}
public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Fiat", "Argo", 2022, 4); Moto moto = new Moto("Honda", "CG", 2023, 160);
        carro.exibirInformacoes(); carro.ligar(); moto.exibirInformacoes(); moto.ligar();
    }
}
