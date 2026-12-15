public class App {
    public static void main(String[] args) throws Exception {
        Livro livro1 = new Livro();
        Livro livro2 = new Livro();

        livro1.titulo = "O homem mais rico da babilônia";
        livro1.autor = "alguém";
        livro1.numeroPaginas = 120;

        livro2.titulo = "Psicologia Financeira";
        livro2.autor = "alguém";
        livro2.numeroPaginas = 140;

        livro1.mostrarDetalhes();
        livro2.mostrarDetalhes();

        livro1.abrir();
        livro1.fechar();
    }
}
