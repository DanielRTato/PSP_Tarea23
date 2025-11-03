public class Cliente implements Runnable {
    private final int id;
    private final Supermercado supermercado ;

    public Cliente(int id, Supermercado supermercado) {
        this.id = id;
        this.supermercado = supermercado;
    }

    @Override
    public void run() {
        try {
            System.out.println("El cliente " + id + " está mirando que comprar");
            Thread.sleep((int)(Math.random() * 3000) + 1000); // Simula compra
            int importe = (int)(Math.random() * 100) + 1;

            supermercado.pagar(importe, id);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }
}
