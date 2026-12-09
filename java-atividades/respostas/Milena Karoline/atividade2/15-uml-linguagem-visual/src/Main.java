public class Main {
    public static void main(String[] args) {
        // O diagrama UML documenta este sistema: Sistema, Usuario e Tarefa.
        Sistema sistema = new Sistema("Gestor de Tarefas", "1.0");
        Usuario usuario = new Usuario("Ana", "ana@email.com");
        Tarefa tarefa = new Tarefa("Estudar Java", "Fazer as atividades 11 a 20");

        sistema.iniciar();
        usuario.login();
        tarefa.exibir();
        tarefa.concluir();
        sistema.exibirInformacoes();
    }
}
