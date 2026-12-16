public class MaterialBiblioteca {
    private String titulo;
    private int anoPublicacao;

    public MaterialBiblioteca(String titulo, int anoPublicacao) {
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
    }

    public int calcularPrazoEmprestimo() {
        return 10;
    }

    public void exibirInformacoes() {
        System.out.printf("Título: %s | Ano: %d | Prazo de empréstimo: %d dias%n",
                this.titulo, this.anoPublicacao, calcularPrazoEmprestimo());
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }
}

public class Livro extends MaterialBiblioteca {
    private String autor;

    public Livro(String titulo, int anoPublicacao, String autor) {
        super(titulo, anoPublicacao);
        this.autor = autor;
    }

    @Override
    public int calcularPrazoEmprestimo() {
        return 14;
    }

    @Override
    public void exibirInformacoes() {
        System.out.printf("Livro: %s | Autor: %s | Ano: %d | Prazo de empréstimo: %d dias%n",
                getTitulo(), this.autor, getAnoPublicacao(), calcularPrazoEmprestimo());
    }

    public String getAutor() {
        return autor;
    }
}

public class Revista extends MaterialBiblioteca {
    private int edicao;

    public Revista(String titulo, int anoPublicacao, int edicao) {
        super(titulo, anoPublicacao);
        this.edicao = edicao;
    }

    @Override
    public int calcularPrazoEmprestimo() {
        return 7;
    }

    @Override
    public void exibirInformacoes() {
        System.out.printf("Revista: %s | Edição: %d | Ano: %d | Prazo de empréstimo: %d dias%n",
                getTitulo(), this.edicao, getAnoPublicacao(), calcularPrazoEmprestimo());
    }

    public int getEdicao() {
        return edicao;
    }
}

public class SistemaBiblioteca {
    public static void main(String[] args) {
        MaterialBiblioteca livro = new Livro("Clean Code", 2008, "Robert C. Martin");
        MaterialBiblioteca revista = new Revista("Ciência Hoje", 2025, 412);

        System.out.println("--- Materiais da Biblioteca ---");
        livro.exibirInformacoes();
        revista.exibirInformacoes();
    }
}