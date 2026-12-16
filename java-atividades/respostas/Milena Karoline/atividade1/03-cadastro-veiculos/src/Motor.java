public class Motor {
    private String tipo;
    private int potencia;
    private Carro carro;

    public Motor(String tipo, int potencia, Carro carro) {
        this.tipo = tipo;
        this.potencia = potencia;
        this.carro = carro;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public Carro getCarro() {
        return carro;
    }

    public void setCarro(Carro carro) {
        this.carro = carro;
    }

    public void exibirDados() {
        System.out.println("Tipo: " + tipo);
        System.out.println("Potencia: " + potencia + " cv");
        System.out.println("Carro: " + carro.getModelo());
    }
}
