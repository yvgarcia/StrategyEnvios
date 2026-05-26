public class EnvioEstafeta implements IEnvioStrategy {

    @Override
    public float calcularCosto(float peso, float distancia) {
        return 40 + (peso * 2.5f) + (distancia * 0.6f);
    }
}