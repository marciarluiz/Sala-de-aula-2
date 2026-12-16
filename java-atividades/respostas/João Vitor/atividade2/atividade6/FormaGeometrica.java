/*
 * Atividade 6 - Sistema de Formas Geométricas
 * Autor: João Vitor Pereira Maciel
 * Classe abstrata: cada forma calcula a área do seu jeito.
 */
public abstract class FormaGeometrica {

    public abstract double calcularArea();

    public void exibirResultado() {
        System.out.printf("Área encontrada: %.2f unidades quadradas.%n", calcularArea());
    }
}
