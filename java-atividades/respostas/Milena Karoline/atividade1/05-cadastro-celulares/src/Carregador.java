public class Carregador {
    private String marca;
    private int potencia;

    public Carregador(String marca, int potencia) {
        this.marca = marca;
        this.potencia = potencia;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public void carregarCelular(Celular celular) {
        System.out.println("Carregando celular com carregador " + marca + "...");
        celular.carregarBateria(20);
    }

    public void exibirDados() {
        System.out.println("Marca: " + marca);
        System.out.println("Potencia: " + potencia + "W");
    }
}
