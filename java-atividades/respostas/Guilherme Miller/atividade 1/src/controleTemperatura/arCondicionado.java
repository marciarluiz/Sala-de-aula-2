package controleTemperatura;

public class arCondicionado {
    public String marca;
    public int temperatura;
    public boolean ligado;

    public arCondicionado(
            String marca,
            int temperatura,
            boolean ligado) {

        if (temperatura < 16 || temperatura > 30) {
            System.out.println("Temperatura inválida!");
            return;
        }

        this.marca = marca;
        this.temperatura = temperatura;
        this.ligado = ligado;
    }

    public void ligar() {
        if (ligado) {
            System.out.println("O ar condicionado já esta ligado!");
            return;
        }

        this.ligado = true;
    }

    public void desligar() {
        if (!ligado) {
            System.out.println("O ar condicionado já esta desligado!");
            return;
        }

        this.ligado = false;
    }

    public void aumentarTemperatura() {
        if (temperatura == 30) {
            System.out.println("A temperatura já está no maximo!");
            return;
        }

        temperatura = temperatura + 1;
    }

    public void diminuirTemperatura() {
        if (temperatura == 16) {
            System.out.println("A temperatura já está no minimo!");
            return;
        }

        temperatura = temperatura - 1;
    }

    public void mostrarArCondicionado() {
        System.out.println("=== exibir ar-condicionado ===");
        System.out.println("Marca: " + this.marca);
        System.out.println("Temperatura: " + this.temperatura);
        System.out.println("Ligado? " + (this.ligado ? "sim" : "não"));
        System.out.println();
    }
}
