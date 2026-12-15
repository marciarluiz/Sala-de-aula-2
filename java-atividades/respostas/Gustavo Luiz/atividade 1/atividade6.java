public class Cachorro {
    // Atributos da classe
    String nome;
    String raca;
    int idade;

    // Método para o cachorro latir
    public void latir() {
        System.out.println(nome + " (" + raca + ") diz: Au! Au! Woof!");
    }

    // Método para o cachorro brincar
    public void brincar() {
        System.out.println(nome + " está correndo atrás da bolinha e abanando o rabo! 🐾");
    }

    // Método para exibir os dados do cachorro
    public void exibirDados() {
        System.out.println("----------------------------------------");
        System.out.println("Nome: " + nome);
        System.out.println("Raça: " + raca);
        System.out.println("Idade: " + idade + " ano(s)");
        System.out.println("----------------------------------------");
    }

    // Método principal (main) para executar o programa
    public static void main(String[] args) {
        // 1 e 2. Criando três objetos da classe Cachorro e atribuindo informações diferentes
        Cachorro c1 = new Cachorro();
        c1.nome = "Thor";
        c1.raca = "Golden Retriever";
        c1.idade = 3;

        Cachorro c2 = new Cachorro();
        c2.nome = "Mel";
        c2.raca = "Poodle";
        c2.idade = 5;

        Cachorro c3 = new Cachorro();
        c3.nome = "Bolt";
        c3.raca = "Pastor Alemão";
        c3.idade = 2;

        // 4. Exibindo os dados iniciais dos três animais no terminal
        System.out.println("=== CADASTRO DE DOGUINHOS ===");
        c1.exibirDados();
        c2.exibirDados();
        c3.exibirDados();

        // 3. Executando os métodos de comportamento para cada objeto
        System.out.println("\n=== HORA DA DIVERSÃO E AÇÃO ===");
        
        c1.latir();
        c1.brincar();
        
        System.out.println();
        c2.latir();
        c2.brincar();
        
        System.out.println();
        c3.latir();
        c3.brincar();
    }
}