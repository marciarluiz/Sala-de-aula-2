public class Carro {
    private String modelo;
    private String marca;
    private int ano;
    private boolean ligado;

    public Carro(String modelo, String marca, int ano, boolean ligado) {
        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
        this.ligado = ligado;
    }

    public void ligar() { if (ligado) System.out.println("Carro já ligado"); else ligado = true; }

    public void desligar() { ligado = false; }

    public void exibirInformacoes() { System.out.println("modelo: " + modelo + " | " + "marca: " + marca + " | " + "ano: " + ano + " | " + "ligado: " + ligado); }
}
