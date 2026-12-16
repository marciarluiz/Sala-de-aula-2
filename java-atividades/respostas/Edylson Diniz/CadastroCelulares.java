public class Celular {

    // Atributos
    private String marca;
    private String modelo;
    private int bateria; // porcentagem de 0 a 100
    private boolean ligado;

    // Getters e Setters
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getBateria() {
        return bateria;
    }

    public void setBateria(int bateria) {
        if (bateria >= 0 && bateria <= 100) {
            this.bateria = bateria;
        } else {
            System.out.println("Nível de bateria inválido.");
        }
    }

    public boolean isLigado() {
        return ligado;
    }

    // Métodos
    public void ligar() {
        if (ligado) {
            System.out.println("O " + modelo + " já está ligado.");
        } else if (bateria == 0) {
            System.out.println("O " + modelo + " não pode ser ligado: bateria descarregada.");
        } else {
            ligado = true;
            System.out.println("O " + modelo + " foi ligado.");
        }
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Bateria: " + bateria + "%");
        System.out.println("Situação: " + (ligado ? "Ligado" : "Desligado"));
    }

    public void carregarBateria() {
        if (bateria == 100) {
            System.out.println("O " + modelo + " já está com a bateria completa.");
            return;
        }

        System.out.println("Carregando o " + modelo + "... (nível inicial: " + bateria + "%)");
        while (bateria
