# Respostas das questões 11 a 20 — Herança, Polimorfismo e UML

## Questão 11 — Estilo FCC — 2020

**Resposta: b) Um modelo que define atributos e comportamentos de objetos.**

A classe funciona como um molde: ela descreve o que os objetos terão (atributos) e o que poderão fazer (métodos). Quem existe de fato durante a execução é o objeto criado a partir dela.

## Questão 12 — Estilo FGV — 2023

**Resposta: c) Encapsulamento.**

Como o saldo não é acessado diretamente, e sim apenas pelos métodos depositar() e sacar(), os dados ficam protegidos dentro da classe. Isso é encapsulamento.

## Questão 13 — Estilo VUNESP — 2022

**Resposta: e) Herança.**

Professor e Aluno aproveitam nome e cpf que já foram definidos em Pessoa, sem precisar repetir esses atributos. Reaproveitar características de uma classe mais geral é herança.

## Questão 14 — Estilo Instituto AOCP — 2024

**Resposta: a) Polimorfismo.**

O método tem o mesmo nome, emitirSom(), mas cada classe responde do seu jeito. Uma mesma operação com comportamentos diferentes é polimorfismo.

## Questão 15 — Estilo Cebraspe — 2021

**Resposta: d) É uma linguagem visual padronizada utilizada para especificar, visualizar e documentar sistemas.**

A UML serve para desenhar e documentar o sistema por meio de diagramas. Ela não substitui uma linguagem de programação e também não é um compilador.

## Questão 16 — Estilo FCC — 2022

**Resposta: b) Público, privado e protegido.**

Na notação da UML, + indica público, - indica privado e # indica protegido, nessa ordem.

## Questão 17 — Estilo FGV — 2023

**Resposta: c) Os atributos são privados e os métodos apresentados são públicos.**

O sinal - na frente de nome e matricula mostra que são privados. Já o + na frente de getNome() e estudar() mostra que os métodos são públicos.

## Questão 18 — Estilo VUNESP — 2024

**Resposta: a) 1 para 0..*.**

Do lado do usuário fica 1, porque cada empréstimo é de um único usuário. Do lado do empréstimo fica 0..*, porque o usuário pode ainda não ter nenhum empréstimo ou pode ter vários.

## Questão 19 — Estilo Instituto Quadrix — 2023

**Resposta: e) Diagrama de casos de uso: representa funcionalidades e atores; diagrama de classes: representa classes e relacionamentos; diagrama de sequência: representa interações ao longo do tempo.**

É a única alternativa que associa cada diagrama à sua finalidade certa; as demais trocam os papéis dos diagramas.

## Questão 20 — Código Animal / Cachorro

**Resposta: b) A classe Cachorro herda da classe Animal e sobrescreve o método emitirSom(), fazendo com que a mensagem "Au au!" seja exibida.**

Cachorro usa extends para herdar de Animal e redefine emitirSom() com @Override. Como o objeto criado é um Cachorro, vale a versão dele do método, e o programa imprime "Au au!".
