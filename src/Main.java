public class Main {

    public static void main(String[] args) {

        CarritoCompras carrito = new CarritoCompras();

        System.out.println("=== DHL ===");
        carrito.setEstrategia(new EnvioDHL());
        carrito.realizarCheckout(10, 100);

        System.out.println();

        System.out.println("=== FedEx ===");
        carrito.setEstrategia(new EnvioFedEx());
        carrito.realizarCheckout(10, 100);

        System.out.println();

        System.out.println("=== Estafeta ===");
        carrito.setEstrategia(new EnvioEstafeta());
        carrito.realizarCheckout(10, 100);
    }
}
