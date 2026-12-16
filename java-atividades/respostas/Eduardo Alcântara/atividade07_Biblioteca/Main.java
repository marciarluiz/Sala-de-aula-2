public class Main {
    public static void main(String[] args) {
        Livro l1 = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        Livro l2 = new Livro("Clean Code", 2008, "Robert C. Martin");
        Revista r1 = new Revista("Superinteressante", 2024, 450);
        Revista r2 = new Revista("Veja", 2024, 2900);

        l1.exibirInformacoes();
        l2.exibirInformacoes();
        r1.exibirInformacoes();
        r2.exibirInformacoes();
    }
}
