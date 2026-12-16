package atividade1.exercicio2;

public class main { public static void main(String[] args) {

        aluno aluno1 = new aluno();
        aluno aluno2 = new aluno();
        aluno aluno3 = new aluno();

        aluno1.nome = "Ana";
        aluno1.idade = 20;
        aluno1.curso = "ADS";
        aluno1.matricula = 101;

        aluno2.nome = "Pedro";
        aluno2.idade = 22;
        aluno2.curso = "Engenharia";
        aluno2.matricula = 102;

        aluno3.nome = "Lucas";
        aluno3.idade = 19;
        aluno3.curso = "Direito";
        aluno3.matricula = 103;

        aluno1.exibirDados();
        aluno2.exibirDados();
        aluno3.exibirDados();
    }
}
    

