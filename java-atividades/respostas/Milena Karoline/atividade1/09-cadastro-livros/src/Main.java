public class Main {
    public static void main(String[] args) {
        Autor autor1 = new Autor("Machado de Assis", "brasileira");
        Autor autor2 = new Autor("Clarice Lispector", "brasileira");
        Autor autor3 = new Autor("Antoine de Saint-Exupery", "francesa");

        Editora editora1 = new Editora("Editora Globo", "Sao Paulo");
        Editora editora2 = new Editora("Editora Rocco", "Rio de Janeiro");

        Livro livro1 = new Livro("Dom Casmurro", autor1, editora1, 256);
        Livro livro2 = new Livro("A Hora da Estrela", autor2, editora2, 88);
        Livro livro3 = new Livro("O Pequeno Principe", autor3, editora1, 96);

        System.out.println("=== Cadastro de Livros ===");

        livro1.abrirLivro();
        livro1.mostrarDetalhes();
        System.out.println("---");
        livro2.mostrarDetalhes();
        System.out.println("---");
        livro3.abrirLivro();
        livro3.mostrarDetalhes();
        livro3.fecharLivro();
    }
}
