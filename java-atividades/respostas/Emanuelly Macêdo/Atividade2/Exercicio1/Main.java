package Atividade2.Exercicio1;

public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos", 3000, 1000);
        Vendedor vendedor = new Vendedor("Ana", 2000, 500);

        System.out.println("Salário do gerente: " +
                gerente.calcularSalario());

        System.out.println("Salário do vendedor: " +
                vendedor.calcularSalario());
    }

    private static class Gerente {
        private final double salarioBase;
        private final double bonus;

        Gerente(String nome, double salarioBase, double bonus) {
            this.salarioBase = salarioBase;
            this.bonus = bonus;
        }

        double calcularSalario() {
            return salarioBase + bonus;
        }
    }

    private static class Vendedor {
        private final double salarioBase;
        private final double comissao;

        Vendedor(String nome, double salarioBase, double comissao) {
            this.salarioBase = salarioBase;
            this.comissao = comissao;
        }

        double calcularSalario() {
            return salarioBase + comissao;
        }
    }
}
    

