package Atividade2.Exercicio7;

public class Main {
    public static void main(String[] args) {
        Livro livro1 =
                new Livro("Dom Casmurro", 1899, "Machado de Assis");

        Livro livro2 =
                new Livro("O Pequeno Príncipe", 1943, "Saint-Exupéry");

        Revista revista1 =
                new Revista("Ciência Hoje", 2024, 10);

        Revista revista2 =
                new Revista("Tecnologia", 2025, 15);

        System.out.println("Prazo do livro 1: " +
                livro1.calcularPrazoEmprestimo() + " dias");

        System.out.println("Prazo do livro 2: " +
                livro2.calcularPrazoEmprestimo() + " dias");

        System.out.println("Prazo da revista 1: " +
                revista1.calcularPrazoEmprestimo() + " dias");

        System.out.println("Prazo da revista 2: " +
                revista2.calcularPrazoEmprestimo() + " dias");
    }
}
