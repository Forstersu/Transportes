package transporte;

public class Taxi extends Transporte implements Transportavel {

    public Taxi(int capacidade, double velocidadeMaxima) {
        super(capacidade, velocidadeMaxima);
    }

    @Override
    public String transportar() {
        return "Táxi transportando " + capacidade + " passageiros, a uma velocidade máxima de " + velocidadeMaxima + " km/h.";
    }
}