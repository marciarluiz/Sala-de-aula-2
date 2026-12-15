# Atividade 13 — Herança

## Enunciado resumido

Qual conceito permite que uma classe (por exemplo, `Aluno` e `Professor`)
reaproveite os atributos e métodos de outra classe (por exemplo, `Pessoa`)?

## Alternativa correta

**e) Herança.**

## Justificativa

Herança é o mecanismo em que uma subclasse herda atributos e métodos de uma
superclasse, reaproveitando o código. No programa, `Aluno` e `Professor`
usam `extends Pessoa` e `super(nome, cpf)`, por isso já nascem com `nome` e
`cpf` e só precisam definir o que é próprio de cada uma.

## Por que as outras estão erradas

- **a)** Encapsulamento protege os dados com atributos privados, não cria
  reaproveitamento entre classes.
- **b)** Polimorfismo é um mesmo método ter comportamentos diferentes nas
  subclasses, não é o reaproveitamento em si.
- **c)** Abstração mostra só o essencial de um objeto, não é a relação de
  herança entre classes.
- **d)** Classe é o modelo em si, não o mecanismo de uma classe herdar de
  outra.
