public class Celular {
    private String marca;
    private String modelo;
    private int bateria;

    public Celular(String marca, String modelo, int bateria) {
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
    }

    public void ligar() {
        System.out.println("Iniciando o " + modelo + "...");
    }

    public void carregarBateria() {
        bateria = 100;
        System.out.println(modelo + " com a bateria cheia: " + bateria + "%");
    }

    public void exibirInformacoes() {
        System.out.printf("%s %s | bateria em %d%%%n", marca, modelo, bateria);
    }
}
