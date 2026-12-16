package exercicio9;
public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro();
        livro1.titulo = "Dom Casmurro";
        livro1.autor = "Machado de Assis";
        livro1.numeroPaginas = 256;

        Livro livro2 = new Livro();
        livro2.titulo = "O Hobbit";
        livro2.autor = "J.R.R. Tolkien";
        livro2.numeroPaginas = 336;

        Livro livro3 = new Livro();
        livro3.titulo = "Clean Code";
        livro3.autor = "Robert C. Martin";
        livro3.numeroPaginas = 464;

        livro1.mostrarDetalhes();
        livro1.abrirLivro();
        livro1.fecharLivro();

        System.out.println("---");

        livro2.mostrarDetalhes();
        livro3.mostrarDetalhes();
    }
}