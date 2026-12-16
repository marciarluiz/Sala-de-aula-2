public class Main {
    public static void main(String[] args) {
        String curso = "Análise e Desenvolvimento de Sistemas";
        Aluno primeiro = new Aluno("João Vitor Pereira Maciel", 22, curso, "2026245");
        Aluno segunda = new Aluno("Beatriz Costa", 18, curso, "2026246");
        Aluno terceiro = new Aluno("Rafael Almeida", 24, curso, "2026247");

        System.out.println("Alunos cadastrados:");
        primeiro.exibirDados();
        segunda.exibirDados();
        terceiro.exibirDados();
    }
}
