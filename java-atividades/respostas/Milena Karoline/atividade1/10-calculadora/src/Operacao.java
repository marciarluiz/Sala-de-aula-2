public class Operacao {
    private String tipo;
    private double operando1;
    private double operando2;

    public Operacao(String tipo, double operando1, double operando2) {
        this.tipo = tipo;
        this.operando1 = operando1;
        this.operando2 = operando2;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getOperando1() {
        return operando1;
    }

    public void setOperando1(double operando1) {
        this.operando1 = operando1;
    }

    public double getOperando2() {
        return operando2;
    }

    public void setOperando2(double operando2) {
        this.operando2 = operando2;
    }

    public String descricao() {
        String simbolo = "?";
        if (tipo.equals("soma")) {
            simbolo = "+";
        } else if (tipo.equals("subtracao")) {
            simbolo = "-";
        } else if (tipo.equals("multiplicacao")) {
            simbolo = "x";
        } else if (tipo.equals("divisao")) {
            simbolo = "/";
        }
        return operando1 + " " + simbolo + " " + operando2;
    }

    @Override
    public String toString() {
        return "Operacao [tipo=" + tipo + ", operando1=" + operando1 + ", operando2=" + operando2 + "]";
    }
}
