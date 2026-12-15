
class Celular {
    String marca;
    String modelo;
    int bateria;

    // Liga o celular
    void ligar() {
        System.out.println("O celular " + modelo + " esta ligando...");
    }

    // Exibe as informacoes
    void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Bateria: " + bateria + "%");
        System.out.println("-----------------");
    }

    // Carrega a bateria ate 100%
    void carregarBateria() {
        if (bateria < 0 || bateria > 100) {
            System.out.println("Nivel de bateria invalido.");
            return;
        }

        System.out.println("Carregando a bateria do " + modelo + "...");

        while (bateria < 100) {
            bateria = bateria + 10;

            if (bateria > 100) {
                bateria = 100;
            }

            System.out.println("Bateria: " + bateria + "%");
        }

        System.out.println("Bateria carregada!");
        System.out.println("-----------------");
    }
}

public class Atividade5 {
    public static void main(String[] args) {

        Celular cel1 = new Celular();
        cel1.marca = "Samsung";
        cel1.modelo = "Galaxy A54";
        cel1.bateria = 35;

        Celular cel2 = new Celular();
        cel2.marca = "Motorola";
        cel2.modelo = "Moto G84";
        cel2.bateria = 72;

        cel1.ligar();
        cel2.ligar();

        System.out.println("-----------------");

        cel1.exibirInformacoes();
        cel2.exibirInformacoes();

        cel1.carregarBateria();
        cel2.carregarBateria();

        cel1.exibirInformacoes();
        cel2.exibirInformacoes();
    }
}
