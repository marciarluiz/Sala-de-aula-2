# Atividade 17 — Atributos e métodos na UML

**Resposta correta: c** — atributos privados e métodos públicos.

## Demonstração

`Aluno` tem os atributos privados `-nome:String` e `-matricula:int` e os
métodos públicos `+getNome():String` e `+estudar():void`, exatamente como no
diagrama UML. `Curso` e `Matricula` completam o exemplo: a matrícula liga um
aluno a um curso.

## Como compilar e executar

```bash
cd src
javac *.java
java Main
```

## Saída esperada

```
Ana (matricula 202601) esta estudando.
Curso: Informatica - Carga horaria: 120 horas
Matricula 1 confirmada: Ana no curso Informatica.
```
