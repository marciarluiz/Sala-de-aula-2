# Atividade 18 — Multiplicidade

## Enunciado resumido

Em um diagrama de classes de uma biblioteca, qual é a multiplicidade entre
`Usuario` e `Emprestimo`, sabendo que um usuário pode ter nenhum ou vários
empréstimos e que cada empréstimo pertence a um único usuário?

## Alternativa correta

**a) 1 para 0..* (um usuário para zero ou muitos empréstimos).**

## Justificativa

Multiplicidade indica quantos objetos de uma classe podem se relacionar com
um objeto da outra. Do lado do empréstimo, cada empréstimo pertence a
exatamente **1** usuário. Do lado do usuário, ele pode ter **0..\*** (zero ou
muitos) empréstimos. No programa, Ana tem dois empréstimos e Bruno tem zero,
e cada empréstimo aponta para um único usuário — exatamente o que `1 -- 0..*`
descreve.

## Por que as outras estão erradas

- **b)** `1 para 1` está errada: um usuário pode ter mais de um empréstimo.
- **c)** `0..* para 0..*` está errada: um empréstimo não pertence a vários
  usuários, pertence a um só.
- **d)** `1 para 1..*` está errada: o usuário pode ter zero empréstimos, e
  `1..*` exigiria pelo menos um.
- **e)** `0..1 para 1` está errada: inverte os lados — o usuário é quem pode
  ter vários, não o empréstimo.
