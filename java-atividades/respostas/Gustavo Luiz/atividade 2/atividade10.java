public class Transporte {
    private String modelo;
    private int capacidadePassageiros;

    public Transporte(String modelo, int capacidadePassageiros) {
        this.modelo = modelo;
        this.capacidadePassageiros = Math.max(1, capacidadePassageiros);
    }

    public void mover() {
        System.out.printf("O transporte '%s' está em movimento.%n", this.modelo);
    }

    public void exibirInformacoes() {
        System.out.printf("Transporte: %s | Modelo: %s | Capacidade: %d passageiros%n",
                this.getClass().getSimpleName(), this.modelo, this.capacidadePassageiros);
    }

    public String getModelo() {
        return modelo;
    }

    public int getCapacidadePassageiros() {
        return capacidadePassageiros;
    }
}

public class Onibus extends Transporte {
    private double tarifa;

    public Onibus(String modelo, int capacidadePassageiros, double tarifa) {
        super(modelo, capacidadePassageiros);
        this.tarifa = Math.max(0.0, tarifa);
    }

    @Override
    public void mover() {
        System.out.printf("Ônibus '%s' seguindo pela rota com tarifa de R$ %.2f.%n",
                getModelo(), this.tarifa);
    }

    @Override
    public void exibirInformacoes() {
        System.out.printf("Ônibus | Modelo: %s | Capacidade: %d passageiros | Tarifa: R$ %.2f%n",
                getModelo(), getCapacidadePassageiros(), this.tarifa);
    }

    public double getTarifa() {
        return tarifa;
    }
}

public class Bicicleta extends Transporte {
    private String tipo;

    public Bicicleta(String modelo, int capacidadePassageiros, String tipo) {
        super(modelo, capacidadePassageiros);
        this.tipo = tipo;
    }

    @Override
    public void mover() {
        System.out.printf("Bicicleta '%s' (%s) pedalando pela ciclovia.%n",
                getModelo(), this.tipo);
    }

    @Override
    public void exibirInformacoes() {
        System.out.printf("Bicicleta | Modelo: %s | Tipo: %s | Capacidade: %d passageiro(s)%n",
                getModelo(), this.tipo, getCapacidadePassageiros());
    }

    public String getTipo() {
        return tipo;
    }
}

public class SistemaTransporte {
    public static void main(String[] args) {
        Transporte onibus = new Onibus("Volvo B270F", 44, 4.90);
        Transporte bicicleta = new Bicicleta("Caloi Explorer", 1, "Mountain Bike");

        System.out.println("--- Informações dos Transportes ---");
        onibus.exibirInformacoes();
        bicicleta.exibirInformacoes();

        System.out.println("\n--- Em Movimento ---");
        onibus.mover();
        bicicleta.mover();
    }
}
