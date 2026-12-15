package exercicio7;

public class Main {
    public static void main(String[] args) {
        Livro l1 = new Livro("1984", 1949, "George Orwell");
        Livro l2 = new Livro("O Senhor dos Anéis", 1954, "J.R.R. Tolkien");

        Revista r1 = new Revista("Superinteressante", 2025, 450);
        Revista r2 = new Revista("National Geographic", 2026, 312);

        l1.exibirInformacoes();
        System.out.println("---");
        l2.exibirInformacoes();
        System.out.println("---");
        r1.exibirInformacoes();
        System.out.println("---");
        r2.exibirInformacoes();
    }
}