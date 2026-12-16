# Respostas — Atividades 11 a 20

| Atividade | Resposta |
|-----------|----------|
| 11 | **b** |
| 12 | **c** |
| 13 | **e** |
| 14 | **a** |
| 15 | **d** |
| 16 | **b** |
| 17 | **c** (veja a observação) |
| 18 | **a** |
| 19 | **e** |
| 20 | **b** |

## Justificativas

**11 — b.** Uma classe é um modelo (molde) que define os atributos e os comportamentos dos objetos. A instância específica, citada na alternativa "a", é o objeto.

**12 — c.** Quando o atributo `saldo` só pode ser alterado por métodos da própria classe (`depositar()` e `sacar()`), os dados ficam protegidos do acesso direto. Isso é encapsulamento.

**13 — e.** `Professor` e `Aluno` reaproveitam atributos definidos em `Pessoa`. Isso é herança, uma relação do tipo "é um".

**14 — a.** Uma mesma operação (`emitirSom()`) que se comporta de forma diferente conforme o objeto é polimorfismo.

**15 — d.** A UML é uma linguagem visual padronizada para especificar, visualizar e documentar sistemas. Não é linguagem de programação, banco de dados, ferramenta de interface nem compilador.

**16 — b.** Na UML, `+` é público, `-` é privado e `#` é protegido.

**17 — c.** Em um diagrama de classes, os atributos costumam ser privados (`-`) e os métodos, públicos (`+`). Observação: no texto da questão que recebi, os símbolos de visibilidade não aparecem (`nome : String`, `getNome() : String`...). Provavelmente se perderam ao copiar. Se o enunciado original realmente não tem `+` nem `-`, nenhuma alternativa seria garantida, e vale conferir com o professor. A resposta mais coerente com o formato usual é a **c**.

**18 — a.** Um usuário pode ter vários empréstimos, ou nenhum, e cada empréstimo pertence a um único usuário. Isso é 1 para 0..* (um `Usuario` para zero ou muitos `Emprestimo`).

**19 — e.** O diagrama de casos de uso mostra funcionalidades e atores. O de classes mostra classes e seus relacionamentos. O de sequência mostra as interações ao longo do tempo.

**20 — b.** `Cachorro` herda de `Animal` e sobrescreve `emitirSom()`. Como o objeto criado é um `Cachorro`, o programa imprime "Au au!". O `@Override` apenas indica a sobrescrita e não impede a execução.
