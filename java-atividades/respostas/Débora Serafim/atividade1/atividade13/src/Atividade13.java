class ArCondicionado {
    // Atributos
    String marca;
    int temperatura;
    boolean ligado;

    // Construtor
    ArCondicionado(String marca, int temperatura, boolean ligado) {
        this.marca = marca;
        this.temperatura = temperatura;
        this.ligado = ligado;
    }

    // Métodos
    void ligar() {
        ligado = true;
        System.out.println("Ar-condicionado ligado.");
    }

    void desligar() {
        ligado = false;
        System.out.println("Ar-condicionado desligado.");
    }

    void aumentarTemperatura() {
        if (!ligado) {
            System.out.println("O aparelho está desligado. Ligue-o primeiro.");
        } else if (temperatura < 30) {
            temperatura++;
        } else {
            // Regra: a temperatura não pode passar de 30
            System.out.println("Temperatura máxima atingida (30°C).");
        }
    }

    void diminuirTemperatura() {
        if (!ligado) {
            System.out.println("O aparelho está desligado. Ligue-o primeiro.");
        } else if (temperatura > 16) {
            temperatura--;
        } else {
            // Regra: a temperatura não pode ficar abaixo de 16
            System.out.println("Temperatura mínima atingida (16°C).");
        }
    }

    void exibirEstado() {
        System.out.println("Marca: " + marca);
        System.out.println("Temperatura: " + temperatura + "°C");
        System.out.println("Estado: " + (ligado ? "Ligado" : "Desligado"));
        System.out.println("-----------------------------");
    }
}

public class Atividade13 {
    public static void main(String[] args) {
        // 1 e 2. Cria o aparelho com valores iniciais
        ArCondicionado ar = new ArCondicionado("LG", 28, false);

        System.out.println("=== Estado inicial ===");
        ar.exibirEstado();

        // Tenta mexer na temperatura com o aparelho desligado
        System.out.println("=== Tentando alterar com o aparelho desligado ===");
        ar.aumentarTemperatura();

        // 3. Liga o aparelho
        System.out.println("=== Ligando ===");
        ar.ligar();
        ar.exibirEstado();

        // 4. Aumenta a temperatura até passar do limite
        System.out.println("=== Aumentando a temperatura ===");
        ar.aumentarTemperatura();
        ar.aumentarTemperatura();
        ar.aumentarTemperatura(); // tenta passar de 30
        ar.exibirEstado();

        // Diminui a temperatura até passar do limite mínimo
        System.out.println("=== Diminuindo a temperatura ===");
        for (int i = 0; i < 15; i++) {
            ar.diminuirTemperatura();
        }
        ar.exibirEstado();

        // Desliga o aparelho
        System.out.println("=== Desligando ===");
        ar.desligar();
        ar.exibirEstado();
    }
}