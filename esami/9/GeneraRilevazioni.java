import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.PipedOutputStream;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class GeneraRilevazioni extends Thread {
    private PipedOutputStream pos;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);

    Random rand = new Random();
    int valore;
    long timestamp;

    public GeneraRilevazioni(PipedOutputStream pos) {
        this.pos = pos;
    }

    @Override
    public void run() {
        isRunning.set(true);

        try (ObjectOutputStream oos = new ObjectOutputStream(pos);) {

            while (isRunning.get()) {
                Thread.sleep(3000);

                valore = rand.nextInt(0, 201);
                timestamp = System.currentTimeMillis();

                Rilevazione ril = new Rilevazione(valore, timestamp);

                System.out.println(ril.getValore()+ " "+ril.getTimestamp());
                oos.writeObject(ril);
                oos.flush();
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
