package atividade07;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("O Pequeno Principe", 1943, "Antoine de Saint-Exupery");
        Livro livro2 = new Livro("A Culpa e das Estrelas", 2012, "John Green");
        Revista revista1 = new Revista("National Geographic", 2023, 380);
        Revista revista2 = new Revista("Galileu", 2024, 1250);

        livro1.exibirInformacoes();
        System.out.println();

        livro2.exibirInformacoes();
        System.out.println();

        revista1.exibirInformacoes();
        System.out.println();

        revista2.exibirInformacoes();
    }
}