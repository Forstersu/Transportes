package transporte;

public class Onibus extends Transporte implements Transportavel {

    public Onibus(int capacidade, double velocidadeMaxima) {
        super(capacidade, velocidadeMaxima);
    }

    @Override
    public String transportar() {
        return "Ônibus transportando " + capacidade + " passageiros, a uma velocidade máxima de " + velocidadeMaxima + " km/h.";
    }
}