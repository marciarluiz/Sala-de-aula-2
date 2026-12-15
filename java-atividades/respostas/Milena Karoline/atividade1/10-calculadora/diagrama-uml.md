# Atividade 10 — Calculadora — Diagrama UML

## Diagrama de classes (Mermaid)

```mermaid
classDiagram
    class Calculadora {
        +Calculadora()
        +somar(double a, double b) double
        +subtrair(double a, double b) double
        +multiplicar(double a, double b) double
        +dividir(double a, double b) Resultado
        +calcular(Operacao operacao) Resultado
    }
    class Operacao {
        -String tipo
        -double operando1
        -double operando2
        +Operacao(String tipo, double operando1, double operando2)
        +getTipo() String
        +setTipo(String tipo) void
        +getOperando1() double
        +setOperando1(double operando1) void
        +getOperando2() double
        +setOperando2(double operando2) void
        +descricao() String
        +toString() String
    }
    class Resultado {
        -double valor
        -boolean sucesso
        -String mensagem
        +Resultado(double valor)
        +Resultado(String mensagem)
        +getValor() double
        +isSucesso() boolean
        +getMensagem() String
        +mostrarResultado() void
        +toString() String
    }
    Calculadora "1" --> "1..*" Operacao : calcula
    Calculadora "1" --> "1..*" Resultado : produz
```

## Diagrama de classes (PlantUML)

```plantuml
@startuml
class Calculadora {
  + Calculadora()
  + somar(a : double, b : double) : double
  + subtrair(a : double, b : double) : double
  + multiplicar(a : double, b : double) : double
  + dividir(a : double, b : double) : Resultado
  + calcular(operacao : Operacao) : Resultado
}

class Operacao {
  - tipo : String
  - operando1 : double
  - operando2 : double
  + Operacao(tipo : String, operando1 : double, operando2 : double)
  + getTipo() : String
  + setTipo(tipo : String) : void
  + getOperando1() : double
  + setOperando1(operando1 : double) : void
  + getOperando2() : double
  + setOperando2(operando2 : double) : void
  + descricao() : String
  + toString() : String
}

class Resultado {
  - valor : double
  - sucesso : boolean
  - mensagem : String
  + Resultado(valor : double)
  + Resultado(mensagem : String)
  + getValor() : double
  + isSucesso() : boolean
  + getMensagem() : String
  + mostrarResultado() : void
  + toString() : String
}

Calculadora "1" --> "1..*" Operacao : calcula
Calculadora "1" --> "1..*" Resultado : produz
@enduml
```

## Relacionamentos

- `Calculadora` calcula uma ou mais `Operacao`s (associação 1 para 1..*).
- `Calculadora` produz um `Resultado` para cada operação (associação 1 para 1..*).
- A divisão por zero não lança exceção: `dividir()` devolve um `Resultado` com `sucesso = false` e a mensagem de erro.
