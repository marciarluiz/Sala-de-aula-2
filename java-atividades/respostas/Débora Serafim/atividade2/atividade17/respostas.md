Atividade 17 — Estilo FGV — 2023
Considere a seguinte representação de uma classe UML: Aluno

nome : String
matricula : int
getNome() : String
estudar() : void Com base nessa representação, é correto afirmar que: a) Os atributos nome e matricula são públicos. b) O método estudar() retorna obrigatoriamente um texto. c) Os atributos são privados e os métodos apresentados são públicos. d) A classe não possui atributos. e) O método getNome() é privado e não retorna valores.

A resposta é a letra C) Os atributos são privados e os métodos apresentados são públicos.
Porque o sinal - antes de nome e matrícula significa que esses atributos são privados, ou seja, não podem ser acessados diretamente de outras classes. Já o sinal + antes dos métodos indica que eles são públicos e podem ser utilizados por outras classes. Além disso, o getNome() retorna o nome do aluno, enquanto o estudar() não retorna nenhum valor, pois está definido como void.