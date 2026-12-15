class Livro {
    // Atributos
    String titulo;
    String autor;
    int numeroPaginas;

    // Construtor
    Livro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    // Métodos
    void abrirLivro() {
        System.out.println("Abrindo o livro \"" + titulo + "\"...");
    }

    void fecharLivro() {
        System.out.println("Fechando o livro \"" + titulo + "\".");
    }

    void mostrarDetalhes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Número de páginas: " + numeroPaginas);
        System.out.println("-----------------------------");
    }
}

public class Atividade9 {
    public static void main(String[] args) {
        // 1 e 2. Três livros com informações diferentes
        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis", 256);
        Livro livro2 = new Livro("O Cortiço", "Aluísio Azevedo", 224);
        Livro livro3 = new Livro("Capitães da Areia", "Jorge Amado", 280);

        // 3. Mostrar os detalhes de cada livro
        System.out.println("=== Detalhes dos livros ===");
        livro1.mostrarDetalhes();
        livro2.mostrarDetalhes();
        livro3.mostrarDetalhes();

        // 4. Demonstrar abrir e fechar
        System.out.println("=== Abrindo e fechando ===");
        livro1.abrirLivro();
        livro1.fecharLivro();

        livro2.abrirLivro();
        livro2.fecharLivro();

        livro3.abrirLivro();
        livro3.fecharLivro();
    }
}