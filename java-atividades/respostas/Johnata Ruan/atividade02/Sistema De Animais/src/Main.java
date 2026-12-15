public class Main {
    public static void main(String[] args) throws Exception {
        Gato gato1 = new Gato("Frajola", 6, "Persa", "Branco");
        Cachorro cachorro1 = new Cachorro("Rex", 12, "Vira-lata", "caramelo");
    
        gato1.exibirDados();
        gato1.emitirSom();


        cachorro1.exibirDados();
        cachorro1.emitirSom();
    }
}

/*
                    +---------------------------+
                    |           Animal          |
                    +---------------------------+
                    | - nome: String            |
                    | - idade: int              |
                    +---------------------------+
                    | + Animal(nome: String,    |
                    |          idade: int)      |
                    | + emitirSom(): void       |
                    | + exibirDados(): void     |
                    +---------------------------+
                               △
                      +--------+--------+
                      |                 |
          +-------------------+  +-------------------+
          |      Cachorro     |  |       Gato        |
          +-------------------+  +-------------------+
          | - raca: String    |  | - raca: String    |
          | - cor: String     |  | - cor: String     |
          +-------------------+  +-------------------+
          | + Cachorro(...)   |  | + Gato(...)       |
          | + emitirSom():    |  | + emitirSom():    |
          |   void            |  |   void            |
          | + exibirDados():  |  | + exibirDados():  |
          |   void            |  |   void            |
          +-------------------+  +-------------------+

Legenda:
+ = public
- = private
# = protected

Relacionamento:
Cachorro extends Animal
Gato extends Animal
*/