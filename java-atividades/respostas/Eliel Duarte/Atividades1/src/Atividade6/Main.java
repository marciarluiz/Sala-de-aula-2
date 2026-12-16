package Atividade6;

public class Main {
    public static void main(String[] args){

        Cachorro cachorro1 = new Cachorro("Gustavo","Alemão",5);
        Cachorro cachorro2 = new Cachorro("CachorroQuente","Salsicha",1);
        Cachorro cachorro3 = new Cachorro("WistonChuchill demonio","Buldogue",3);

        cachorro1.exibirDados();
        cachorro2.exibirDados();
        cachorro3.exibirDados();

        cachorro1.latir();
        cachorro2.brincar();
    }
}
