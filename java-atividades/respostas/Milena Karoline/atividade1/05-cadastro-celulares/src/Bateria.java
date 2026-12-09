public class Bateria {
    private int capacidade;
    private int nivel;

    public Bateria(int capacidade, int nivel) {
        this.capacidade = capacidade;
        this.nivel = nivel;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public void carregar(int carga) {
        nivel += carga;
        if (nivel > 100) {
            nivel = 100;
        }
        System.out.println("Bateria carregada. Nivel atual: " + nivel + "%");
    }

    public void exibirDados() {
        System.out.println("Capacidade: " + capacidade + " mAh");
        System.out.println("Nivel: " + nivel + "%");
    }
}
