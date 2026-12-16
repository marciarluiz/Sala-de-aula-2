public class Livro {

    // Atributos
    private String titulo;
    private String autor;
    private int numeroPaginas;
    private boolean aberto;

    // Getters e Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        if (numeroPaginas > 0) {
            this.numeroPaginas = numeroPaginas;
        } else {
            System.out.println("Número de páginas inválido.");
        }
    }

    public boolean isAberto() {
        return aberto;
    }

    // Métodos
    public void abrirLivro() {
        if (aberto) {
            System.out.println("O livro \"" + titulo + "\" já está aberto.");
        } else {
            aberto = true;
            System.out.println("O livro \"" + titulo + "\" foi aberto.");
        }
    }

    public void fecharLivro() {
        if (!aberto) {
            System.out.println("O livro \"" + titulo + "\" já está fechado.");
        } else {
            aberto = false;
            System.out.println("O livro \"" + titulo + "\" foi fechado.");
        }
    }

    public void mostrarDetalhes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Páginas: " + numeroPaginas);
        System.out.println("Situação: " + (aberto ? "Aberto" : "Fechado"));
    }

    // Método main
    public static void main(String[] args) {
        Livro livro1 = new Livro();
        livro1.setTitulo("Dom Casmurro");
        livro1.setAutor("Machado de Assis");
        livro1.setNumeroPaginas(256);

        Livro livro2 = new Livro();
        livro2.setTitulo("O Pequeno Príncipe");
        livro2.setAutor("Antoine de Saint-Exupéry");
        livro2.setNumeroPaginas(96);

        Livro livro3 = new Livro();
        livro3.setTitulo("1984");
        livro3.setAutor("George Orwell");
        livro3.setNumeroPaginas(328);

        System.out.println("=== Cadastro de Livros ===\n");
        livro1.mostrarDetalhes();
        System.out.println();
        livro2.mostrarDetalhes();
        System.out.println();
        livro3.mostrarDetalhes();

        System.out.println("\n=== Abrindo e fechando os livros ===\n");
        livro1.abrirLivro();
        livro1.abrirLivro(); // teste: já está aberto
        livro2.abrirLivro();
        livro2.fecharLivro();
        livro3.fecharLivro(); // teste: já está fechado

        System.out.println("\n=== Situação final ===\n");
        livro1.mostrarDetalhes();
        System.out.println();
        livro2.mostrarDetalhes();
        System.out.println();
        livro3.mostrarDetalhes();
    }
}
