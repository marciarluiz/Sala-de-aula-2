# Diagrama UML — Atividade 01 — Sistema de Funcionários

Diagrama de classes da atividade **Atividade 01 — Sistema de Funcionários**.

## Mermaid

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

## PlantUML

```plantuml
@startuml
class Funcionario {
    - nome : String
    - salario : double
    + Funcionario(String nome, double salario)
    + getNome() : String
    + setNome(String nome) : void
    + getSalario() : double
    + setSalario(double salario) : void
    + calcularSalario() : double
    + exibirDados() : void
}
class Gerente {
    - bonus : double
    + Gerente(String nome, double salario, double bonus)
    + getBonus() : double
    + setBonus(double bonus) : void
    + calcularSalario() : double
    + exibirDados() : void
}
class Vendedor {
    - comissao : double
    + Vendedor(String nome, double salario, double comissao)
    + getComissao() : double
    + setComissao(double comissao) : void
    + calcularSalario() : double
    + exibirDados() : void
}
Funcionario <|-- Gerente
Funcionario <|-- Vendedor
@enduml
```
