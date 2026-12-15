# Atividade 2 — Programação Orientada a Objetos (Java)
**UML, Herança e Noções de Polimorfismo**

## Estrutura da pasta

| Pasta | Sistema | Classes |
|---|---|---|
| `atividade-01` | Funcionários | Funcionario, Gerente, Vendedor |
| `atividade-02` | Animais | Animal, Cachorro, Gato |
| `atividade-03` | Veículos | Veiculo, Carro, Moto |
| `atividade-04` | Produtos | Produto, ProdutoEletronico, ProdutoAlimenticio |
| `atividade-05` | Sistema bancário | ContaBancaria, ContaCorrente, ContaPoupanca |
| `atividade-06` | Formas geométricas | FormaGeometrica (abstrata), Circulo, Retangulo |
| `atividade-07` | Biblioteca | MaterialBiblioteca, Livro, Revista |
| `atividade-08` | Pagamentos | Pagamento, PagamentoPix, PagamentoCartao |
| `atividade-09` | Dispositivos eletrônicos | Dispositivo, Televisao, Computador |
| `atividade-10` | Transporte | Transporte, Onibus, Bicicleta |

Cada pasta contém os arquivos `.java`, a classe `Main` (usada só para criar objetos e testar) e o diagrama UML em três formatos: `diagrama_uml.png` (imagem), `diagrama_uml.svg` e `diagrama_uml.drawio` (editável no diagrams.net / draw.io).

## Como compilar e executar

```bash
cd atividade-01
javac *.java
java Main
```

Todos os programas foram compilados e executados com Java 21 sem erros.

## Observações sobre os nomes de métodos
Alguns nomes do enunciado estavam ilegíveis (por exemplo `PadDados()`, `Produto()` como método, `provante()`). Eu os interpretei assim:

- Atividade 1 e 2: `PadDados()` → `exibirDados()`
- Atividade 4: `Produto()` (método) → `exibirInformacoes()`; o atributo "Valor de dados" → `dataValidade`
- Atividade 8: `pagamento()` → `processarPagamento()` e `provante()` → `comprovante()`
- Atividade 3: `cilindros` foi mantido como `int cilindros`.

Se o professor usou outros nomes, basta renomear os métodos.

---

## Questões de múltipla escolha

### Atividade 11 — Estilo FCC (2020)
**Resposta: b) Um modelo que define atributos e comportamentos de objetos.**
O enunciado traz "aula", mas o termo correto é **classe**. Classe é o molde (modelo) que define atributos e métodos. A alternativa (a) descreve um *objeto* (instância).

### Atividade 12 — Estilo FGV (2023)
**Resposta: c) Encapsulamento.**
O atributo `saldo` só é alterado por meio dos métodos `depositar()` e `sacar()`. É a ideia de esconder os dados e controlar o acesso a eles.

### Atividade 13 — Estilo VUNESP (2022)
**Resposta: e) Herança.**
`Professor` e `Aluno` herdam os atributos `nome` e `cpf` da classe `Pessoa`. É um relacionamento do tipo "é um" (generalização/especialização).

### Atividade 14 — Estilo Instituto AOCP (2024)
**Resposta: a) Polimorfismo.**
A mesma operação (`emitirSom()`) tem comportamentos diferentes conforme o objeto (Cachorro ou Gato).

### Atividade 15 — Estilo Cebraspe (2021)
**Resposta: d) É uma linguagem visual padronizada utilizada para especificar, visualizar e documentar sistemas.**
UML não é linguagem de programação, não é só para bancos de dados, nem só para interfaces, e não é compilador.

### Atividade 16 — Estilo FCC (2022)
**Resposta: b) Público, privado e protegido.**
`+` = público, `-` = privado e `#` = protegido.

### Atividade 17 — Estilo FGV (2023)
**Resposta: c) Os atributos são privados e os métodos apresentados são públicos.**
Observação: na representação do enunciado os símbolos de visibilidade (`-` e `+`) não aparecem. Na versão original da questão, os atributos vêm com `-` (privado) e os métodos com `+` (público), e é isso que torna a alternativa (c) a correta.

### Atividade 18 — Estilo VUNESP (2024)
**Resposta: a) 1 para 0..\***
Um usuário pode ter nenhum ou vários empréstimos (`0..*`), e cada empréstimo pertence a exatamente um usuário (`1`).

### Atividade 19 — Estilo Instituto Quadrix (2023)
**Resposta: e) Diagrama de casos de uso: representa funcionalidades e atores; diagrama de classes: representa classes e relacionamentos; diagrama de sequência: representa interações ao longo do tempo.**
É a única alternativa que associa corretamente cada diagrama à sua finalidade.

### Atividade 20 — Código Java
**Resposta: b) A classe Cachorro herda da classe Animal e sobrescreve o método emitirSom(), fazendo com que a mensagem "Au au!" seja exibida.**
- (a) Errada: subclasse pode ter método com o mesmo nome; isso é sobrescrita.
- (c) Errada: `extends` indica herança, não cria objetos.
- (d) Errada: `@Override` apenas indica que o método está sobrescrevendo outro; não impede a execução.
- (e) Errada: o objeto é do tipo `Cachorro`, então o método da subclasse é executado.
