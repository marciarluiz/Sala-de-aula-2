package atividade1.exercicio13;

public class Main {
    
public static void main(String[] args) {

        ArCondicionado ar = new ArCondicionado();

        ar.marca = "LG";
        ar.temperatura = 24;

        ar.ligar();

        ar.aumentarTemperatura();
        ar.aumentarTemperatura();

        ar.diminuirTemperatura();

        ar.exibirInformacoes();

        ar.desligar();
    }

}