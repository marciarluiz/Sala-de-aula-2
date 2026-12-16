public class App {
    public static void main(String[] args) throws Exception {
        Cachorro cachorro1 = new Cachorro();
        Cachorro cachorro2 = new Cachorro();
        Cachorro cachorro3 = new Cachorro();

        cachorro1.nome = "Elizeu";
        cachorro1.raca = "Vira lata";
        cachorro1.idade = 27;

        cachorro2.nome = "Mizanga";
        cachorro2.raca = "Poodle";
        cachorro2.idade = 7;

        cachorro3.nome = "Xibanca";
        cachorro3.raca = "Rotviller";
        cachorro3.idade = 17;

        cachorro1.latir();
        cachorro1.brincar();
        cachorro1.exibirDados();

        cachorro2.latir();
        cachorro2.brincar();
        cachorro2.exibirDados();

        cachorro3.latir();
        cachorro3.brincar();
        cachorro3.exibirDados();
    }
}
