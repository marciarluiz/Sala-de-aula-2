public class Aluno2{
    public String nome;
    public double nota1;
    public double nota2;

    public void calcularMedia(){
        System.out.println("Media :" + (nota1 + nota2) / 2);
    }

    public void exibirResultado(){
        System.out.println("Nome :" + nome);
        System.out.println("Media :" + (nota1 + nota2) / 2);
        if(((nota1 + nota2) / 2) >= 7){
            System.out.println("Aprovado");
        }else{
            System.out.println("Reprovado");
        }
    }
}