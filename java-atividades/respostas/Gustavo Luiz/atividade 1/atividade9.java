public class Livro {
    // Atributos da classe
    String titulo;
    String autor;
    int numeroPaginas;
    boolean aberto = false; // Estado inicial do livro (fechado)

    // Método para abrir o livro
    public void abrirLivro() {
        if (aberto) {
            System.out.println("O livro \"" + titulo + "\" já está aberto.");
        } else {
            aberto = true;
            System.out.println("Você abriu o livro \"" + titulo + "\". Boa leitura! 📖");
        }
    }

    // Método para fechar o livro
    public void fecharLivro() {
        if (!aberto) {
            System.out.println("O livro \"" + titulo + "\" já está fechado.");
        } else {
            aberto = false;
            System.out.println("Você fechou o livro \"" + titulo + "\". 📕");
        }
    }

    // Método para mostrar os detalhes do livro
    public void mostrarDetalhes() {
        String status = aberto ? "Aberto" : "Fechado";
        System.out.println("----------------------------------------");
        System.out.println("Título: " + titulo);
        System.out.println("Autor(a): " + autor);
        System.out.println("Número de Páginas: " + numeroPaginas);
        System.out.println("Estado Atual: " + status);
        System.out.println("----------------------------------------");
    }

    // Método principal (main) para executar o programa
    public static void main(String[] args) {
        // 1 e 2. Cadastrando três livros diferentes criando três objetos
        Livro livro1 = new Livro();
        livro1.titulo = "O Senhor dos Anéis: A Sociedade do Anel";
        livro1.autor = "J.R.R. Tolkien";
        livro1.numeroPaginas = 464;

        Livro livro2 = new Livro();
        livro2.titulo = "Dom Casmurro";
        livro2.autor = "Machado de Assis";
        livro2.numeroPaginas = 256;

        Livro livro3 = new Livro();
        livro3.titulo = "Clean Code: A Handbook of Agile Software Craftsmanship";
        livro3.autor = "Robert C. Martin";
        livro3.numeroPaginas = 425;

        // 3. Utilizando o método mostrarDetalhes() para apresentar os dados iniciais
        System.out.println("=== CATÁLOGO DE LIVROS ===");
        livro1.mostrarDetalhes();
        livro2.mostrarDetalhes();
        livro3.mostrarDetalhes();

        // 4. Demonstrando o funcionamento dos métodos abrirLivro() e fecharLivro()
        System.out.println("\n=== INTERAÇÃO COM OS LIVROS ===");
        
        // Livro 1: Abre, tenta abrir de novo (testando a lógica), e depois fecha
        livro1.abrirLivro();
        livro1.abrirLivro(); 
        livro1.mostrarDetalhes();
        livro1.fecharLivro();

        System.out.println();

        // Livro 2: Abre e fecha
        livro2.abrirLivro();
        livro2.fecharLivro();
        livro2.mostrarDetalhes();
    }
}