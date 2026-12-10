// scrittore 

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
        String velocita_str, timestamp_str;

        try {
            while (isRunning.get()) {
                velocitaVento = rand.nextInt(0, 121);
                timestamp = System.currentTimeMillis();

                velocita_str = "" + velocitaVento;
                timestamp_str = "" + timestamp;
                pos.write(velocita_str.getBytes());
                pos.flush();
                pos.write(timestamp_str.getBytes());
                pos.flush();

                sleep(4000);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            pos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void termina() {
        isRunning.set(false);
    }
}
