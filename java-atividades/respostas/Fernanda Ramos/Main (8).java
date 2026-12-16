public class Main {
    public static void main(String[] args) throws Exception {
        ProdutoEletronico celular = new ProdutoEletronico("S20 PLUS", 3000, 6);
        ProdutoAlimenticio melancia = new ProdutoAlimenticio("Melancia", 10, 1);

        celular.exibirProduto();
        celular.calcularDesconto();

        melancia.exibirProduto();
        melancia.calcularDesconto();
    }
}

/*
                    +--------------------------------+
                    |            Produto             |
                    +--------------------------------+
                    | - nome: String                 |
                    | - preco: int                  |
                    +--------------------------------+
                    | + Produto(nome: String,       |
                    |           preco: int)         |
                    | + calcularDesconto(): void    |
                    | + exibirProduto(): void       |
                    | + getPreco(): double          |
                    +--------------------------------+
                                △
                       +--------+--------+
                       |                 |
        +-------------------------+  +-------------------------+
        |    ProdutoEletronico    |  |   ProdutoAlimenticio    |
        +-------------------------+  +-------------------------+
        | - garantiaMeses: int    |  | - dataValidade: int     |
        +-------------------------+  +-------------------------+
        | + ProdutoEletronico(...)|  | + ProdutoAlimenticio(...)|
        | + exibirProduto(): void |  | + exibirProduto(): void |
        | + calcularDesconto():   |  | + calcularDesconto():   |
        |   void                  |  |   void                  |
        +-------------------------+  +-------------------------+

Legenda:
+ = public
- = private
# = protected

Relacionamentos:
ProdutoEletronico extends Produto
ProdutoAlimenticio extends Produto
*/