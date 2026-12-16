package Atividade7;

public class ALuno {
    private String nome;
    private  double nota1;
    private double nota2;
    public ALuno(String nome, double nota1, double nota2){
        this.nome = nome;
        this.nota1 =nota1;
        this.nota2 = nota2;

    }
    public double calcularMedia(){
        return (this.nota1 + this.nota2) / 2.0;
    }
    public void exibirResultado(){
        System.out.println("O aluno se chama " + nome + " e sua primeira nota foi de " + nota1 + " e sua segunda nota foi de " + nota2 +" Fazendo com que sua media seja de "+ calcularMedia());
        if (calcularMedia() >= 7.0) {
            System.out.println("A situação é que você  passou por média!");}
        else{
            System.out.println(" A situação é que você meu fi não passou por media! ");
        }


    }
}
