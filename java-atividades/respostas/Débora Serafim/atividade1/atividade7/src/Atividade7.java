class Aluno {
    
    // Atributos
    String nome;
    double nota1;
    double nota2;

    // Construtor
    Aluno(String nome, double nota1, double nota2) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    // Métodos
    double calcularMedia() {
        return (nota1 + nota2) / 2;
    }

    void exibirResultado() {
        double media = calcularMedia();
        String situacao;

        if (media >= 7.0) {
            situacao = "Aprovado";
        } else {
            situacao = "Reprovado";
        }

        System.out.println("Nome: " + nome);
        System.out.printf("Média: %.1f%n", media);
        System.out.println("Situação: " + situacao);
        System.out.println("-----------------------------");
    }
}

public class Atividade7 {
    public static void main(String[] args) {
        // 1 e 2. Dois alunos com nome e notas
        Aluno aluno1 = new Aluno("Maria", 8.0, 7.5);
        Aluno aluno2 = new Aluno("João", 5.0, 6.0);

        // 3 e 4. Calcula a média e exibe o resultado de cada aluno
        aluno1.exibirResultado();
        aluno2.exibirResultado();
    }
}

