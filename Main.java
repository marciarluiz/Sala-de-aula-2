import atividade01.*;
import atividade02.*;
import atividade03.*;
import atividade04.*;
import atividade05.*;
import atividade06.*;
import atividade07.*;
import atividade08.*;
import atividade09.*;
import atividade10.*;

public class Main {

    public static void main(String[] args) {

        /// Atividade 1 - Sistema de Funcionários
        System.out.println("\n=== Atividade 1 - Sistema de Funcionários ===");

        System.out.println("\nGerente");
        Gerente gerente = new Gerente("Fernanda Ramos", 5000, 800);
        gerente.exibirDados();

        System.out.println("\nVendedor");
        Vendedor vendedor = new Vendedor("Paulo", 2500, 450);
        vendedor.exibirDados();

        /// Atividade 2 - Sistema de Animais
        System.out.println("\n=== Atividade 2 - Sistema de Animais ===");

        System.out.println("\nCachorro");
        Cachorro cachorro = new Cachorro("Bob", 4, "Labrador");
        cachorro.exibirDados();
        cachorro.emitirSom();

        System.out.println("\nGato");
        Gato gato = new Gato("Luna", 2, "Preta");
        gato.exibirDados();
        gato.emitirSom();

        /// Atividade 3 - Sistema de Veículos
        System.out.println("\n=== Atividade 3 - Sistema de Veículos ===");

        System.out.println("\nCarro");
        Carro carro = new Carro("Fiat", "Argo", 2024, 4);
        carro.exibirInformacoes();
        carro.ligar();

        System.out.println("\nMoto");
        Moto moto = new Moto("Honda", "CG", 2025, 160);
        moto.exibirInformacoes();
        moto.ligar();

        /// Atividade 4 - Sistema de Produtos
        System.out.println("\n=== Atividade 4 - Sistema de Produtos ===");

        System.out.println("\nProduto eletrônico");
        ProdutoEletronico produtoEletronico1 = new ProdutoEletronico("Notebook", 3500, 12);
        produtoEletronico1.exibirProduto();

        System.out.println("\nProduto eletrônico");
        ProdutoEletronico produtoEletronico2 = new ProdutoEletronico("Fone", 150, 6);
        produtoEletronico2.exibirProduto();

        System.out.println("\nProduto alimentício");
        ProdutoAlimenticio produtoAlimenticio1 = new ProdutoAlimenticio("Arroz", 30, "15/10/2027");
        produtoAlimenticio1.exibirProduto();

        System.out.println("\nProduto alimentício");
        ProdutoAlimenticio produtoAlimenticio2 = new ProdutoAlimenticio("Café", 20, "01/06/2027");
        produtoAlimenticio2.exibirProduto();

        /// Atividade 5 - Sistema Bancário
        System.out.println("\n=== Atividade 5 - Sistema Bancário ===");

        System.out.println("\nConta corrente");
        ContaCorrente contaCorrente = new ContaCorrente("Fernanda Ramos", 1000, 5);
        contaCorrente.exibirSaldo();
        contaCorrente.depositar(200);
        contaCorrente.exibirSaldo();
        contaCorrente.sacar(100);
        contaCorrente.exibirSaldo();

        System.out.println("\nConta poupança");
        ContaPoupanca contaPoupanca = new ContaPoupanca("Lara", 500, 0.5);
        contaPoupanca.exibirSaldo();
        contaPoupanca.depositar(200);
        contaPoupanca.exibirSaldo();
        contaPoupanca.sacar(100);
        contaPoupanca.exibirSaldo();

        /// Atividade 6 - Sistema de Formas Geométricas
        System.out.println("\n=== Atividade 6 - Sistema de Formas Geométricas ===");

        System.out.println("\nCírculo");
        Circulo circulo = new Circulo(3);
        circulo.exibirResultado();

        System.out.println("\nRetângulo");
        Retangulo retangulo = new Retangulo(4, 6);
        retangulo.exibirResultado();

        /// Atividade 7 - Sistema de Biblioteca
        System.out.println("\n=== Atividade 7 - Sistema de Biblioteca ===");

        System.out.println("\nLivro");
        Livro livro1 = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        livro1.exibirInformacoes();

        System.out.println("\nLivro");
        Livro livro2 = new Livro("O Quinze", 1930, "Rachel de Queiroz");
        livro2.exibirInformacoes();

        System.out.println("\nRevista");
        Revista revista1 = new Revista("Ciência Hoje", 2023, 400);
        revista1.exibirInformacoes();

        System.out.println("\nRevista");
        Revista revista2 = new Revista("Vida Verde", 2025, 12);
        revista2.exibirInformacoes();

        /// Atividade 8 - Sistema de Pagamentos
        System.out.println("\n=== Atividade 8 - Sistema de Pagamentos ===");

        System.out.println("\nComprovante Pix");
        PagamentoPix pagamentoPix = new PagamentoPix(120, "loja@example.com");
        pagamentoPix.processarPagamento();
        pagamentoPix.exibirComprovante();

        System.out.println("\nComprovante de cartão");
        PagamentoCartao pagamentoCartao = new PagamentoCartao(600, 3);
        pagamentoCartao.processarPagamento();
        pagamentoCartao.exibirComprovante();

        /// Atividade 9 - Sistema de Dispositivos Eletrônicos
        System.out.println("\n=== Atividade 9 - Sistema de Dispositivos Eletrônicos ===");

        System.out.println("\nTelevisão");
        Televisao televisao = new Televisao("LG", false, 8);
        televisao.exibirEstado();
        televisao.ligar();
        televisao.exibirEstado();
        televisao.desligar();
        televisao.exibirEstado();

        System.out.println("\nComputador");
        Computador computador = new Computador("Dell", false, "Linux");
        computador.exibirEstado();
        computador.ligar();
        computador.exibirEstado();
        computador.desligar();
        computador.exibirEstado();

        /// Atividade 10 - Sistema de Transporte
        System.out.println("\n=== Atividade 10 - Sistema de Transporte ===");

        System.out.println("\nÔnibus");
        Onibus onibus1 = new Onibus("Urbano", 45, 4.5);
        onibus1.exibirInformacoes();
        onibus1.mover();

        System.out.println("\nÔnibus");
        Onibus onibus2 = new Onibus("Executivo", 40, 8);
        onibus2.exibirInformacoes();
        onibus2.mover();

        System.out.println("\nBicicleta");
        Bicicleta bicicleta1 = new Bicicleta("Caloi", 1, "Urbana");
        bicicleta1.exibirInformacoes();
        bicicleta1.mover();

        System.out.println("\nBicicleta");
        Bicicleta bicicleta2 = new Bicicleta("Oggi", 1, "Mountain bike");
        bicicleta2.exibirInformacoes();
        bicicleta2.mover();
    }
}
