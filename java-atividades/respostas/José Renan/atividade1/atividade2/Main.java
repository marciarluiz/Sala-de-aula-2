public class Main {
    public static void main(String[] args) {
        Aluno primeiro = new Aluno("José Renan da Silva Santos", 21,
                "Análise e Desenvolvimento de Sistemas", "2026107");
        Aluno segunda = new Aluno("Maria Clara Santos", 20,
                "Análise e Desenvolvimento de Sistemas", "2026108");
        Aluno terceiro = new Aluno("Pedro Henrique Lima", 23,
                "Análise e Desenvolvimento de Sistemas", "2026109");
        primeiro.exibirDados();
        segunda.exibirDados();
        terceiro.exibirDados();
    }
}
