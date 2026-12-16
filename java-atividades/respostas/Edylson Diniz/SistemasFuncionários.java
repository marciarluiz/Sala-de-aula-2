public class Funcionario {

    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        setSalario(salario);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario >= 0) {
            this.salario = salario;
        } else {
            System.out.println("Salário inválido.");
        }
    }

    public double calcularSalario() {
        return salario;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.printf("Salário base: R$ %.2f%n", salario);
    }

  public class Gerente extends Funcionario {

    private double bonus;

    public Gerente(String nome, double salario, double bonus) {
        super(nome, salario);
        setBonus(bonus);
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        if (bonus >= 0) {
            this.bonus = bonus;
        } else {
            System.out.println("Bônus inválido.");
        }
    }

    @Override
    public double calcularSalario() {
        return getSalario() + bonus;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.printf("Bônus: R$ %.2f%n", bonus);
        System.out.printf("Salário total: R$ %.2f%n", calcularSalario());
    }
}

  public class Vendedor extends Funcionario {

    private double comissao;

    public Vendedor(String nome, double salario, double comissao) {
        super(nome, salario);
        setComissao(comissao);
    }

    public double getComissao() {
        return comissao;
    }

    public void setComissao(double comissao) {
        if (comissao >= 0) {
            this.comissao = comissao;
        } else {
            System.out.println("Comissão inválida.");
        }
    }

    @Override
    public double calcularSalario() {
        return getSalario() + comissao;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.printf("Comissão: R$ %.2f%n", comissao);
        System.out.printf("Salário total: R$ %.2f%n", calcularSalario());
    }
}

  public class Main {

    public static void main(String[] args) {
        Gerente gerente = new Gerente("Edylson Diniz", 5000.00, 1500.00);
        Vendedor vendedor = new Vendedor("Erlanea Diniz", 2500.00, 800.00);

        System.out.println("=== Gerente ===\n");
        gerente.exibirDados();

        System.out.println("\n=== Vendedor ===\n");
        vendedor.exibirDados();

        System.out.println("\n=== Salários calculados ===\n");
        System.out.printf("%s: R$ %.2f%n", gerente.getNome(), gerente.calcularSalario());
        System.out.printf("%s: R$ %.2f%n", vendedor.getNome(), vendedor.calcularSalario());

        System.out.println("\n=== Teste de regra (valor inválido) ===\n");
        gerente.setBonus(-100);
        vendedor.setComissao(-50);
    }
}


  
}
