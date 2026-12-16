# UML — Sistema de Funcionários

Diagrama de classes (renderizado automaticamente pelo GitHub; também pode ser colado em https://mermaid.live ou redesenhado no draw.io).

Legenda: `+` público · `-` privado · `#` protegido · seta com triângulo vazado = herança (`extends`)

```mermaid
classDiagram
class Funcionario {
  -nome : String
  -salario : double
  +Funcionario(nome : String, salario : double)
  +getNome() String
  +setNome(nome : String) void
  +getSalario() double
  +setSalario(salario : double) void
  +calcularSalario() double
  +exibirDados() void
}
class Gerente {
  -bonus : double
  +Gerente(nome : String, salario : double, bonus : double)
  +getBonus() double
  +setBonus(bonus : double) void
  +calcularSalario() double
}
class Vendedor {
  -comissao : double
  +Vendedor(nome : String, salario : double, comissao : double)
  +getComissao() double
  +setComissao(comissao : double) void
  +calcularSalario() double
}
Funcionario <|-- Gerente
Funcionario <|-- Vendedor
```
