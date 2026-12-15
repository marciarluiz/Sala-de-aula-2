public class Celular {
    // Atributos da classe
    String marca;
    String modelo;
    int bateria; // Representa a porcentagem da bateria (0 a 100)

    // Método para simular o uso do celular (gasta bateria)
    public void ligar() {
        if (bateria > 0) {
            System.out.println("O " + marca + " " + modelo + " está ligado e pronto para uso.");
            bateria -= 10; // Gasta 10% de bateria ao ligar/usar
            if (bateria < 0) bateria = 0;
        } else {
            System.out.println("O " + marca + " " + modelo + " está com a bateria descarregada! Não é possível ligar.");
        }
    }

    // Método para carregar a bateria do celular
    public void carregarBateria(int quantidade) {
        bateria += quantidade;
        if (bateria > 100) {
            bateria = 100; // O limite máximo da bateria é 100%
        }
        System.out.println("Carregando o " + marca + " " + modelo + "... Bateria atual: " + bateria + "%");
    }

    // Método para exibir as informações do aparelho
    public void exibirInformacoes() {
        System.out.println("----------------------------------------");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Nível de Bateria: " + bateria + "%");
        System.out.println("----------------------------------------");
    }

    // Método principal (main) para executar o programa
    public static void main(String[] args) {
        // 1 e 2. Criando dois objetos da classe Celular e atribuindo informações diferentes
        Celular celular1 = new Celular();
        celular1.marca = "Apple";
        celular1.modelo = "iPhone 15";
        celular1.bateria = 45; // Nível inicial de bateria

        Celular celular2 = new Celular();
        celular2.marca = "Samsung";
        celular2.modelo = "Galaxy S24";
        celular2.bateria = 15; // Nível inicial de bateria

        // 3. Apresentando as informações dos dois aparelhos
        System.out.println("=== INFORMAÇÕES INICIAIS DOS APARELHOS ===");
        celular1.exibirInformacoes();
        celular2.exibirInformacoes();

        // Simulando uso (ligar)
        System.out.println("\n=== USANDO OS APARELHOS ===");
        celular1.ligar();
        celular2.ligar();

        // 4. Simulando o carregamento da bateria de cada celular
        System.out.println("\n=== SIMULANDO O CARREGAMENTO ===");
        celular1.carregarBateria(40); // Adiciona 40% de bateria
        celular2.carregarBateria(70); // Adiciona 70% de bateria

        // Exibindo as informações finais atualizadas
        System.out.println("\n=== INFORMAÇÕES APÓS O CARREGAMENTO ===");
        celular1.exibirInformacoes();
        celular2.exibirInformacoes();
    }
}