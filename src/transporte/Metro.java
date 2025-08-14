package transporte;

public class Metro extends Transporte implements Transportavel {

    public Metro(int capacidade, double velocidadeMaxima) {
        super(capacidade, velocidadeMaxima);
    }

    @Override
    public String transportar() {
        return "Metrô transportando " + capacidade + " passageiros, a uma velocidade máxima de " + velocidadeMaxima + " km/h.";
    }
}