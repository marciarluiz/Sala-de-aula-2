public class Aluno {
    String nome;
    int idade;
    String curso;

    void exibirDados() {
        System.out.println("Nome: " + nome + ", idade: " + idade + ", curso: " + curso);
    }

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Isaac";
        aluno1.idade = 19;
        aluno1.curso = "ADS";

        Aluno aluno2 = new Aluno();
        aluno2.nome = "Ana";
        aluno2.idade = 18;
        aluno2.curso = "CD";

        Aluno aluno3 = new Aluno();
        aluno3.nome = "Felipe";
        aluno3.idade = 19;
        aluno3.curso = "TI";

        aluno1.exibirDados();
        aluno2.exibirDados();
        aluno3.exibirDados();

        }

    }