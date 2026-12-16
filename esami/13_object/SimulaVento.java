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

        Random rand = new Random();
        int vel;
        long time;
        VelocitaAttuale v;
        try (ObjectOutputStream oos = new ObjectOutputStream(pos)) {
            while (isRunning.get()) {
                vel = rand.nextInt(0, 121);
                time = System.currentTimeMillis();
                v = new VelocitaAttuale(vel, time);
                try {
                    oos.writeObject(v);
                    oos.flush();

                    Thread.sleep(4000);
                } catch (IOException e) {
                    e.printStackTrace();
                }catch(InterruptedException e )
                {
                    Thread.currentThread().interrupt();
                }

            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void termina() {
        isRunning.set(false);
        this.interrupt();
    }
}