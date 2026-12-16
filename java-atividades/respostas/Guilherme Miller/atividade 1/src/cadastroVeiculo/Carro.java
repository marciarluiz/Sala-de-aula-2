package cadastroVeiculo;

public class Carro {
    public String modelo;
    public String marca;
    public int ano;
    public boolean ligado;

    public Carro(
            String modelo,
            String marca,
            int ano,
            boolean ligado) {
        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
        this.ligado = ligado;
    }

    public void ligar() {
        if (ligado) {
            System.out.println("O carro já está ligado!");
            return;
        }

        System.out.println("Carro ligado!");
        this.ligado = true;
    }

    public void desligar() {
        if (!ligado) {
            System.out.println("O carro já está desligado!");
            return;
        }
        System.out.println("Carro desligado!");
        this.ligado = false;
    }

    public void exibirInformacoes() {
        System.out.println("\n===== Carro =====");
        System.out.println("Modelo: " + modelo);
        System.out.println("Marca: " + marca);
        System.out.println("Ano: " + ano);
        System.out.println("Ligado: " + (ligado ? "Sim" : "Não"));
    }
}
