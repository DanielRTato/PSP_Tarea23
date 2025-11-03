import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

public class Supermercado {
    private final Semaphore cajas;
    private final AtomicInteger resultado = new AtomicInteger(0);

    public Supermercado (int numCajas) {
        this.cajas = new Semaphore(numCajas);
    }

    public void pagar(int importe, int idCliente) {
        try {
            cajas.acquire();
            System.out.println("El cliente " + idCliente + " pagó: " + importe + "€");

            resultado.addAndGet(importe);

        }catch (InterruptedException e) {
            Thread.currentThread().interrupt();
    } finally {
            cajas.release();
        }
    }

    public int getResultado() { return resultado.get(); }

}
