public class Main {
    public static void main(String[] args) throws Exception {
        Bicicleta bike = new Bicicleta("Calloi", 1, "Corrida");
        Onibus onibus = new Onibus("Mercedes", 45, 3.50);

        bike.mover();
        bike.exibirInformacoes();

        onibus.mover();
        onibus.exibirInformacoes();
    }
}

/*
                    +--------------------------------------+
                    |               Transporte             |
                    |              <<abstract>>             |
                    +--------------------------------------+
                    | - modelo: String                     |
                    | - capacidadePassageiros: int         |
                    +--------------------------------------+
                    | + Transporte(modelo: String,          |
                    |   capacidadePassageiros: int)        |
                    | + mover(): void {abstract}           |
                    | + exibirInformacoes(): void          |
                    +--------------------------------------+
                                  △
                         +--------+--------+
                         |                 |
              +----------------------+  +----------------------+
              |        Onibus        |  |      Bicicleta       |
              +----------------------+  +----------------------+
              | - tarifa: double     |  | - tipo: String       |
              +----------------------+  +----------------------+
              | + Onibus(            |  | + Bicicleta(         |
              |   modelo: String,    |  |   modelo: String,    |
              |   capacidadePassagei-|  |   capacidadePassagei-|
              |   ros: int,          |  |   ros: int,          |
              |   tarifa: double)    |  |   tipo: String)      |
              | + mover(): void      |  | + mover(): void      |
              | + exibirInformacoes():| | + exibirInformacoes():|
              |   void               |  |   void               |
              +----------------------+  +----------------------+

Legenda:
+ = public
- = private
# = protected

Relacionamentos:
Onibus extends Transporte
Bicicleta extends Transporte

<<abstract>> = classe abstrata
{abstract} = método abstrato
*/