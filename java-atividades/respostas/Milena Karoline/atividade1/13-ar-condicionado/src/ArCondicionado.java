public class ArCondicionado {
    private String marca;
    private int temperatura;
    private boolean ligado;

    public ArCondicionado(String marca, int temperatura) {
        this.marca = marca;
        setTemperatura(temperatura);
        this.ligado = false;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(int temperatura) {
        if (temperatura < 16) {
            this.temperatura = 16;
        } else if (temperatura > 30) {
            this.temperatura = 30;
        } else {
            this.temperatura = temperatura;
        }
    }

    public boolean isLigado() {
        return ligado;
    }

    public void ligar() {
        ligado = true;
        System.out.println("Ar-condicionado " + marca + " ligado.");
    }

    public void desligar() {
        ligado = false;
        System.out.println("Ar-condicionado " + marca + " desligado.");
    }

    public void aumentarTemperatura() {
        if (!ligado) {
            System.out.println("Ar-condicionado desligado: ligue o aparelho para mudar a temperatura.");
            return;
        }
        if (temperatura < 30) {
            temperatura++;
        }
        System.out.println("Temperatura: " + temperatura + " graus.");
    }

    public void diminuirTemperatura() {
        if (!ligado) {
            System.out.println("Ar-condicionado desligado: ligue o aparelho para mudar a temperatura.");
            return;
        }
        if (temperatura > 16) {
            temperatura--;
        }
        System.out.println("Temperatura: " + temperatura + " graus.");
    }

    public void mostrarEstado() {
        String estado = ligado ? "ligado" : "desligado";
        System.out.println("Ar-condicionado " + marca + " - " + estado + ", temperatura " + temperatura + " graus");
    }

    @Override
    public String toString() {
        String estado = ligado ? "ligado" : "desligado";
        return "ArCondicionado [marca=" + marca + ", temperatura=" + temperatura + ", estado=" + estado + "]";
    }
}
