public class Main {
    public static void main(String[] args) throws Exception {
        Gerente gerente1 = new Gerente("Geraldo", 5000.0, 10.0);
        Gerente gerente2 = new Gerente("Ronaldo", 4500.0, 5.0);

        Vendedor vendedor1 = new Vendedor("Jaqueline", 3000.0, 3.0);
        Vendedor vendedor2 = new Vendedor("Johnata", 2500.0, 5.0);

        gerente1.exibirDados();
        System.out.println(gerente1.calcularSalario());
        gerente2.exibirDados();
        System.err.println(gerente2.calcularSalario());

        vendedor1.exibirDados();
        System.out.println(vendedor1.calcularSalario());

        vendedor2.exibirDados();
        System.out.println(vendedor2.calcularSalario());

    }
}
// Diagrama //
// Pedi para o gpt fazer apenas o desenho dos daigramas //
/*
                    +-------------------------+
                    |       Funcionario       |
                    +-------------------------+
                    | - nome: String          |
                    | - salario: double       |
                    +-------------------------+
                    | + Funcionario(...)      |
                    | + exibirDados(): void   |
                    | + getNome(): String     |
                    | + getSalario(): double  |
                    | + calcularSalario():    |
                    |   double                |
                    +-------------------------+
                              △
                       +------+------+
                       |             |
              +----------------+  +----------------+
              |    Gerente     |  |    Vendedor    |
              +----------------+  +----------------+
              | - bonus: double|  | - comissao:    |
              |                |  |   double       |
              +----------------+  +----------------+
              | + Gerente(...) |  | + Vendedor(...)|
              | + exibirDados()|  | + exibirDados()|
              | + calcularSala-|  | + calcularSala-|
              |   rio(): double|  |   rio(): double|
              +----------------+  +----------------+
*/