package atividade09;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis", 256);
        Livro livro2 = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 96);
        Livro livro3 = new Livro("Clean Code", "Robert C. Martin", 464);

        livro1.mostrarDetalhes();
        livro2.mostrarDetalhes();
        livro3.mostrarDetalhes();

        livro1.abrirLivro();
        livro1.abrirLivro();
        livro1.mostrarDetalhes();
        livro1.fecharLivro();

        livro2.abrirLivro();
        livro2.fecharLivro();
        livro3.fecharLivro();
    }
}
