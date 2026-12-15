package atividade2;

public class Aluno {
    String nome;
    int idade;
    String curso;
    String matricula;
public void exibirDados(){
    System.out.println ("Nome:" + nome);
    System.out.println ("Idade:" + idade);
    System.out.println ("Curso:" + curso);
    System.out.println ("Matrícula:" + matricula);
}

public static void main(String[] args){
Aluno aluno1 = new Aluno();
aluno1.nome = "Anna";
aluno1.idade = 20;
aluno1.curso = "Análise e Desenvolvimento de Sistemas";
aluno1.matricula = "20262503";

Aluno aluno2 = new Aluno();
aluno2.nome = "Magna Celi";
aluno2.idade = 60;
aluno2.curso = "Tennis";
aluno2.matricula = "19602503";

Aluno aluno3 = new Aluno();
aluno3.nome = "Andre";
aluno3.idade = 40;
aluno3.curso = "Engenharia de Software";
aluno3.matricula = "200025023";

aluno1.exibirDados();
aluno2.exibirDados();
aluno3.exibirDados();
}
}