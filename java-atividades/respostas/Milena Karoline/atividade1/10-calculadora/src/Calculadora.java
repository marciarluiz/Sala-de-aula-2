public class Calculadora {

    public Calculadora() {
    }

    public double somar(double a, double b) {
        return a + b;
    }

    public double subtrair(double a, double b) {
        return a - b;
    }

    public double multiplicar(double a, double b) {
        return a * b;
    }

    public Resultado dividir(double a, double b) {
        if (b == 0) {
            return new Resultado("Nao e possivel dividir por zero.");
        }
        return new Resultado(a / b);
    }

    public Resultado calcular(Operacao operacao) {
        if (operacao.getTipo().equals("soma")) {
            return new Resultado(somar(operacao.getOperando1(), operacao.getOperando2()));
        } else if (operacao.getTipo().equals("subtracao")) {
            return new Resultado(subtrair(operacao.getOperando1(), operacao.getOperando2()));
        } else if (operacao.getTipo().equals("multiplicacao")) {
            return new Resultado(multiplicar(operacao.getOperando1(), operacao.getOperando2()));
        } else if (operacao.getTipo().equals("divisao")) {
            return dividir(operacao.getOperando1(), operacao.getOperando2());
        }
        return new Resultado("Operacao desconhecida: " + operacao.getTipo());
    }
}
