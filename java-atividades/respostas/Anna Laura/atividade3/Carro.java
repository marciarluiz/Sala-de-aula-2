package atividade3;

public class Carro {
    String modelo;
    String marca;
    int ano;
    boolean ligado;

public void ligar(){
    if (ligado == true) {
        System.out.println("O carro já está ligado!");
    } else { 
        ligado = true;
        System.out.println("O carro está ligado");
}
}

public void desligar(){
    if (ligado == false) {
        System.out.println("O carro já está desligado!");
    } else {
        ligado = false;
        System.out.println("O carro foi desligado!");
    }
}

public void exibirInformacoes(){
    System.out.println("Modelo: " + modelo);
    System.out.println("Marca: " + marca);
    System.out.println("Ano: " + ano);
    System.out.println("Ligado: " + ligado);
}

public static void main(String[] args) {
    Carro carro1 = new Carro();
    carro1.modelo = "Civic";
    carro1.marca = "Honda";
    carro1.ano = 2020;
    
    Carro carro2 = new Carro();
    carro2.modelo = "Corolla";
    carro2.marca = "Toyota";
    carro2.ano = 2021;


    carro1.exibirInformacoes();
    carro1.ligar();
    carro1.ligar();
    carro1.desligar();
    
    System.out.println();

    carro2.exibirInformacoes();
    carro2.desligar();
    carro2.ligar();
}
}