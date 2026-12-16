public class Cachorro {

    // Atributos
    private String nome;
    private String raca;
    private int idade;

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade >= 0) {
            this.idade = idade;
        } else {
            System.out.println("Idade inválida.");
        }
    }

    // Métodos
    public void latir() {
        System.out.println(nome + " está latindo: Au au!");
    }

    public void brincar() {
        System.out.println(nome + " está brincando com a bolinha.");
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Raça: " + raca);
        System.out.println("Idade: " + idade + (idade == 1 ? " ano" : " anos"));
    }

    // Método main
    public static void main(String[] args) {
        Cachorro cachorro1 = new Cachorro();
        cachorro1.setNome("Rex");
        cachorro1.setRaca("Pastor Alemão");
        cachorro1.setIdade(5);

        Cachorro cachorro2 = new Cachorro();
        cachorro2.setNome("Mel");
        cachorro2.setRaca("Golden Retriever");
        cachorro2.setIdade(3);

        Cachorro cachorro3 = new Cachorro();
        cachorro3.setNome("Bidu");
        cachorro3.setRaca("Poodle");
        cachorro3.setIdade(1);

        System.out.println("=== Executando os métodos ===\n");

        cachorro1.latir();
        cachorro1.brincar();
        System.out.println();

        cachorro2.latir();
        cachorro2.brincar();
        System.out.println();

        cachorro3.latir();
        cachorro3.brincar();

        System.out.println("\n=== Cadastro de Animais ===\n");

        cachorro1.exibirDados();
        System.out.println();

        cachorro2.exibirDados();
        System.out.println();

        cachorro3.exibirDados();
    }
}
