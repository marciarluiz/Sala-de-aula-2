public class Carro {
    private String modelo;
    private String marca;
    private int ano;
    private boolean ligado;

    public Carro(String modelo, String marca, int ano) {
        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
        this.ligado = false;
    }

    public void ligar() {
        if (ligado) {
            System.out.println("O " + modelo + " já estava ligado.");
        } else {
            ligado = true;
            System.out.println("Motor do " + modelo + " acionado.");
        }
    }

    public void desligar() {
        if (!ligado) {
            System.out.println("O " + modelo + " já estava desligado.");
        } else {
            ligado = false;
            System.out.println("Motor do " + modelo + " desligado.");
        }
    }

    public void exibirInformacoes() {
        System.out.printf("%s %s (%d) - %s%n", marca, modelo, ano, ligado ? "ligado" : "desligado");
    }
}
