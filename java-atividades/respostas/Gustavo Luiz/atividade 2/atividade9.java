public class Dispositivo {
    private String marca;
    private boolean ligado;

    public Dispositivo(String marca) {
        this.marca = marca;
        this.ligado = false;
    }

    public void ligar() {
        if (!this.ligado) {
            this.ligado = true;
            System.out.printf("%s (%s) ligado.%n", this.getClass().getSimpleName(), this.marca);
        } else {
            System.out.printf("%s (%s) já está ligado.%n", this.getClass().getSimpleName(), this.marca);
        }
    }

    public void desligar() {
        if (this.ligado) {
            this.ligado = false;
            System.out.printf("%s (%s) desligado.%n", this.getClass().getSimpleName(), this.marca);
        } else {
            System.out.printf("%s (%s) já está desligado.%n", this.getClass().getSimpleName(), this.marca);
        }
    }

    public void exibirEstado() {
        String estado = this.ligado ? "Ligado" : "Desligado";
        System.out.printf("Dispositivo: %s | Marca: %s | Estado: %s%n",
                this.getClass().getSimpleName(), this.marca, estado);
    }

    public String getMarca() {
        return marca;
    }

    public boolean isLigado() {
        return ligado;
    }
}

public class Televisao extends Dispositivo {
    private int canal;

    public Televisao(String marca, int canalInicial) {
        super(marca);
        this.canal = Math.max(1, canalInicial);
    }

    public void mudarCanal(int novoCanal) {
        if (!isLigado()) {
            System.out.println("Não é possível mudar de canal: a televisão está desligada.");
            return;
        }
        if (novoCanal > 0) {
            this.canal = novoCanal;
            System.out.printf("TV %s sintonizada no canal %d.%n", getMarca(), this.canal);
        } else {
            System.out.println("Número de canal inválido.");
        }
    }

    @Override
    public void exibirEstado() {
        String estado = isLigado() ? "Ligada" : "Desligada";
        if (isLigado()) {
            System.out.printf("Televisão | Marca: %s | Estado: %s | Canal: %d%n",
                    getMarca(), estado, this.canal);
        } else {
            System.out.printf("Televisão | Marca: %s | Estado: %s%n",
                    getMarca(), estado);
        }
    }

    public int getCanal() {
        return canal;
    }
}

public class Computador extends Dispositivo {
    private String sistemaOperacional;

    public Computador(String marca, String sistemaOperacional) {
        super(marca);
        this.sistemaOperacional = sistemaOperacional;
    }

    @Override
    public void exibirEstado() {
        String estado = isLigado() ? "Ligado" : "Desligado";
        if (isLigado()) {
            System.out.printf("Computador | Marca: %s | Estado: %s | SO: %s%n",
                    getMarca(), estado, this.sistemaOperacional);
        } else {
            System.out.printf("Computador | Marca: %s | Estado: %s%n",
                    getMarca(), estado);
        }
    }

    public String getSistemaOperacional() {
        return sistemaOperacional;
    }
}

public class SistemaDispositivos {
    public static void main(String[] args) {
        Televisao tv = new Televisao("Samsung", 5);
        Computador pc = new Computador("Dell", "Linux Ubuntu");

        System.out.println("--- Estado Inicial ---");
        tv.exibirEstado();
        pc.exibirEstado();

        System.out.println("\n--- Ligando e Ajustando ---");
        tv.ligar();
        tv.mudarCanal(12);
        pc.ligar();

        System.out.println("\n--- Estado em Funcionamento ---");
        tv.exibirEstado();
        pc.exibirEstado();

        System.out.println("\n--- Desligando ---");
        tv.desligar();
        pc.desligar();

        System.out.println("\n--- Estado Final ---");
        tv.exibirEstado();
        pc.exibirEstado();
    }
}