package cadastroCelulares;

public class Celular {
    public String marca;
    public String modelo;
    public int bateria;
    public boolean ligado;

    public Celular(
            String marca,
            String modelo,
            int bateria) {

        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
        this.ligado = false;
    }

    public void ligar() {
        if (ligado) {
            System.out.println("O celualr já está ligado!");
            return;
        }

        ligado = true;
    }

    public void carregarBateria() {
        bateria = 100;
    }

    public void exibirInformacoes() {
        System.out.println("\n===== Celular =====");
        System.out.println("Marca: " + this.marca);
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Bateria: " + this.bateria + "%");
        System.out.println("Ligado: " + (this.ligado ? "Sim" : "Não"));
    }
}