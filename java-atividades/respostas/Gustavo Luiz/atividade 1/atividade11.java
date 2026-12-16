public class Televisao {
    // Atributos da classe
    String marca;
    int volume;
    int canal;

    // Método para aumentar o volume (com limite máximo de 100)
    public void aumentarVolume() {
        if (volume < 100) {
            volume++;
            System.out.println("Volume aumentado para: " + volume);
        } else {
            System.out.println("Atenção: A TV já está no volume máximo (100)!");
        }
    }

    // Método para diminuir o volume (com limite mínimo de 0)
    public void diminuirVolume() {
        if (volume > 0) {
            volume--;
            System.out.println("Volume diminuído para: " + volume);
        } else {
            System.out.println("Atenção: A TV já está no mudo (volume 0)!");
        }
    }

    // Método para mudar de canal
    public void mudarCanal(int novoCanal) {
        if (novoCanal > 0) {
            canal = novoCanal;
            System.out.println("Canal alterado para: " + canal);
        } else {
            System.out.println("Canal inválido! O número do canal deve ser maior que zero.");
        }
    }

    // Método para exibir as informações atualizadas da televisão
    public void exibirInformacoes() {
        System.out.println("----------------------------------------");
        System.out.println("Marca da TV: " + marca);
        System.out.println("Canal Atual: " + canal);
        System.out.println("Volume Atual: " + volume);
        System.out.println("----------------------------------------");
    }

    // Método principal (main) para executar o programa
    public static void main(String[] args) {
        // 1 e 2. Criando um objeto da classe Televisao e atribuindo valores iniciais
        Televisao minhaTv = new Televisao();
        minhaTv.marca = "Samsung";
        minhaTv.volume = 20; // Volume inicial moderado
        minhaTv.canal = 5;   // Canal inicial

        // Exibindo o estado inicial
        System.out.println("=== ESTADO INICIAL DA TELEVISÃO ===");
        minhaTv.exibirInformacoes();

        // 3. Simulado o usuário alterando canal e volume
        System.out.println("\n=== SIMULANDO O CONTROLE REMOTO ===");
        
        // Mudando de canal
        minhaTv.mudarCanal(12);
        minhaTv.mudarCanal(45);

        // Aumentando o volume algumas vezes
        minhaTv.aumentarVolume();
        minhaTv.aumentarVolume();

        // Diminuindo o volume
        minhaTv.diminuirVolume();

        // Testando os limites (forçando o volume para o máximo para testar a regra)
        System.out.println("\n=== TESTANDO OS LIMITES DE VOLUME ===");
        minhaTv.volume = 99; // Ajustando para perto do limite para o teste
        minhaTv.aumentarVolume(); // Vai para 100
        minhaTv.aumentarVolume(); // Vai tentar passar de 100 e acionar o bloqueio

        // 4. Exibindo as informações atualizadas da televisão
        System.out.println("\n=== STATUS FINAL DA TELEVISÃO ===");
        minhaTv.exibirInformacoes();
    }
}