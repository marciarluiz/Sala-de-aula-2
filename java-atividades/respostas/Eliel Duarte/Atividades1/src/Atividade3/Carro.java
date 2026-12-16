package Atividade3;

public class Carro {
    private String modelo;
    private String marca;
    private int ano;
    private boolean estado;

    public Carro(String modelo, String marca, int ano, boolean estado){
        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
        this.estado = estado;

    }
    public void ligar(){
    this.estado = true;

    }
    public void desligar(){
    this.estado = false;

    }
    public void exibirInformacoes(){
        System.out.println("Modelo:" + modelo);
        System.out.println("Marca:" + marca);
        System.out.println("Ano:" + ano);
        System.out.println("Estado:" + estado);


    }
}
