# Respostas — Java (POO)

**Aluna:** Milena Karoline dos Santos Souza
**Repositório de origem:** Sala-de-aula-2 — `java-atividades` (atividade1 e atividade2)
**Java utilizado nos testes:** OpenJDK 21.0.13.1

## Estrutura

```
respostas/Milena Karoline/
├── README.md                  <- este arquivo
├── atividade1/                <- 13 exercícios práticos
│   ├── 01-conta-bancaria/
│   ├── 02-cadastro-alunos/
│   ├── 03-cadastro-veiculos/
│   ├── 04-sistema-produtos/
│   ├── 05-cadastro-celulares/
│   ├── 06-cadastro-animais/
│   ├── 07-alunos-notas/
│   ├── 08-lampada-inteligente/
│   ├── 09-cadastro-livros/
│   ├── 10-calculadora/
│   ├── 11-controle-televisao/
│   ├── 12-controle-estoque/
│   └── 13-ar-condicionado/
└── atividade2/                <- 10 exercícios de herança/polimorfismo + 10 questões de múltipla escolha
    ├── 01-sistema-funcionarios/
    ├── 02-sistema-animais/
    ├── 03-sistema-veiculos/
    ├── 04-sistema-produtos/
    ├── 05-sistema-bancario/
    ├── 06-formas-geometricas/
    ├── 07-sistema-biblioteca/
    ├── 08-sistema-pagamentos/
    ├── 09-sistema-dispositivos/
    ├── 10-sistema-transporte/
    ├── 11-classe-modelo/
    ├── 12-encapsulamento/
    ├── 13-heranca/
    ├── 14-polimorfismo/
    ├── 15-uml-linguagem-visual/
    ├── 16-visibilidade-uml/
    ├── 17-atributos-metodos-uml/
    ├── 18-multiplicidade/
    ├── 19-diagramas-uml/
    └── 20-codigo-animal-cachorro/
```

Cada pasta de atividade contém:

| Arquivo | Conteúdo |
|---|---|
| `src/` | 3 classes de domínio + `Main.java` (4 arquivos `.java`, sem `package`, sem dependências externas) |
| `diagrama-uml.md` | Diagrama de classes em Mermaid + código PlantUML |
| `diagrama-uml.puml` | Diagrama de classes em PlantUML (para abrir no PlantUML, diagrams.net ou StarUML) |
| `README.md` | Enunciado resumido, classes, como compilar/rodar e saída esperada |
| `resposta.md` | Só na atividade2, questões 11–20: alternativa correta + justificativa |

## Como compilar e rodar (qualquer atividade)

```bash
cd atividade1/01-conta-bancaria/src   # ou qualquer outra pasta de atividade
javac *.java
java Main
```

Os programas usam valores fixos no `Main` (sem entrada interativa), então a saída é sempre a mesma e pode ser conferida com o `README.md` de cada pasta.

Para testar todas as 33 atividades de uma vez (a partir da pasta da aluna):

```bash
for d in atividade1/*/src atividade2/*/src; do
  (cd "$d" && javac *.java && java Main)
done
```

## Atividade 1 — resumo

| Nº | Pasta | Classes principais |
|---|---|---|
| 01 | 01-conta-bancaria | ContaBancaria, Cliente, Transacao |
| 02 | 02-cadastro-alunos | Aluno, Curso, Matricula |
| 03 | 03-cadastro-veiculos | Carro, Motor, Motorista |
| 04 | 04-sistema-produtos | Produto, Categoria, Estoque |
| 05 | 05-cadastro-celulares | Celular, Bateria, Carregador |
| 06 | 06-cadastro-animais | Cachorro, Dono, Brinquedo |
| 07 | 07-alunos-notas | Aluno, Disciplina, Boletim |
| 08 | 08-lampada-inteligente | Lampada, Interruptor, Comodo |
| 09 | 09-cadastro-livros | Livro, Autor, Editora |
| 10 | 10-calculadora | Calculadora, Operacao, Resultado |
| 11 | 11-controle-televisao | Televisao, ControleRemoto, Canal |
| 12 | 12-controle-estoque | Produto, Estoque, MovimentacaoEstoque |
| 13 | 13-ar-condicionado | ArCondicionado, ControleRemoto, Ambiente |

Regras respeitadas: saldo nunca negativo (01), carro não liga duas vezes sem desligar (03), desconto percentual (04), aprovado com média ≥ 7 (07), volume 0–100 (11), estoque nunca negativo (12), temperatura 16–30 °C (13), divisão por zero tratada (10).

## Atividade 2 — resumo

| Nº | Pasta | Classes |
|---|---|---|
| 01 | 01-sistema-funcionarios | Funcionario, Gerente, Vendedor |
| 02 | 02-sistema-animais | Animal, Cachorro, Gato |
| 03 | 03-sistema-veiculos | Veiculo, Carro, Moto |
| 04 | 04-sistema-produtos | Produto, ProdutoEletronico, ProdutoAlimenticio |
| 05 | 05-sistema-bancario | ContaBancaria, ContaCorrente, ContaPoupanca |
| 06 | 06-formas-geometricas | FormaGeometrica (abstrata), Circulo, Retangulo |
| 07 | 07-sistema-biblioteca | MaterialBiblioteca, Livro, Revista |
| 08 | 08-sistema-pagamentos | Pagamento, PagamentoPix, PagamentoCartao |
| 09 | 09-sistema-dispositivos | Dispositivo, Televisao, Computador |
| 10 | 10-sistema-transporte | Transporte, Onibus, Bicicleta |

Nas atividades 01–10 foram usados `extends`, `super()` nos construtores das subclasses, atributos `private` com getters/setters e `@Override` nos métodos sobrescritos. Os objetos são criados individualmente no `Main`, sem vetores ou listas.

### Gabarito das questões 11–20

| Questão | Resposta | Conceito |
|---|---|---|
| 11 | **b** | Classe é um modelo que define atributos e comportamentos |
| 12 | **c** | Encapsulamento |
| 13 | **e** | Herança |
| 14 | **a** | Polimorfismo |
| 15 | **d** | UML é linguagem visual padronizada para especificar, visualizar e documentar sistemas |
| 16 | **b** | `+`, `-` e `#` = público, privado e protegido |
| 17 | **c** | Atributos privados e métodos públicos |
| 18 | **a** | Multiplicidade 1 para 0..* |
| 19 | **e** | Casos de uso = funcionalidades e atores; classes = classes e relacionamentos; sequência = interações ao longo do tempo |
| 20 | **b** | Cachorro herda de Animal e sobrescreve `emitirSom`, exibe "Au au!" |

Cada uma dessas questões tem o arquivo `resposta.md` com a justificativa e um mini-programa demonstrativo em `src/` que prova o conceito.

## Testes

Todas as 33 pastas foram compiladas e executadas com sucesso com `javac 21.0.13.1` (`javac *.java && java Main` em cada `src/`): **33 de 33 passaram, 0 falhas**. Nenhum arquivo `.class` foi deixado na entrega.

Exemplo de saída (atividade1/01-conta-bancaria):

```
Deposito de R$ 1000.0 realizado.
Saque de R$ 500.0 realizado.
Titular: Milena Karoline dos Santos Souza
Conta: 12345
Saldo atual: R$ 500.0
```
