/*
 * Atividade 10 - Dois ônibus e duas bicicletas.
 */
public class Main {
    public static void main(String[] args) {
        Onibus apache = new Onibus("Caio Apache", 42, 5.25);
        Onibus scania = new Onibus("Scania K230", 36, 6.10);
        Bicicleta oggi = new Bicicleta("Oggi Hacker", 1, "trilha");
        Bicicleta sense = new Bicicleta("Sense Move", 1, "passeio");

        apache.exibirInformacoes();
        apache.mover();
        scania.exibirInformacoes();
        scania.mover();
        oggi.exibirInformacoes();
        oggi.mover();
        sense.exibirInformacoes();
        sense.mover();
    }
}
