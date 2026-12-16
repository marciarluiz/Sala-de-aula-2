
class ArCondicionado {
    String marca;
    int temperatura;
    boolean ligado;

    void ligar() {
        ligado = true;
        System.out.println("Ar-condicionado ligado!");
    }

    void desligar() {
        ligado = false;
        System.out.println("Ar-condicionado desligado!");
    }

    void aumentarTemperatura() {
        if (temperatura < 30) {
            temperatura++;
        }
    }

    void diminuirTemperatura() {
        if (temperatura > 16) {
            temperatura--;
        }
    }

    void mostrarDados() {
        System.out.println("Marca: " + marca);
        System.out.println("Temperatura: " + temperatura);

        if (ligado) {
            System.out.println("Estado: Ligado");
        } else {
            System.out.println("Estado: Desligado");
        }
    }
}

public class Atividade13 {
    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado();

        ar.marca = "LG";
        ar.temperatura = 22;

        ar.ligar();
        ar.aumentarTemperatura();
        ar.aumentarTemperatura();
        ar.diminuirTemperatura();

        ar.mostrarDados();

        ar.desligar();
    }
}
