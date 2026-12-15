public class Main {
    public static void main(String[] args) {
        Cachorro cachorro1 = new Cachorro("Rex", "Pastor Alemao", 5);
        Cachorro cachorro2 = new Cachorro("Luna", "Poodle", 3);
        Cachorro cachorro3 = new Cachorro("Thor", "Labrador", 2);
        Dono dono1 = new Dono("Carlos Souza", "(83) 99999-0000", cachorro1);
        Brinquedo brinquedo1 = new Brinquedo("Bolinha", "Bola", cachorro1);

        cachorro1.exibirDados();
        cachorro1.latir();
        cachorro1.brincar();
        cachorro2.exibirDados();
        cachorro2.latir();
        cachorro2.brincar();
        cachorro3.exibirDados();
        cachorro3.latir();
        cachorro3.brincar();

        dono1.exibirDados();
        brinquedo1.exibirDados();
    }
}
