package Atividade_09;

public class Computador extends Dispositivo {

    private String sistemaOperacional;

    // Construtor
    public Computador(String marca, String sistemaOperacional) {
        super(marca);
        this.sistemaOperacional = sistemaOperacional;
    }

    // Getter e setter
    public String getSistemaOperacional() {
        return sistemaOperacional;
    }

    public void setSistemaOperacional(String sistemaOperacional) {
        this.sistemaOperacional = sistemaOperacional;
    }

    // Sobrescrita do método ligar
    @Override
    public void ligar() {
        super.ligar();
        System.out.println("Computador iniciando o sistema operacional "
                + sistemaOperacional);
    }

    @Override
    public void exibirEstado() {
        super.exibirEstado();
        System.out.println("Sistema operacional: " + sistemaOperacional);
    }
}
