# Atividades 11 a 20 — Respostas

## 11 — FCC 2020
**Resposta: b) Um modelo que define atributos e comportamentos de objetos.**
Uma classe é o modelo/molde a partir do qual os objetos são criados.

## 12 — FGV 2023
**Resposta: c) Encapsulamento.**
O saldo só pode ser alterado por depositar() e sacar(), ou seja, o acesso ao atributo é controlado pelos métodos da própria classe.

## 13 — VUNESP 2022
**Resposta: e) Herança.**
Professor e Aluno herdam nome e cpf da classe Pessoa, reutilizando atributos comuns.

## 14 — Instituto AOCP 2024
**Resposta: a) Polimorfismo.**
O mesmo método emitirSom() tem comportamentos diferentes em Cachorro e Gato.

## 15 — Cebraspe 2021
**Resposta: d) É uma linguagem visual padronizada utilizada para especificar, visualizar e documentar sistemas.**
A UML não é uma linguagem de programação nem um compilador, é uma linguagem visual de modelagem.

## 16 — FCC 2022
**Resposta: b) Público, privado e protegido.**
Na UML: + = público, - = privado, # = protegido.

## 17 — FGV 2023
**Resposta: c) Os atributos são privados e os métodos apresentados são públicos.**
O sinal - antes de nome e matricula indica privado; o + antes de getNome() e estudar() indica público. getNome() retorna String, e estudar() retorna void.

## 18 — VUNESP 2024
**Resposta: a) 1 para 0..*.**
Um usuário pode ter nenhum (0) ou vários (*) empréstimos, e cada empréstimo pertence a um único (1) usuário.

## 19 — Instituto Quadrix 2023
**Resposta: e) Diagrama de casos de uso: representa funcionalidades e atores; diagrama de classes: representa classes e relacionamentos; diagrama de sequência: representa interações ao longo do tempo.**
As outras alternativas trocam as finalidades dos diagramas.

## 20 — Código Animal / Cachorro
**Resposta: b) A classe Cachorro herda da classe Animal e sobrescreve o método emitirSom(), fazendo com que a mensagem "Au au!" seja exibida.**
É polimorfismo por sobrescrita com @Override. Ao rodar, o programa imprime "Au au!", não "Som de animal".
