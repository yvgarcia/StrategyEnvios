public class EnvioFedEx implements IEnvioStrategy {

    @Override
    public float calcularCosto(float peso, float distancia) {
        return 80 + (peso * 1.8f) + (distancia * 0.4f);
    }
}