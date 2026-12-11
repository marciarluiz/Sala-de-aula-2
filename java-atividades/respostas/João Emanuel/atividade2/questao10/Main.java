public class Main {
    public static void main(String[] args) {
        Onibus o1 = new Onibus("Urbano", 40, 4.5);
        Onibus o2 = new Onibus("Rodoviário", 46, 35);
        Bicicleta b1 = new Bicicleta("Caloi", 1, "Montanha");
        Bicicleta b2 = new Bicicleta("Monark", 1, "Urbana");
        o1.mover(); o1.exibirInformacoes(); o2.mover(); o2.exibirInformacoes();
        b1.mover(); b1.exibirInformacoes(); b2.mover(); b2.exibirInformacoes();
    }
}
