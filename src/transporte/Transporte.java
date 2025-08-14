package transporte;

public abstract class Transporte {
    protected int capacidade;
    protected double velocidadeMaxima;

    public Transporte(int capacidade, double velocidadeMaxima) {
        this.capacidade = capacidade;
        this.velocidadeMaxima = velocidadeMaxima;
    }
}