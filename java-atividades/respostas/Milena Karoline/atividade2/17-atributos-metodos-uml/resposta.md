# Atividade 17 — Atributos e métodos na UML

## Enunciado resumido

No diagrama de classes da UML, como são representados os atributos e os
métodos de uma classe como `Aluno` (com `-nome:String`, `-matricula:int`,
`+getNome():String` e `+estudar():void`)?

## Alternativa correta

**c) Atributos privados e métodos públicos.**

## Justificativa

Na UML, o sinal `-` antes do atributo indica visibilidade privada e o sinal
`+` antes do método indica visibilidade pública. No diagrama, `Aluno` tem
`-nome:String` e `-matricula:int` (atributos privados, acessados só por
métodos da própria classe) e `+getNome():String` e `+estudar():void` (métodos
públicos, que qualquer classe pode chamar). É o padrão do encapsulamento:
dados protegidos, comportamento exposto.

## Por que as outras estão erradas

- **a)** Os atributos não são públicos: o `-` mostra que são privados.
- **b)** Os métodos não são privados: o `+` mostra que são públicos.
- **d)** Nem tudo é protegido: não há `#` no diagrama; os símbolos usados são
  `-` (privado) e `+` (público).
- **e)** Os atributos não são estáticos nem os métodos são abstratos: o
  diagrama não marca nada como estático ou abstrato, só indica a visibilidade.
