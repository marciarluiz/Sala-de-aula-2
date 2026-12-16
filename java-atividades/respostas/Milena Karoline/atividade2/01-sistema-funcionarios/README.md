# Atividade 01 — Sistema de Funcionários

## Enunciado resumido

Superclasse `Funcionario` com nome e salário. Subclasses `Gerente` (com bônus) e `Vendedor` (com comissão). O método `calcularSalario()` retorna salário + bônus para o gerente e salário + comissão para o vendedor. O método `exibirDados()` mostra os dados do funcionário. O `Main` cria 1 gerente e 1 vendedor.

## Classes

- `Funcionario.java` — superclasse: nome e salário; calcula o salário base e exibe os dados.
- `Gerente.java` — subclasse de Funcionario: bônus; o salário é salário base + bônus.
- `Vendedor.java` — subclasse de Funcionario: comissão; o salário é salário base + comissão.
- `Main.java` — cria os objetos com valores fixos e demonstra o comportamento das classes.

## Como compilar e rodar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
--- Gerente ---
Nome: Ana Souza
Salário base: R$ 5000.0
Bônus: R$ 1500.0
Salário total: R$ 6500.0

--- Vendedor ---
Nome: Carlos Lima
Salário base: R$ 3000.0
Comissão: R$ 800.0
Salário total: R$ 3800.0
```
