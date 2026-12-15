import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.PipedOutputStream;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaVento extends Thread {

    PipedOutputStream pos;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);

    public SimulaVento(PipedOutputStream pos) {
        this.pos = pos;
    }

    @Override
    public void run() {
        isRunning.set(true);

        Random rand;
        int velocita;
        long timestamp;
        VelocitaAttuale v;

        try (ObjectOutputStream oos = new ObjectOutputStream(pos)) {
            while (isRunning.get()) {
                rand = new Random();
                velocita = rand.nextInt(0, 121);

                timestamp = System.currentTimeMillis();

                v = new VelocitaAttuale(velocita, timestamp);

                oos.writeObject(v);
                oos.flush();

                Thread.sleep(4000);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void termina() {
        isRunning.set(false);
    }

}
