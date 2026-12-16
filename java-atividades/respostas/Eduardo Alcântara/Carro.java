class Carro {
    String modelo;
    String marca;
    int ano;
    boolean ligado;

    void ligar() {
        if (ligado) {
            System.out.println(modelo + " já está ligado!"); // desafio
        } else {
            ligado = true;
            System.out.println(modelo + " ligado.");
        }
    }

    void desligar() {
        if (!ligado) {
            System.out.println(modelo + " já está desligado!");
        } else {
            ligado = false;
            System.out.println(modelo + " desligado.");
        }
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + marca + " | Modelo: " + modelo + " | Ano: " + ano
                + " | Ligado: " + (ligado ? "sim" : "não"));
    }
}

public class Main {
    public static void main(String[] args) {
        Carro c1 = new Carro();
        c1.marca = "Toyota"; c1.modelo = "Corolla"; c1.ano = 2022;
        Carro c2 = new Carro();
        c2.marca = "Fiat"; c2.modelo = "Argo"; c2.ano = 2020;

        c1.exibirInformacoes();
        c1.ligar();
        c1.ligar();      // tentativa de ligar duas vezes
        c1.exibirInformacoes();
        c1.desligar();

        c2.ligar();
        c2.exibirInformacoes();
        c2.desligar();
        c2.desligar();   // tentativa de desligar duas vezes
    }
}
