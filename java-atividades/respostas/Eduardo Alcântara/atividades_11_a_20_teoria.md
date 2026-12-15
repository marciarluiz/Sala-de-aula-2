# Atividades 11 a 20 — Questões teóricas (POO e UML)

| Atividade | Gabarito |
|:---:|:---:|
| 11 | **b** |
| 12 | **c** |
| 13 | **e** |
| 14 | **a** |
| 15 | **d** |
| 16 | **b** |
| 17 | **c** |
| 18 | **a** |
| 19 | **e** |
| 20 | **b** |

---

## Atividade 11 — Resposta: **b)**
Uma classe é um **modelo (molde) que define os atributos e os comportamentos** dos objetos. A instância concreta criada na execução é o *objeto* (item a). As demais alternativas não descrevem uma classe: ela não se limita a guardar números, não é um banco de dados e normalmente possui atributos.

## Atividade 12 — Resposta: **c) Encapsulamento**
Proteger o atributo `saldo` e permitir sua alteração apenas por métodos controlados (`depositar()` e `sacar()`) é **encapsulamento**: os dados ficam ocultos (`private`) e o acesso é feito por métodos que aplicam as regras de validação.

## Atividade 13 — Resposta: **e) Herança**
`Professor` e `Aluno` reutilizam atributos (`nome`, `cpf`) definidos na superclasse `Pessoa`. Esse relacionamento do tipo "é um" (Professor **é uma** Pessoa) é **herança** (generalização/especialização).

## Atividade 14 — Resposta: **a) Polimorfismo**
Quando `Cachorro` e `Gato` implementam `emitirSom()` de formas diferentes, a mesma operação gera comportamentos distintos conforme o objeto que a executa. Isso é **polimorfismo** (por sobrescrita).

## Atividade 15 — Resposta: **d)**
A UML é uma **linguagem visual padronizada para especificar, visualizar e documentar** sistemas. Não é linguagem de programação, não serve só para bancos de dados ou interfaces e não é um compilador.

## Atividade 16 — Resposta: **b) Público, privado e protegido**
Na UML: `+` = **público**, `-` = **privado**, `#` = **protegido** (e `~` = pacote).

## Atividade 17 — Resposta: **c)**
Segundo a representação, os atributos (`nome`, `matricula`) são privados (`-`) e os métodos (`getNome()`, `estudar()`) são públicos (`+`). O método `estudar()` retorna `void` (nada) e `getNome()` retorna `String`, sendo público. *(Observação: no enunciado os símbolos de visibilidade não aparecem na formatação; considerou-se a representação-padrão de uma classe com encapsulamento: atributos `-` e métodos `+`.)*

## Atividade 18 — Resposta: **a) 1 para 0..\***
Um usuário pode ter **zero ou vários** empréstimos (`0..*`) e cada empréstimo pertence a **exatamente um** usuário (`1`). Logo: `Usuario 1 ——— 0..* Emprestimo`.

## Atividade 19 — Resposta: **e)**
- **Casos de uso:** funcionalidades do sistema e atores.
- **Classes:** classes, atributos, métodos e relacionamentos (estrutura).
- **Sequência:** interação (troca de mensagens) entre objetos ao longo do tempo.

## Atividade 20 — Resposta: **b)**
`Cachorro` herda de `Animal` (`extends`) e sobrescreve `emitirSom()` com `@Override`. Como o objeto criado é `Cachorro`, a versão da subclasse é executada e o programa imprime **"Au au!"**.
- (a) Falso: sobrescrever método com o mesmo nome é permitido.
- (c) Falso: `extends` cria herança; objetos são criados com `new`.
- (d) Falso: `@Override` apenas indica/verifica a sobrescrita, não impede a execução.
- (e) Falso: o método da subclasse tem prioridade sobre o da superclasse.
