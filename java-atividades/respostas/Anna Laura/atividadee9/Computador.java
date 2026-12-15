
package atividadee9;

public class Computador extends Dispositivo {

    private String sistemaOperacional;

    public Computador(String marca, String sistemaOperacional) {
        super(marca);
        this.sistemaOperacional = sistemaOperacional;
    }

    @Override
    public void ligar() {
        super.ligar();
        System.out.println(
            "Computador iniciando o sistema operacional "
            + sistemaOperacional
        );
    }
}
