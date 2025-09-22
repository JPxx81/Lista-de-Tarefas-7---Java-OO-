public class Trem implements IMeioTransporte {

    private int velocidadeAtual = 0;
    private static final int VELOCIDADE_MAXIMA = 250;

    @Override
    public void acelerar(int aumentoVelocidade) {
        if (aumentoVelocidade < 0) {
            throw new IllegalArgumentException("O aumento de velocidade nao pode ser negativo.");
        }
        if (velocidadeAtual + aumentoVelocidade > VELOCIDADE_MAXIMA) {
            throw new IllegalStateException("O trem nao pode ultrapassar a velocidade maxima de " + VELOCIDADE_MAXIMA + " km/h.");
        }
        this.velocidadeAtual += aumentoVelocidade;
        System.out.println("Trem acelerando. Velocidade atual: " + velocidadeAtual + " km/h.");
    }

    @Override
    public void frear(int reducaoVelocidade) {
        if (reducaoVelocidade < 0) {
            throw new IllegalArgumentException("A reducao de velocidade nao pode ser negativa.");
        }
        if (velocidadeAtual - reducaoVelocidade < 0) {
            this.velocidadeAtual = 0;
        } else {
            this.velocidadeAtual -= reducaoVelocidade;
        }
        System.out.println("Trem freando. Velocidade atual: " + velocidadeAtual + " km/h.");
    }
}