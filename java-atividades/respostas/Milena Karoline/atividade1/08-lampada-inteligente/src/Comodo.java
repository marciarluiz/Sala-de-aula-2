import java.util.ArrayList;
import java.util.List;

public class Comodo {
    private String nome;
    private List<Lampada> lampadas;

    public Comodo(String nome) {
        this.nome = nome;
        this.lampadas = new ArrayList<Lampada>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Lampada> getLampadas() {
        return lampadas;
    }

    public void adicionarLampada(Lampada lampada) {
        lampadas.add(lampada);
    }

    public void mostrarComodo() {
        System.out.println("Comodo: " + nome);
        for (Lampada lampada : lampadas) {
            lampada.mostrarEstado();
        }
    }

    @Override
    public String toString() {
        return "Comodo [nome=" + nome + ", lampadas=" + lampadas.size() + "]";
    }
}
