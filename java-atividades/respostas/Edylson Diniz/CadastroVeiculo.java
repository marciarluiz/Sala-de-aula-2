public class Carro {

    // Atributos
    private String modelo;
    private String marca;
    private int ano;
    private boolean ligado;

    // Getters e Setters
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public boolean isLigado() {
        return ligado;
    }

    // Métodos
    public void ligar() {
        if (ligado) {
            System.out.println("O " + modelo + " já está ligado.");
        } else {
            ligado = true;
            System.out.println("O " + modelo + " foi ligado.");
        }
    }

    public void desligar() {
        if (!ligado) {
            System.out.println("O " + modelo + " já está desligado.");
        } else {
            ligado = false;
            System.out.println("O " + modelo + " foi desligado.");
        }
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Situação: " + (ligado ? "Ligado" : "Desligado"));
    }

    // Método main
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.setMarca("Toyota");
        carro1.setModelo("Corolla");
        carro1.setAno(2022);

        Carro carro2 = new Carro();
        carro2.setMarca("Volkswagen");
        carro2.setModelo("Gol");
        carro2.setAno(2018);

        System.out.println("=== Estado inicial ===\n");
        carro1.exibirInformacoes();
        System.out.println();
        carro2.exibirInformacoes();

        System.out.println("\n=== Ligando o carro 1 ===\n");
        carro1.ligar();
        carro1.exibirInformacoes();
        System.out.println();
        carro2.exibirInformacoes();

        System.out.println("\n=== Ligando o carro 2 ===\n");
        carro2.ligar();
        carro2.ligar(); // teste: já está ligado
        carro2.exibirInformacoes();

        System.out.println("\n=== Desligando os carros ===\n");
        carro1.desligar();
        carro2.desligar();
        carro2.desligar(); // teste: já está desligado
        System.out.println();
        carro1.exibirInformacoes();
        System.out.println();
        carro2.exibirInformacoes();
    }
}
