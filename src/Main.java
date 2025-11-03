public class Main {
    public static void main(String[] args) {

        int numCajas = 5; // Cantidad de cajas
        int numClientes = 10; // Cantidad de clientes

        Supermercado supermercado = new Supermercado(numCajas);

        Thread[] clientes = new Thread[numClientes];
        for (int i = 0; i < numClientes; i++) {
            clientes[i] = new Thread(new Cliente(i + 1, supermercado));
            clientes[i].start();
        }

        for (Thread cliente : clientes) {
            try {
                cliente.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println("Hilo Principal - Cantidad final: " + supermercado.getResultado());


    }
}
