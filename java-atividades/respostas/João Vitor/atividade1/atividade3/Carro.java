// Atividade 3 - carro que liga e desliga sem repetir o estado
public class Carro {
    String modelo;
    String marca;
    int ano;
    boolean ligado;

    Carro(String modelo, String marca, int ano) {
        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
        this.ligado = false;
    }

    void ligar() {
        if (ligado) {
            System.out.println(modelo + " já estava ligado, nada a fazer.");
        } else {
            ligado = true;
            System.out.println("Vrum! O " + modelo + " foi ligado.");
        }
    }

    void desligar() {
        if (!ligado) {
            System.out.println(modelo + " já estava desligado.");
        } else {
            ligado = false;
            System.out.println("O " + modelo + " foi desligado.");
        }
    }

    void exibirInformacoes() {
        String estado = ligado ? "ligado" : "desligado";
        System.out.printf("%s %s (%d) - atualmente %s%n", marca, modelo, ano, estado);
    }
}
