public class Celular {
    private String marca, modelo;
    private int bateria;
    public Celular(String marca, String modelo, int bateria) {
        this.marca = marca; this.modelo = modelo; this.bateria = Math.max(0, Math.min(100, bateria));
    }
    public void ligar() {
        if (bateria > 0) System.out.println(modelo + " ligado.");
        else System.out.println(modelo + " está sem bateria.");
    }
    public void carregarBateria() { bateria = Math.min(100, bateria + 20); }
    public void exibirInformacoes() { System.out.printf("%s %s — bateria: %d%%%n", marca, modelo, bateria); }
    public static void main(String[] args) {
        Celular c1 = new Celular("Samsung", "A55", 35);
        Celular c2 = new Celular("Motorola", "Edge 40", 80);
        c1.exibirInformacoes(); c1.ligar(); c1.carregarBateria(); c1.exibirInformacoes();
        c2.exibirInformacoes(); c2.carregarBateria(); c2.exibirInformacoes();
    }
}
