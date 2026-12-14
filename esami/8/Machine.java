import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.PipedOutputStream;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class Machine extends Thread {
    private int num_prodotti = 0;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);
    private final PipedOutputStream pos;

    public Machine(PipedOutputStream pos) {
        this.pos = pos;
        this.num_prodotti = 0;
    }

    /*
     * @Override
     * public void run() {
     * isRunning.set(true);
     * 
     * 
     * try {
     * while (isRunning.get()) {
     * Thread.sleep(750);
     * 
     * num_prodotti++;
     * float n = r.nextFloat(-1000, 1000);
     * 
     * String messaggio = num_prodotti + ";" + n + "\n";
     * byte[] dati = messaggio.getBytes(StandardCharsets.UTF_8);
     * 
     * pos.write(dati);
     * pos.flush();
     * }
     * } catch (InterruptedException | IOException e) {
     * e.printStackTrace();
     * } finally {
     * try {
     * pos.close();
     * } catch (IOException e) {
     * }
     * }
     * }
     */

   @Override
    public void run() {
        isRunning.set(true);
        Random random = new Random();

        try (ObjectOutputStream oos = new ObjectOutputStream(pos)) {
            while (isRunning.get()) {
                float num = random.nextFloat(-1000, 1001);
                num_prodotti++;

                Message m = new Message(num, num_prodotti);
                oos.writeObject(m);
                oos.flush();

                Thread.sleep(750);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void termina() {
        isRunning.set(false);
        this.interrupt();
    }
}