package atividade07;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        Livro livro2 = new Livro("Vidas Secas", 1938, "Graciliano Ramos");
        Revista revista1 = new Revista("Superinteressante", 2024, 450);
        Revista revista2 = new Revista("Veja", 2025, 2900);

        livro1.exibirInformacoes();
        System.out.println("--------------------");
        livro2.exibirInformacoes();
        System.out.println("--------------------");
        revista1.exibirInformacoes();
        System.out.println("--------------------");
        revista2.exibirInformacoes();
    }
}
