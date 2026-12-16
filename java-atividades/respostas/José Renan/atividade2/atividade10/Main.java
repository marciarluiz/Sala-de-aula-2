public class Main {
    public static void main(String[] args) {
        Onibus torino = new Onibus("Marcopolo Torino", 45, 4.50);
        Onibus volvo = new Onibus("Volvo B270F", 38, 5.00);
        Bicicleta caloi = new Bicicleta("Caloi Explorer", 1, "Mountain bike");
        Bicicleta monark = new Bicicleta("Monark Barra Circular", 1, "Urbana");
        torino.exibirInformacoes(); torino.mover();
        volvo.exibirInformacoes(); volvo.mover();
        caloi.exibirInformacoes(); caloi.mover();
        monark.exibirInformacoes(); monark.mover();
    }
}
