# Diagrama UML - Conta Bancaria

## Diagrama de classes (Mermaid)

```mermaid
classDiagram
class ContaBancaria {
  -String titular
  -int numeroConta
  -double saldo
  +ContaBancaria(String titular, int numeroConta, double saldo)
  +getTitular() String
  +setTitular(String titular) void
  +getNumeroConta() int
  +setNumeroConta(int numeroConta) void
  +getSaldo() double
  +setSaldo(double saldo) void
  +depositar(double valor) void
  +sacar(double valor) void
  +exibirSaldo() void
}
class Cliente {
  -String nome
  -String cpf
  -ContaBancaria conta
  +Cliente(String nome, String cpf, ContaBancaria conta)
  +getNome() String
  +setNome(String nome) void
  +getCpf() String
  +setCpf(String cpf) void
  +getConta() ContaBancaria
  +setConta(ContaBancaria conta) void
  +exibirDados() void
}
class Transacao {
  -String tipo
  -double valor
  -String data
  -ContaBancaria conta
  +Transacao(String tipo, double valor, String data, ContaBancaria conta)
  +getTipo() String
  +setTipo(String tipo) void
  +getValor() double
  +setValor(double valor) void
  +getData() String
  +setData(String data) void
  +getConta() ContaBancaria
  +setConta(ContaBancaria conta) void
  +exibirTransacao() void
}
class Main {
  +main(String[] args) void
}
Cliente "1" --> "1" ContaBancaria : possui
Transacao "1" --> "1" ContaBancaria : registra
Main ..> ContaBancaria : usa
Main ..> Cliente : usa
Main ..> Transacao : usa
```

## Diagrama de classes (PlantUML)

```plantuml
@startuml
class ContaBancaria {
  - titular : String
  - numeroConta : int
  - saldo : double
  + ContaBancaria(titular : String, numeroConta : int, saldo : double)
  + getTitular() : String
  + setTitular(titular : String) : void
  + getNumeroConta() : int
  + setNumeroConta(numeroConta : int) : void
  + getSaldo() : double
  + setSaldo(saldo : double) : void
  + depositar(valor : double) : void
  + sacar(valor : double) : void
  + exibirSaldo() : void
}
class Cliente {
  - nome : String
  - cpf : String
  - conta : ContaBancaria
  + Cliente(nome : String, cpf : String, conta : ContaBancaria)
  + getNome() : String
  + setNome(nome : String) : void
  + getCpf() : String
  + setCpf(cpf : String) : void
  + getConta() : ContaBancaria
  + setConta(conta : ContaBancaria) : void
  + exibirDados() : void
}
class Transacao {
  - tipo : String
  - valor : double
  - data : String
  - conta : ContaBancaria
  + Transacao(tipo : String, valor : double, data : String, conta : ContaBancaria)
  + getTipo() : String
  + setTipo(tipo : String) : void
  + getValor() : double
  + setValor(valor : double) : void
  + getData() : String
  + setData(data : String) : void
  + getConta() : ContaBancaria
  + setConta(conta : ContaBancaria) : void
  + exibirTransacao() : void
}
class Main {
  + main(args : String[]) : void
}
Cliente "1" --> "1" ContaBancaria : possui
Transacao "1" --> "1" ContaBancaria : registra
Main ..> ContaBancaria : usa
Main ..> Cliente : usa
Main ..> Transacao : usa
@enduml
```
