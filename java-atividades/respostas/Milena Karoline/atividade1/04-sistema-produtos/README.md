# Atividade 04 - Sistema de Produtos

## Enunciado resumido
Criar uma classe `Produto` com os atributos `nome`, `preco` e `quantidade`,
e os metodos `calcularValorEstoque`, `exibirProduto` e `aplicarDesconto`.
Classes de apoio: `Categoria` (categoria do produto) e `Estoque` (controle
de estoque do produto).

## Classes
- `Produto` - nome, preco, quantidade; calcularValorEstoque, exibirProduto, aplicarDesconto
- `Categoria` - nome, descricao; exibirDados
- `Estoque` - codigo, local, produto; exibirEstoque
- `Main` - cadastra e exibe 3 produtos, aplica desconto de 10% no primeiro

## Como compilar e rodar
```bash
cd src
javac *.java
java Main
```

## Saida esperada
```
Nome: Arroz
Preco: R$ 25.0
Quantidade: 10
Valor em estoque: R$ 250.0
Nome: Feijao
Preco: R$ 12.0
Quantidade: 20
Valor em estoque: R$ 240.0
Nome: Acucar
Preco: R$ 8.0
Quantidade: 15
Valor em estoque: R$ 120.0
Desconto de 10.0% aplicado. Novo preco: R$ 22.5
Nome: Arroz
Preco: R$ 22.5
Quantidade: 10
Valor em estoque: R$ 225.0
```
