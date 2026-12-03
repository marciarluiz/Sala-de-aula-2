package ArCondicionado;
public class Main {
    public static void main(String[] args) {

        // Criando um objeto da classe ArCondicionado
        ArCondicionado ar = new ArCondicionado("Samsung", 22, false);

        // Mostrando informações iniciais
        System.out.println("INFORMAÇÕES INICIAIS:");
        ar.mostrarInformacoes();

        // Ligando o aparelho
        ar.ligar();

        // Aumentando a temperatura
        ar.aumentarTemperatura();
        ar.aumentarTemperatura();

        // Diminuindo a temperatura
        ar.diminuirTemperatura();

        // Mostrando informações atualizadas
        System.out.println("INFORMAÇÕES ATUALIZADAS:");
        ar.mostrarInformacoes();

        // Testando o limite máximo
        for (int i = 0; i < 20; i++) {
            ar.aumentarTemperatura();
        }

        // Testando o limite mínimo
        for (int i = 0; i < 20; i++) {
            ar.diminuirTemperatura();
        }

        // Desligando o aparelho
        ar.desligar();

        // Mostrando informações finais
        System.out.println("INFORMAÇÕES FINAIS:");
        ar.mostrarInformacoes();
    }
}
