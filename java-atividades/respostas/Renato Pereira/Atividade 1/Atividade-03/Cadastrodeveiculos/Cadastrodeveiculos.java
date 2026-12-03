package Cadastrodeveiculos;
public class Cadastrodeveiculos {

    // Atributos
    String modelo;
    String marca;
    int ano;
    boolean ligado;

    // Construtor
    public void Cadastrodeveiculos() {
        this.modelo = " ";
        this.marca = " ";
        this.ano = 0;
        this.ligado = false;
    }

    // Método ligar
    public void ligar() {
        if (ligado == false) {
            ligado = true;
            System.out.println("O carro foi ligado!");
        } else {
            System.out.println("O carro já está ligado!");
        }
    }

    // Método desligar
    public void desligar() {
        if (ligado == true) {
            ligado = false;
            System.out.println("O carro foi desligado!");
        } else {
            System.out.println("O carro já está desligado!");
        }
    }

    // Método exibirInformacoes
    public void exibirInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Marca: " + marca);
        System.out.println("Ano: " + ano);
        System.out.println("Ligado: " + ligado);
    }
}
