public class CarritoCompras {

    private IEnvioStrategy estrategiaEnvio;

    public void setEstrategia(IEnvioStrategy estrategiaEnvio) {
        this.estrategiaEnvio = estrategiaEnvio;
    }

    public void realizarCheckout(float peso, float distancia) {

        if (estrategiaEnvio == null) {
            System.out.println("Debe seleccionar una estrategia de envío.");
            return;
        }

        float costo = estrategiaEnvio.calcularCosto(peso, distancia);

        System.out.println("Costo del envío: $" + costo);
    }
}