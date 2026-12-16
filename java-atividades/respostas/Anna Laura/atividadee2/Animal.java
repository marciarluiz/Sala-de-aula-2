package atividadee2;

public class Animal {
    private String nome;
    private int idade;
 
    public Animal(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }
  public void setNome(String nome) {
    this.nome = nome;
  }
  public int getIdade(){
    return idade;
  }
  public void setIdade(int idade) {
    this.idade = idade;
  }
  public String getNome() {
    return nome;
  }
  public void emitirSom(){
    System.out.println("O animal esta emitindo um som!");
  }
  public void padDados(){
    System.out.println("Nome:" + nome);
    System.out.println("Idade:"+ idade + "anos");
  }
  
}

