package atividade1.exercicio3;

class main {
    public static void main(String[] args) {

        carro carro1 = new carro();
        carro carro2 = new carro();

        carro1.modelo = "Civic";
        carro1.marca = "Honda";
        carro1.ano = 2022;

        carro2.modelo = "Onix";
        carro2.marca = "Chevrolet";
        carro2.ano = 2023;

        carro1.ligar();
        carro1.ligar();
        carro1.desligar();

        carro2.ligar();

        carro1.exibirInformacoes();
        carro2.exibirInformacoes();
    }
}
    
