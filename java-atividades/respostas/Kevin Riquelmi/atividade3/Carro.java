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
            System.out.println(modelo + " já está ligado!");
        } else {
            ligado = true;
            System.out.println(modelo + " ligado!");
        }
    }

    void desligar() {
        if (!ligado) {
            System.out.println(modelo + " já está desligado!");
        } else {
            ligado = false;
            System.out.println(modelo + " desligado!");
        }
    }

    void exibirInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Marca: " + marca);
        System.out.println("Ano: " + ano);
        System.out.println("Ligado: " + (ligado ? "Sim" : "Não"));
        System.out.println("--------------------");
    }
}
