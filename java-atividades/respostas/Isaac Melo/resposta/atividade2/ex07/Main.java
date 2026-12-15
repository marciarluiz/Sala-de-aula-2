package ex07;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        Livro livro2 = new Livro("O Cortiço", 1890, "Aluísio Azevedo");
        Revista revista1 = new Revista("Superinteressante", 2024, 450);
        Revista revista2 = new Revista("Veja", 2024, 2900);

        livro1.exibirInformacoes();
        livro2.exibirInformacoes();
        revista1.exibirInformacoes();
        revista2.exibirInformacoes();
    }
}