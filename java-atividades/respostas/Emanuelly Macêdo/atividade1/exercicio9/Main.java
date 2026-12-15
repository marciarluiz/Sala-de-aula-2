package atividade1.exercicio9;

public class Main {
     public static void main(String[] args) {

        livros livro1 = new livros();
        livros livro2 = new livros();
        livros livro3 = new livros();

        livro1.titulo = "Dom Casmurro";
        livro1.autor = "Machado de Assis";
        livro1.numeroPaginas = 256;

        livro2.titulo = "O Pequeno Príncipe";
        livro2.autor = "Antoine de Saint-Exupéry";
        livro2.numeroPaginas = 96;

        livro3.titulo = "A Hora da Estrela";
        livro3.autor = "Clarice Lispector";
        livro3.numeroPaginas = 88;

        livro1.abrirlivro();
        livro1.fecharlivro();

        livro2.abrirlivro();
        livro3.abrirlivro();

        livro1.mostrarDetalhes();
        livro2.mostrarDetalhes();
        livro3.mostrarDetalhes();
    }
}

