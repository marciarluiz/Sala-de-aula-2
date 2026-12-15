# Atividade 16 — Visibilidade na UML

## Enunciado resumido

Na UML, o que significam os símbolos `+`, `-` e `#` colocados antes de
atributos e métodos?

## Alternativa correta

**b) `+` = público, `-` = privado e `#` = protegido.**

## Justificativa

Na UML, `+` indica visibilidade pública (acessível por qualquer classe),
`-` indica visibilidade privada (só dentro da própria classe) e `#` indica
visibilidade protegida (acessível na própria classe e nas subclasses). No
programa, `Pessoa` usa os três níveis: `nome` é `-` (privado), `email` é `#`
(protegido, herdado e usado diretamente por `Aluno`) e os métodos são `+`
(públicos).

## Por que as outras estão erradas

- **a)** A ordem está trocada: `+` não é privado e `-` não é público.
- **c)** `#` não significa público: público é `+`; `#` é protegido.
- **d)** `-` não significa protegido: privado é `-`; protegido é `#`.
- **e)** Os símbolos não indicam tipos de dados (`int`, `String` etc.), e sim
  a visibilidade de cada atributo ou método.
