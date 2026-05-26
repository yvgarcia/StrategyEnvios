public class EnvioDHL implements IEnvioStrategy {

    @Override
    public float calcularCosto(float peso, float distancia) {
        return 50 + (peso * 2) + (distancia * 0.5f);
    }
}