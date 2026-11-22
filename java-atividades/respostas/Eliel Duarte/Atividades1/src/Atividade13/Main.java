package Atividade13;

public class Main {

    public static void main(String[] args){
        ArCondicionado arcondicionado1 = new ArCondicionado("Toshiba",12,false);
        ArCondicionado arcondicionado2 = new ArCondicionado("LG",6,true);




        arcondicionado1.ligar();
        arcondicionado2.desligar();

        arcondicionado1.aumentarTemperatura();
        arcondicionado2.diminuirTemperatura();

        arcondicionado1.exibir();
        arcondicionado2.exibir();
    }
}
