package Atividade_07;

public class Main {
    public static void main(String[] args) {

        // Criando os livros
        Livro livro1 = new Livro(
                "Dom Casmurro", 1899, "Machado de Assis");

        Livro livro2 = new Livro(
                "O Pequeno Príncipe", 1943, "Antoine de Saint-Exupéry");

        // Criando as revistas
        Revista revista1 = new Revista(
                "Ciência Hoje", 2026, 10);

        Revista revista2 = new Revista(
                "Superinteressante", 2026, 20);

        // Exibindo os livros
        System.out.println("LIVROS");

        livro1.exibirInformacoes();

        System.out.println("--------------------");

        livro2.exibirInformacoes();

        System.out.println("--------------------");

        // Exibindo as revistas
        System.out.println("REVISTAS");

        revista1.exibirInformacoes();

        System.out.println("--------------------");

        revista2.exibirInformacoes();
    }
}
