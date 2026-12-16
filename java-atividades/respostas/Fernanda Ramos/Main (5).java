public class Main {
    public static void main(String[] args) throws Exception {
        Circulo circulo = new Circulo(10);
        Retangulo retangulo = new Retangulo(10, 30);

        circulo.exibirResultado();
        retangulo.exibirResultado();
    }
}


/*
                  +--------------------------------+
                  |       FormaGemetrica           |
                  +--------------------------------+
                  |                                |
                  +--------------------------------+
                  | + calcularArea(): double       |
                  |          {abstract}            |
                  +--------------------------------+
                               △
                      +--------+--------+
                      |                 |
          +---------------------+  +-------------------------+
          |       Circulo       |  |       Retangulo         |
          +---------------------+  +-------------------------+
          | - raio: double      |  | - base: double          |
          |                     |  | - altura: double        |
          +---------------------+  +-------------------------+
          | + Circulo(raio:     |  | + Retangulo(altura:      |
          |   double)           |  |   double, base: double) |
          | + calcularArea():   |  | + calcularArea():       |
          |   double            |  |   double                |
          | + exibirResultado():|  | + exibirResultado():    |
          |   void              |  |   void                  |
          +---------------------+  +-------------------------+

Legenda:
+ = public
- = private
# = protected

Relacionamentos:
Circulo extends FormaGemetrica
Retangulo extends FormaGemetrica

{abstract} = classe ou método abstrato
*/