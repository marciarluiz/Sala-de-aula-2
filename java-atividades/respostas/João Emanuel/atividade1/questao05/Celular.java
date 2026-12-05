public class Celular {
    private String marca;
    private String modelo;
    private int bateria;

    public Celular(String marca, String modelo, int bateria) {
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
    }

    public void ligar() { System.out.println(bateria > 0 ? modelo + " ligado" : "Sem bateria"); }

    public void carregarBateria() { bateria = 100; }

    public void exibirInformacoes() { System.out.println("marca: " + marca + " | " + "modelo: " + modelo + " | " + "bateria: " + bateria); }
}
