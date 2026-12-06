# Diagrama UML — Atividade 4: Sistema de Produtos

Diagrama de classes em Mermaid (pode ser aberto no diagrams.net / draw.io, no GitHub ou no Mermaid Live Editor). O mesmo diagrama está no arquivo `diagrama-uml.puml` em PlantUML.

```mermaid
classDiagram
    class Produto {
        -String nome
        -double preco
        +Produto(String nome, double preco)
        +calcularDesconto() double
        +exibirProduto() void
    }
    class ProdutoEletronico {
        -int garantiaMeses
        +ProdutoEletronico(String nome, double preco, int garantiaMeses)
        +calcularDesconto() double
        +exibirProduto() void
    }
    class ProdutoAlimenticio {
        -String dataValidade
        +ProdutoAlimenticio(String nome, double preco, String dataValidade)
        +calcularDesconto() double
        +exibirProduto() void
    }
    ProdutoEletronico --|> Produto
    ProdutoAlimenticio --|> Produto
```

Relacionamentos de herança: ProdutoEletronico, ProdutoAlimenticio herdam de Produto (extends).
Atributos privados (-), métodos públicos (+).
