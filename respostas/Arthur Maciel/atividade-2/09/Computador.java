public class Computador extends Dispositivo {
    private String sistemaOperacional;

    public Computador(String marca, String sistemaOperacional) {
        super(marca);
        this.sistemaOperacional = sistemaOperacional;
    }

    public String getSistemaOperacional() {
        return sistemaOperacional;
    }

    public void setSistemaOperacional(String sistemaOperacional) {
        this.sistemaOperacional = sistemaOperacional;
    }

    @Override
    public void ligar() {
        setLigado(true);
        System.out.println("Computador iniciando o sistema operacional (" + sistemaOperacional + ")");
    }

    @Override
    public void exibirEstado() {
        String estado = isLigado() ? "Ligado" : "Desligado";
        System.out.println("Computador -> Marca: " + getMarca() + " | SO: " + sistemaOperacional + " | Estado: " + estado);
    }
}