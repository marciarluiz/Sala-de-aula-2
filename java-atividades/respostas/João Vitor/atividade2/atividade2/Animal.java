/*
 * Atividade 2 - Sistema de Animais
 * Autor: João Vitor Pereira Maciel
 */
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
        System.out.println(nome + " emitiu um som.");
    }

    public void exibirDados() {
        System.out.printf("Animal: %s, com %d anos de idade.%n", nome, idade);
    }
}
