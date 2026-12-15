# Atividade 13 — Herança

**Resposta correta: e** — Herança.

## Demonstração

`Pessoa` tem `nome` e `cpf`. `Professor` e `Aluno` herdam esses atributos com
`extends` e `super(...)` e acrescentam os seus (`disciplina`/`salario` e
`matricula`/`curso`). Ambos sobrescrevem `apresentar()` com `@Override`.

## Como compilar e executar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
Nome: Carlos - CPF: 111.222.333-44
Professor de Programacao - Salario: R$ 5000.0
Nome: Ana - CPF: 555.666.777-88
Aluno do curso de Informatica - Matricula: 202601
```
