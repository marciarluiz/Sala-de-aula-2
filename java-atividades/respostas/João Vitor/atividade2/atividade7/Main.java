/*
 * Atividade 7 - Dois livros e duas revistas do acervo.
 */
public class Main {
    public static void main(String[] args) {
        Livro capitaes = new Livro("Capitães da Areia", 1937, "Jorge Amado");
        Livro hora = new Livro("A Hora da Estrela", 1977, "Clarice Lispector");
        Revista galileu = new Revista("Galileu", 2025, 389);
        Revista quatroRodas = new Revista("Quatro Rodas", 2026, 812);

        capitaes.exibirInformacoes();
        hora.exibirInformacoes();
        galileu.exibirInformacoes();
        quatroRodas.exibirInformacoes();
    }
}
