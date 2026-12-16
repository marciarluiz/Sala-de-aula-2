public class Carro {
    // Atributos da classe
    String modelo;
    String marca;
    int ano;
    boolean ligado = false; // Inicia desligado por padrão

    // Método para ligar o carro (com a regra do desafio)
    public void ligar() {
        if (ligado) {
            System.out.println("Atenção: O " + marca + " " + modelo + " já está ligado!");
        } else {
            ligado = true;
            System.out.println("Vrum! O " + marca + " " + modelo + " foi ligado com sucesso.");
        }
    }

    // Método para desligar o carro
    public void desligar() {
        if (!ligado) {
            System.out.println("Atenção: O " + marca + " " + modelo + " já está desligado!");
        } else {
            ligado = false;
            System.out.println("O " + marca + " " + modelo + " foi desligado.");
        }
    }

    // Método para exibir as informações do carro
    public void exibirInformacoes() {
        String status = ligado ? "Ligado" : "Desligado";
        System.out.println("----------------------------------------");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Status atual: " + status);
        System.out.println("----------------------------------------");
    }

    // Método principal (main) para demonstrar o funcionamento
    public static void main(String[] args) {
        // 1. Criando dois objetos da classe Carro
        Carro carro1 = new Carro();
        carro1.marca = "Toyota";
        carro1.modelo = "Corolla";
        carro1.ano = 2024;

        Carro carro2 = new Carro();
        carro2.marca = "Honda";
        carro2.modelo = "Civic";
        carro2.ano = 2023;

        // 3. Demonstrando o funcionamento dos métodos
        System.out.println("=== DEMONSTRAÇÃO DO CARRO 1 ===");
        carro1.exibirInformacoes();
        
        carro1.ligar(); // Liga o carro pela primeira vez
        carro1.ligar(); // TESTE DO DESAFIO: Tentando ligar novamente sem desligar
        
        carro1.exibirInformacoes();
        carro1.desligar(); // Desliga o carro

        System.out.println("\n=== DEMONSTRAÇÃO DO CARRO 2 ===");
        carro2.exibirInformacoes();
        
        carro2.ligar(); // Liga o carro
        carro2.desligar(); // Desliga o carro
        carro2.ligar(); // Liga novamente (agora permitido, pois foi desligado antes)
        
        carro2.exibirInformacoes();
    }
}