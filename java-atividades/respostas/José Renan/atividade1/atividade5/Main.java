public class Main {
    public static void main(String[] args) {
        Celular motoG = new Celular("Motorola", "Moto G84", 62);
        Celular redmi = new Celular("Xiaomi", "Redmi Note 13", 35);
        motoG.ligar();
        motoG.exibirInformacoes();
        motoG.carregarBateria();
        redmi.ligar();
        redmi.exibirInformacoes();
        redmi.carregarBateria();
    }
}
