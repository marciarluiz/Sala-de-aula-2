package Livro;
public class Main {
    public static void main(String[] args) {

        // Criando três objetos da classe Livro
        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis", 256);
        Livro livro2 = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 96);
        Livro livro3 = new Livro("Harry Potter", "J.K. Rowling", 300);

        // Demonstrando o funcionamento do primeiro livro
        System.out.println("LIVRO 1:");
        livro1.abrirLivro();
        livro1.mostrarDetalhes();
        livro1.fecharLivro();

        // Demonstrando o segundo livro
        System.out.println("LIVRO 2:");
        livro2.abrirLivro();
        livro2.mostrarDetalhes();
        livro2.fecharLivro();

        // Demonstrando o terceiro livro
        System.out.println("LIVRO 3:");
        livro3.mostrarDetalhes();
        livro3.abrirLivro();
        livro3.mostrarDetalhes();
        livro3.fecharLivro();
    }
}
