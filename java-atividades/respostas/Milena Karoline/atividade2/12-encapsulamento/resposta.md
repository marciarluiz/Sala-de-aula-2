# Atividade 12 — Encapsulamento

## Enunciado resumido

Qual conceito da programação orientada a objetos protege os dados de uma
classe, deixando os atributos privados e o acesso controlado por métodos?

## Alternativa correta

**c) Encapsulamento.**

## Justificativa

Encapsulamento é esconder os dados internos de uma classe (atributos
`private`) e permitir o acesso a eles somente por métodos controlados
(`getters`, `setters`, `depositar()` e `sacar()`). No programa, o `saldo` da
`ContaBancaria` é `private` e só muda por `depositar()` e `sacar()`, que
validam o valor antes de alterar o saldo.

## Por que as outras estão erradas

- **a)** Herança é uma classe herdar atributos e métodos de outra classe, não
  é a proteção dos dados.
- **b)** Polimorfismo é um mesmo método se comportar de formas diferentes em
  classes diferentes, não é a proteção dos dados.
- **d)** Abstração é mostrar só o essencial e esconder detalhes de
  implementação, mas o mecanismo de proteger o atributo com `private` e
  controlar o acesso é o encapsulamento.
- **e)** Classe é o modelo que define atributos e comportamentos, não o
  conceito de proteção dos dados.
