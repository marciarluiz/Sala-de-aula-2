# Atividade 10 — Calculadora

## Enunciado resumido

Criar uma classe `Calculadora` com os métodos somar, subtrair, multiplicar e dividir, tratando a divisão por zero com uma mensagem de erro (sem lançar exceção). As classes de apoio são `Operacao` (tipo e operandos) e `Resultado` (valor, sucesso e mensagem).

## Classes

- `Calculadora` — `somar()`, `subtrair()`, `multiplicar()`, `dividir()` (retorna `Resultado` com erro se o divisor for zero), `calcular(Operacao)`.
- `Operacao` — tipo, operando1, operando2; `descricao()`.
- `Resultado` — valor, sucesso, mensagem; `mostrarResultado()`.
- `Main` — calcula as 4 operações com 10 e 2, e uma divisão de 10 por 0 mostrando a mensagem de erro.

## Como compilar e rodar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
=== Calculadora ===
10.0 + 2.0 = 12.0
10.0 - 2.0 = 8.0
10.0 x 2.0 = 20.0
10.0 / 2.0 = Resultado: 5.0
--- Divisao por zero ---
10.0 / 0.0 = Erro: Nao e possivel dividir por zero.
--- Usando calcular(Operacao) ---
10.0 + 2.0 = Resultado: 12.0
10.0 / 0.0 = Erro: Nao e possivel dividir por zero.
```
