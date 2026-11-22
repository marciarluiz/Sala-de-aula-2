package Atividade5;

public class Main {

    public static void main(String[] args){
    Celular celular1 = new Celular("Samsung","A23",23.5,false);
    Celular celular2 = new Celular("LG","k28",50.0,true);
    Celular celular3 = new Celular("Apple","Iphone7",0.5,false);



    celular1.ligar();
    celular3.ligar();
    celular1.carregarBateria(23.4);
    celular2.carregarBateria(2.0);
    celular3.carregarBateria(1);

    celular1.exibirInformacoes();
    celular2.exibirInformacoes();
    celular3.exibirInformacoes();
    }
}
