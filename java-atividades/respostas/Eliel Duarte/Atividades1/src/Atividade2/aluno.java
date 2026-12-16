package Atividade2;

public class aluno {
   private String  nome;
   private int idade;
   private String curso;
   private int matricula;

    public aluno(String nome, int idade, String curso, int matricula){
        this.nome = nome;
        this.idade= idade;
        this.curso= curso;
        this.matricula= matricula;


    }
    public void exibirDados(){
        System.out.println("/////////////////////////////");
        System.out.println("Nome "+ nome);
        System.out.println("Idade " + idade);
        System.out.println("Curso "+ curso);
        System.out.println("matricula "+ matricula);
        System.out.println("/////////////////////////////");
    }
}
