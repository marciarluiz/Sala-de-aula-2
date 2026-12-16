# Respostas das Atividades 11 a 20 — POO e UML

Aluno: João Vitor Pereira Maciel

## Questão 11 — Estilo FCC — 2020

**Resposta: b) Um modelo que define atributos e comportamentos de objetos.**

Pense na classe como a planta de uma casa: ela descreve como os objetos serão, mas quem passa a existir na memória durante a execução é o objeto construído a partir dessa planta. Por isso a alternativa b é a correta.

## Questão 12 — Estilo FGV — 2023

**Resposta: c) Encapsulamento.**

O saldo fica escondido dentro da classe e só muda passando pelos métodos depositar() e sacar(), que controlam as regras da alteração. Proteger os dados e liberar apenas uma forma controlada de acesso é justamente o encapsulamento.

## Questão 13 — Estilo VUNESP — 2022

**Resposta: e) Herança.**

Nome e cpf são definidos uma única vez em Pessoa e reaproveitados por Professor e Aluno. Quando uma classe aproveita características de outra mais geral, o relacionamento é de herança.

## Questão 14 — Estilo Instituto AOCP — 2024

**Resposta: a) Polimorfismo.**

A operação é a mesma, emitirSom(), mas cada objeto responde de um jeito: o cachorro late e o gato mia. Essa capacidade de uma mesma chamada produzir comportamentos diferentes é o polimorfismo.

## Questão 15 — Estilo Cebraspe — 2021

**Resposta: d) É uma linguagem visual padronizada utilizada para especificar, visualizar e documentar sistemas.**

A UML serve para desenhar o sistema com diagramas padronizados antes e durante o desenvolvimento. Ela não executa nada: não é linguagem de programação, não é compilador e não se limita a banco de dados ou telas.

## Questão 16 — Estilo FCC — 2022

**Resposta: b) Público, privado e protegido.**

Nos diagramas de classes, o sinal + marca o que é público, o sinal - marca o que é privado e o sinal # marca o que é protegido. Logo, a ordem pedida é público, privado e protegido.

## Questão 17 — Estilo FGV — 2023

**Resposta: c) Os atributos são privados e os métodos apresentados são públicos.**

Basta olhar os sinais: nome e matricula vêm com -, portanto são privados; getNome() e estudar() vêm com +, portanto são públicos. Além disso, getNome() devolve um String e estudar() não devolve nada (void).

## Questão 18 — Estilo VUNESP — 2024

**Resposta: a) 1 para 0..*.**

Cada empréstimo tem exatamente um dono, então do lado de Usuario a multiplicidade é 1. Já um usuário pode nunca ter pego nada emprestado ou ter vários empréstimos, o que se escreve como 0..* do lado de Emprestimo.

## Questão 19 — Estilo Instituto Quadrix — 2023

**Resposta: e) Diagrama de casos de uso: representa funcionalidades e atores; diagrama de classes: representa classes e relacionamentos; diagrama de sequência: representa interações ao longo do tempo.**

Cada diagrama tem um papel: casos de uso mostram o que o sistema faz e para quem, classes mostram a estrutura e os relacionamentos, e sequência mostra as mensagens trocadas ao longo do tempo. Só a alternativa e acerta os três papéis.

## Questão 20 — Código Java — Animal e Cachorro

**Resposta: b) A classe Cachorro herda da classe Animal e sobrescreve o método emitirSom(), fazendo com que a mensagem "Au au!" seja exibida.**

A palavra extends faz Cachorro herdar de Animal, e o @Override indica que emitirSom() foi redefinido na subclasse. Como o objeto criado no main é um Cachorro, é a versão dele que roda, imprimindo "Au au!" em vez de "Som de animal".
