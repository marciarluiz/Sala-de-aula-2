# Atividade 11 — Classe como modelo

**Resposta correta: b** — classe é um modelo que define atributos e comportamentos.

## Demonstração

`Pessoa` é a superclasse (o modelo) com `nome` e `idade`. `Aluno` e `Professor`
herdam de `Pessoa` (`extends`/`super`) e acrescentam seus próprios atributos
(`curso` e `disciplina`) e comportamentos (`estudar()` e `ensinar()`).

## Como compilar e executar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
Sou Ana, tenho 20 anos.
Sou aluno do curso de Informatica.
Ana esta estudando Informatica.
Sou Carlos, tenho 45 anos.
Sou professor de Programacao.
Carlos esta ensinando Programacao.
```
