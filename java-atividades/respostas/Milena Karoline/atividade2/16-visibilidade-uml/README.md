# Atividade 16 — Visibilidade na UML

**Resposta correta: b** — `+`, `-` e `#` significam público, privado e
protegido.

## Demonstração

`Pessoa` tem `nome` privado (`-`), `email` protegido (`#`) e métodos
públicos (`+`). `Aluno` herda de `Pessoa` e usa o `email` protegido
diretamente, o que só é possível porque ele é `protected`. `Escola` é a
classe de apoio que matricula o aluno.

## Como compilar e executar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
Nome: Ana - E-mail: ana@email.com - Idade: 20
Matricula: 202601
E-mail herdado (protected): ana@email.com
Escola Escola Modelo (Campina Grande) matriculou o aluno Ana.
```
