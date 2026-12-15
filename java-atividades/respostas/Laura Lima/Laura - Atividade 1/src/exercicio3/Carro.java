package exercicio3;
public class Carro {
    String modelo;
    String marca;
    int ano;
    boolean ligado;

    public void ligar() {
        if (ligado) {
            System.out.println("Aviso: O carro " + modelo + " já está ligado!"); // Desafio
        } else {
            ligado = true;
            System.out.println("O carro " + modelo + " foi ligado.");
        }
    }

    public void desligar() {
        if (!ligado) {
            System.out.println("Aviso: O carro " + modelo + " já está desligado.");
        } else {
            ligado = false;
            System.out.println("O carro " + modelo + " foi desligado.");
        }
    }

    public void exibirInformacoes() {
        String status = ligado ? "Ligado" : "Desligado";
        System.out.println("Marca: " + marca + " | Modelo: " + modelo + " | Ano: " + ano + " | Status: " + status);
    }
}