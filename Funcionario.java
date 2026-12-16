
public class Funcionario{
    private String nome;
    private double salario;

    public Funcionario( String nome, double salario){
        this.nome = nome;
        this.salario = salario;
    }

    public void exibirDados(){
        System.out.println("Nome : "+ nome);
        System.out.println("Salario : "+ salario);
    }

    public String getNome(){
        return this.nome;
    }

    public double getSalario(){
        return this.salario;
    }

    public double calcularSalario(){
        return this.salario;
    }

}