class Televisao {
    // Atributos
    String marca;
    int volume;
    int canal;

    // Construtor
    Televisao(String marca, int volume, int canal) {
        this.marca = marca;
        this.volume = volume;
        this.canal = canal;
    }

    // Métodos
    void aumentarVolume() {
        // Regra: o volume não pode passar de 100
        if (volume < 100) {
            volume = Math.min(volume + 5, 100);
        } else {
            System.out.println("Volume máximo atingido (100).");
        }
    }

    void diminuirVolume() {
        // Regra: o volume não pode ficar abaixo de 0
        if (volume > 0) {
            volume = Math.max(volume - 5, 0);
        } else {
            System.out.println("Volume mínimo atingido (0).");
        }
    }

    void mudarCanal(int novoCanal) {
        if (novoCanal > 0) {
            canal = novoCanal;
        } else {
            System.out.println("Canal inválido.");
        }
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Volume: " + volume);
        System.out.println("Canal: " + canal);
        System.out.println("-----------------------------");
    }
}

public class Atividade11 {
    public static void main(String[] args) {
        // 1 e 2. Cria a televisão com valores iniciais
        Televisao tv = new Televisao("Samsung", 90, 3);

        System.out.println("=== Estado inicial ===");
        tv.exibirInformacoes();

        // 3. Aumenta o volume até passar do limite
        System.out.println("=== Aumentando o volume ===");
        tv.aumentarVolume();
        tv.aumentarVolume();
        tv.aumentarVolume(); // tenta passar de 100
        tv.exibirInformacoes();

        // Muda de canal
        System.out.println("=== Mudando de canal ===");
        tv.mudarCanal(12);
        tv.exibirInformacoes();

        // Diminui o volume até passar do limite mínimo
        System.out.println("=== Diminuindo o volume ===");
        for (int i = 0; i < 21; i++) {
            tv.diminuirVolume();
        }

        // 4. Exibe as informações atualizadas
        tv.exibirInformacoes();
    }
}