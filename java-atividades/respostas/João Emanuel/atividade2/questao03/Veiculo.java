public class Veiculo {
    private String marca;
    private String modelo;
    private int ano;

    public Veiculo(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public void ligar() { System.out.println("Veículo ligado"); }

    public void exibirInformacoes() { System.out.println("marca: " + marca + " | " + "modelo: " + modelo + " | " + "ano: " + ano); }
}
