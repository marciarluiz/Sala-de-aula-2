public class Main {
    public static void main(String[] args) {
        Livro l1 = new Livro("Vidas Secas", 1938, "Graciliano Ramos");
        Livro l2 = new Livro("O Cortiço", 1890, "Aluísio Azevedo");
        Revista r1 = new Revista("Ciência Hoje", 2025, 412);
        Revista r2 = new Revista("Pesquisa Fapesp", 2026, 350);
        l1.exibirInformacoes(); l2.exibirInformacoes(); r1.exibirInformacoes(); r2.exibirInformacoes();
    }
}
