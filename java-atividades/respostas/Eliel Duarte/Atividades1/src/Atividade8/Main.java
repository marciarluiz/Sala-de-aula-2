package Atividade8;

public class Main {
    public static void main(String[] args){
        Lampada lampada1 = new Lampada("laranja",2,false);
        Lampada lampada2 = new Lampada("Azul",2,true);

        lampada1.ligar();
        lampada2.desligar();

        System.out.println();
    }

}
