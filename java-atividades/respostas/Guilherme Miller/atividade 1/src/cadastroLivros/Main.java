package cadastroLivros;

public class Main {
    public static void main(String[] args) {
        Livro l1 = new Livro("Mágico de oz", "Juliano", 180);
        Livro l2 = new Livro("O Deus que destrói sonhos", "Biligram", 162);
        Livro l3 = new Livro("O grande conflito", "Ellen g. white", 290);

        l1.abrirLivro();
        l2.fecharLivro();
        l2.fecharLivro();

        l1.mostrarDetalhes();
        l2.mostrarDetalhes();
        l3.mostrarDetalhes();
    }
}