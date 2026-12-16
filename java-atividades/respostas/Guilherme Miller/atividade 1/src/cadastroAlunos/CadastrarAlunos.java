package cadastroAlunos;

public class CadastrarAlunos {
    public String nome;
    public int matricula;
    public int idade;
    public String curso;

    public CadastrarAlunos(
            String nome,
            int matricula,
            int idade,
            String curso) {

        if (nome == null) {
            System.out.println("Nome inválido!");
            return;
        }

        if (matricula <= 0) {
            System.out.println("Matricula inválida!");
            return;
        }

        if (idade < 0) {
            System.out.println("Idade inválida!");
            return;
        }

        if (curso == null) {
            System.out.println("Curos inválido");
            return;
        }

        this.nome = nome;
        this.matricula = matricula;
        this.idade = idade;
        this.curso = curso;
    }

    public void exibirDados() {
        System.out.println("\n===== Dados do aluno =====");
        System.out.println("Nome: " + this.nome);
        System.out.println("Matricula: " + this.matricula);
        System.out.println("Idade: " + this.idade);
        System.out.println("Curso: " + this.curso);
    }
}
