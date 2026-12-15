public class Main{
    public static void main(String[] args) throws Exception {
        Computador pc = new Computador("Lenovo", false, "Windows");
        Televisao tv = new Televisao("Samsung", false, 13);

        pc.ligar();
        pc.desligar();
        pc.exibirEstado();

        tv.ligar();
        tv.desligar();
        tv.exibirEstado();
    }
}

/*
                    +--------------------------------------+
                    |              Dispositivo             |
                    |              <<abstract>>             |
                    +--------------------------------------+
                    | - marca: String                      |
                    | - ligado: boolean                    |
                    +--------------------------------------+
                    | + Dispositivo(marca: String,          |
                    |   ligado: boolean)                   |
                    | + ligar(): void {abstract}           |
                    | + desligar(): void {abstract}        |
                    | + exibirEstado(): void {abstract}    |
                    | + getLigado(): boolean               |
                    | + setLigado(valor: boolean): boolean |
                    +--------------------------------------+
                                  △
                         +--------+--------+
                         |                 |
              +----------------------+  +----------------------+
              |      Computador      |  |      Televisao       |
              +----------------------+  +----------------------+
              | - sistemaOperacional:|  | - canal: int         |
              |   String             |  +----------------------+
              +----------------------+  | + Televisao(         |
              | + Computador(        |  |   marca: String,     |
              |   marca: String,     |  |   ligado: boolean,   |
              |   ligado: boolean,   |  |   canal: int)        |
              |   sistemaOperacional:|  | + ligar(): void      |
              |   String)            |  | + desligar(): void   |
              | + ligar(): void      |  | + exibirEstado():void|
              | + desligar(): void   |  +----------------------+
              | + exibirEstado():void|
              +----------------------+

Legenda:
+ = public
- = private
# = protected

Relacionamentos:
Computador extends Dispositivo
Televisao extends Dispositivo

<<abstract>> = classe abstrata
{abstract} = método abstrato
*/