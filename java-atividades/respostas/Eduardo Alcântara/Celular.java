class Celular {
    String marca;
    String modelo;
    int bateria; // 0 a 100
    boolean ligado;

    void ligar() {
        if (bateria <= 0) {
            System.out.println(modelo + ": sem bateria, não é possível ligar.");
        } else {
            ligado = true;
            System.out.println(modelo + " ligado.");
        }
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + marca + " | Modelo: " + modelo + " | Bateria: " + bateria + "%"
                + " | Ligado: " + (ligado ? "sim" : "não"));
    }

    void carregarBateria() {
        System.out.println("Carregando " + modelo + "...");
        while (bateria < 100) {
            bateria = Math.min(100, bateria + 25);
            System.out.println("  Bateria em " + bateria + "%");
        }
        System.out.println(modelo + " totalmente carregado.");
    }
}

public class Main {
    public static void main(String[] args) {
        Celular c1 = new Celular();
        c1.marca = "Samsung"; c1.modelo = "Galaxy S23"; c1.bateria = 40;
        Celular c2 = new Celular();
        c2.marca = "Motorola"; c2.modelo = "Moto G"; c2.bateria = 0;

        c1.exibirInformacoes();
        c2.exibirInformacoes();

        c1.ligar();
        c2.ligar();          // sem bateria

        c1.carregarBateria();
        c2.carregarBateria();
        c2.ligar();

        c1.exibirInformacoes();
        c2.exibirInformacoes();
    }
}
