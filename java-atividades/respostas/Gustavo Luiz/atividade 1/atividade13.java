class ArCondicionado {
    String marca;
    int temperatura;
    boolean ligado;

    // Método para ligar o aparelho
    public void ligar() {
        this.ligado = true;
        System.out.println("-> O ar-condicionado " + this.marca + " foi LIGADO.");
    }

    // Método para desligar o aparelho
    public void desligar() {
        this.ligado = false;
        System.str.println = null; // Apenas para manter a limpeza visual se necessário, usamos a linha abaixo:
        System.out.println("-> O ar-condicionado " + this.marca + " foi DESLIGADO.");
    }

    // Método para aumentar a temperatura (respeitando o limite máximo de 30 °C)
    public void aumentarTemperatura() {
        if (!this.ligado) {
            System.out.println("-> AVISO: O aparelho está desligado. Ligue-o para ajustar a temperatura.");
            return;
        }
        
        if (this.temperatura < 30) {
            this.temperatura++;
            System.out.println("-> Temperatura aumentada para: " + this.temperatura + " °C");
        } else {
            System.out.println("-> AVISO: Limite máximo atingido! A temperatura não pode passar de 30 °C.");
        }
    }

    // Método para diminuir a temperatura (respeitando o limite mínimo de 16 °C)
    public void diminuirTemperatura() {
        if (!this.ligado) {
            System.out.println("-> AVISO: O aparelho está desligado. Ligue-o para ajustar a temperatura.");
            return;
        }

        if (this.temperatura > 16) {
            this.temperatura--;
            System.out.println("-> Temperatura diminuída para: " + this.temperatura + " °C");
        } else {
            System.out.println("-> AVISO: Limite mínimo atingido! A temperatura não pode ser inferior a 16 °C.");
        }
    }

    // Método auxiliar para exibir o estado atual
    public void mostrarStatus() {
        System.out.println("----------------------------------------");
        System.out.println("Marca: " + this.marca);
        System.out.println("Status: " + (this.ligado ? "Ligado" : "Desligado"));
        System.out.println("Temperatura Atual: " + this.temperatura + " °C");
        System.out.println("----------------------------------------");
    }
}

public class ControleTemperatura {
    public static void main(String[] args) {
        // 1 e 2. Criação do objeto e atribuição de valores iniciais
        ArCondicionado meuAr = new ArCondicionado();
        meuAr.marca = "Samsung";
        meuAr.temperatura = 22; // Temperatura inicial padrão
        meuAr.ligado = false;   // Inicia desligado

        System.out.println("=== ESTADO INICIAL ===");
        meuAr.mostrarStatus();

        // 3. Demonstração dos métodos para ligar e desligar
        System.out.println("\n=== OPERAÇÃO DE LIGAR ===");
        meuAr.ligar();
        meuAr.mostrarStatus();

        // 4. Aumentando e diminuindo a temperatura
        System.out.println("\n=== AJUSTANDO A TEMPERATURA ===");
        meuAr.aumentarTemperatura(); // Sobe para 23 °C
        meuAr.aumentarTemperatura(); // Sobe para 24 °C
        meuAr.diminuisTemperaturaCasoNecessario(); // (ou apenas diminuir)
        meuAr.diminuirTemperatura(); // Desce para 23 °C

        // Testando as regras de limite (16 °C e 30 °C)
        System.out.println("\n=== TESTANDO OS LIMITES DE SEGURANÇA ===");
        
        // Forçando o limite mínimo (16 °C)
        System.out.println("Tentando reduzir abaixo de 16 °C:");
        for (int i = 0; i < 10; i++) {
            meuAr.diminuirTemperatura();
        }

        meuAr.mostrarStatus();

        // Forçando o limite máximo (30 °C)
        System.out.println("\nTentando elevar acima de 30 °C:");
        for (int i = 0; i < 20; i++) {
            meuAr.aumentarTemperatura();
        }

        meuAr.mostrarStatus();

        // Desligando o aparelho ao final
        System.out.println("\n=== OPERAÇÃO DE DESLIGAR ===");
        meuAr.desligar();
        meuAr.mostrarStatus();
    }
}