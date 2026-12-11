public class Main {
    public static void main(String[] args) {
        Celular a = new Celular("Samsung", "A15", 20);
        Celular b = new Celular("Motorola", "G54", 0);
        a.exibirInformacoes(); b.exibirInformacoes();
        a.ligar(); b.ligar();
        a.carregarBateria(); b.carregarBateria();
        a.exibirInformacoes(); b.exibirInformacoes(); b.ligar();
    }
}
