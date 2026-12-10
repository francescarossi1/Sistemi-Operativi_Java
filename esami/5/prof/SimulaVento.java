// scrittore 


import java.io.ObjectOutputStream;
import java.io.PipedOutputStream;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;


public class SimulaVento extends Thread {
    private PipedOutputStream pos;
    private AtomicBoolean isRunning;

    public SimulaVento(PipedOutputStream pos) {
        this.pos = pos;
        isRunning = new AtomicBoolean(true);
    }

    @Override
    public void run() {

        Random rand = new Random();
        int velocitaVento;
        long timestamp;
        VelocitaAttuale v;

        try (ObjectOutputStream oos = new ObjectOutputStream(pos);) {
            while (isRunning.get()) {
                velocitaVento = rand.nextInt(0, 121);
                timestamp = System.currentTimeMillis();
                v = new VelocitaAttuale(velocitaVento, timestamp); // valori da inviare
                oos.writeObject(v);
                sleep(4000);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void termina() {
        isRunning.set(false);
    }
}
