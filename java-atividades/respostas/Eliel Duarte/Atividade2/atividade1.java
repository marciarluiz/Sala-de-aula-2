// ===== Main.java =====
class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos Silva", 8000.00, 2500.00);
        Vendedor vendedor = new Vendedor("Ana Souza", 3000.00, 1200.00);

        gerente.exibirDados();
        System.out.println("Salário calculado do gerente: R$ " + String.format("%.2f", gerente.calcularSalario()));
        System.out.println();
        vendedor.exibirDados();
        System.out.println("Salário calculado do vendedor: R$ " + String.format("%.2f", vendedor.calcularSalario()));
    }
}

// ===== Funcionario.java =====
class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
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
        this.salario = salario;
    }

    public double calcularSalario() {
        return salario;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Salário base: R$ " + String.format("%.2f", salario));
        System.out.println("Salário final: R$ " + String.format("%.2f", calcularSalario()));
    }
}

// ===== Gerente.java =====
class Gerente extends Funcionario {
    private double bonus;

    public Gerente(String nome, double salario, double bonus) {
        super(nome, salario);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    @Override
    public double calcularSalario() {
        return getSalario() + bonus;
    }

    @Override
    public void exibirDados() {
        System.out.println("Cargo: Gerente");
        super.exibirDados();
        System.out.println("Bônus: R$ " + String.format("%.2f", bonus));
    }
}

// ===== Vendedor.java =====
class Vendedor extends Funcionario {
    private double comissao;

    public Vendedor(String nome, double salario, double comissao) {
        super(nome, salario);
        this.comissao = comissao;
    }

    public double getComissao() {
        return comissao;
    }

    public void setComissao(double comissao) {
        this.comissao = comissao;
    }

    @Override
    public double calcularSalario() {
        return getSalario() + comissao;
    }

    @Override
    public void exibirDados() {
        System.out.println("Cargo: Vendedor");
        super.exibirDados();
        System.out.println("Comissão: R$ " + String.format("%.2f", comissao));
    }
}
