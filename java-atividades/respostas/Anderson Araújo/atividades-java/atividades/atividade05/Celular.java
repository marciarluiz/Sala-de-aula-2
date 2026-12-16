public class Celular {
    String marca;
    String modelo;
    int bateria; // 0 a 100
    boolean ligado;

    public Celular(String marca, String modelo, int bateria) {
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
    }

    public void ligar() {
        if (bateria == 0) {
            System.out.println(marca + " " + modelo + " sem bateria, não é possível ligar.");
            return;
        }
        ligado = true;
        System.out.println(marca + " " + modelo + " ligado.");
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca + " | Modelo: " + modelo + " | Bateria: " + bateria + "%");
    }

    public void carregarBateria() {
        System.out.println("Carregando " + marca + " " + modelo + "...");
        while (bateria < 100) {
            bateria = Math.min(100, bateria + 20);
            System.out.println("  Bateria: " + bateria + "%");
        }
        System.out.println("Carga completa.");
    }

    public static void main(String[] args) {
        Celular c1 = new Celular("Samsung", "Galaxy S23", 35);
        Celular c2 = new Celular("Apple", "iPhone 14", 0);

        c1.exibirInformacoes();
        c2.exibirInformacoes();

        c1.ligar();
        c2.ligar(); // sem bateria

        System.out.println();
        c1.carregarBateria();
        c2.carregarBateria();

        System.out.println();
        c2.ligar();
        c1.exibirInformacoes();
        c2.exibirInformacoes();
    }
}
