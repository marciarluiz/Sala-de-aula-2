 public class Main {
    public static void main(String[] args) {
        // Criando objetos individualmente
        Livro livro1 = new Livro("O Senhor dos Anéis", 1954, "J.R.R. Tolkien");
        Livro livro2 = new Livro("Dom Casmurro", 1899, "Machado de Assis");

        Revista revista1 = new Revista("SuperInteressante", 2024, 452);
        Revista revista2 = new Revista("National Geographic", 2023, 310);

        System.out.println("=== LIVRO 1 ===");
        livro1.exibirInformacoes();

        System.out.println("\n=== LIVRO 2 ===");
        livro2.exibirInformacoes();

        System.out.println("\n=== REVISTA 1 ===");
        revista1.exibirInformacoes();

        System.out.println("\n=== REVISTA 2 ===");
        revista2.exibirInformacoes();
    }
}

