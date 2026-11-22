package Atividade3;

public class Main {
    public static void main(String[] args){
        Carro carro1 = new Carro("Supertron","Suzuki",1923,false);
        Carro carro2 = new Carro("Hb20","Mishima",1943,true);

        carro1.ligar();
        carro2.desligar();
        carro1.exibirInformacoes();
        carro2.exibirInformacoes();

    }
}

