public class Carro {
    // Atributos (estado do objeto)
    private String marca;
    private String modelo;
    private int velocidadeAtual;

    // Construtor
    public Carro(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidadeAtual = 0;
    }

    // Métodos (comportamentos do objeto)
    public void acelerar(int incremento) {
        if (incremento > 0) {
            this.velocidadeAtual += incremento;
        }
    }

    public void exibirStatus() {
        System.out.println(marca + " " + modelo + " - Velocidade: " + velocidadeAtual + " km/h");
    }

    public static void main(String[] args) {
        // Instâncias (objetos) criadas a partir do modelo da classe Carro
        Carro carro1 = new Carro("Toyota", "Corolla");
        Carro carro2 = new Carro("Honda", "Civic");

        carro1.acelerar(60);
        carro2.acelerar(40);

        carro1.exibirStatus();
        carro2.exibirStatus();
    }
}