# Diagrama de classes — Atividade 1: Sistema de Funcionários

Representação em Mermaid do diagrama UML (o mesmo desenho está em PlantUML no arquivo `diagrama-uml.puml`).
Atributos privados levam o sinal `-` e os métodos públicos levam o sinal `+`.

```mermaid
classDiagram
    class Funcionario {
        -String nome
        -double salario
        +Funcionario(String nome, double salario)
        +getNome() String
        +setNome(String nome) void
        +getSalario() double
        +setSalario(double salario) void
        +calcularSalario() double
        +exibirDados() void
    }
    class Gerente {
        -double bonus
        +Gerente(String nome, double salario, double bonus)
        +getBonus() double
        +setBonus(double bonus) void
        +calcularSalario() double
        +exibirDados() void
    }
    class Vendedor {
        -double comissao
        +Vendedor(String nome, double salario, double comissao)
        +getComissao() double
        +setComissao(double comissao) void
        +calcularSalario() double
        +exibirDados() void
    }
    Gerente --|> Funcionario
    Vendedor --|> Funcionario
```

Herança: Gerente estende Funcionario, Vendedor estende Funcionario.
