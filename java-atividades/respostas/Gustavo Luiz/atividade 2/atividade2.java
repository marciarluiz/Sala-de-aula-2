public class Animal {
    private String nome;
    private int idade;

    public Animal(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void emitirSom() {
        System.out.println("O animal emitiu um som.");
    }

    public void padDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos");
    }
}

public class SistemaAnimais {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Thor", 4, "Golden Retriever");
        Gato gato = new Gato("Luna", 2, "Cinza");

        cachorro.padDados();
        cachorro.emitirSom();

        System.out.println();

        gato.padDados();
        gato.emitirSom();
    }
}