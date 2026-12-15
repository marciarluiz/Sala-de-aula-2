public class Carro {
    String modelo;
    String marca;
    int ano;
    boolean ligado;

    void ligar() {
        if (ligado) {
            System.out.println(modelo + " já está ligado!");
        } else {
            ligado = true;
            System.out.println(modelo + " ligado!");
        }
    }

    void desligar() {
        if (ligado) {
            ligado = false;
            System.out.println(modelo + " desligado!");
        } else {
            System.out.println(modelo + " já está desligado!");
        }
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + marca + ", modelo: " + modelo + ", ano: " + ano + ", ligado: " + ligado);
    }

    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.marca = "Fiat";
        carro1.modelo = "Uno";
        carro1.ano = 2010;
        carro1.ligado = false;

        Carro carro2 = new Carro();
        carro2.marca = "Honda";
        carro2.modelo = "Civic";
        carro2.ano = 2020;
        carro2.ligado = false;

        carro1.exibirInformacoes();
        carro2.exibirInformacoes();

        carro1.ligar();
        carro1.ligar();
        carro2.ligar();

        carro1.exibirInformacoes();
        carro2.exibirInformacoes();

        carro1.desligar();
        carro1.desligar();
        carro1.exibirInformacoes();
    }
}