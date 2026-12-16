import java.util.ArrayList;
import java.util.List;

// Exemplo estrutural de classes e relacionamento (associação/composição)
class Mensagem {
    private String conteudo;

    public Mensagem(String conteudo) {
        this.conteudo = conteudo;
    }

    public String getConteudo() {
        return conteudo;
    }
}

class ObjetoParticipante {
    private String nome;
    private List<Mensagem> mensagensEnviadas = new ArrayList<>();

    public ObjetoParticipante(String nome) {
        this.nome = nome;
    }

    public void enviarMensagem(ObjetoParticipante destino, String texto) {
        Mensagem msg = new Mensagem(texto);
        mensagensEnviadas.add(msg);
        destino.receberMensagem(this, msg);
    }

    public void receberMensagem(ObjetoParticipante origem, Mensagem msg) {
        System.out.println("[" + origem.nome + " -> " + this.nome + "]: " + msg.getConteudo());
    }
}

public class Main {
    public static void main(String[] args) {
        ObjetoParticipante cliente = new ObjetoParticipante("Cliente");
        ObjetoParticipante servico = new ObjetoParticipante("ServicoPedido");

        // Simula uma sequência ordenada de mensagens entre objetos
        cliente.enviarMensagem(servico, "Solicitar criação de pedido");
        servico.enviarMensagem(cliente, "Confirmar pedido registrado");
    }
}