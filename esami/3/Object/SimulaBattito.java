import java.io.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaBattito implements Runnable {
    private PipedOutputStream pos = null;
    private ObjectOutputStream oos = null; // Corretto: ObjectOutputStream
    private final AtomicBoolean isRunning = new AtomicBoolean(false);

    public SimulaBattito(PipedOutputStream pos) {
        this.pos = pos;
        try {
            this.oos = new ObjectOutputStream(this.pos);
            this.oos.flush(); // Invia subito l'header per non bloccare ObjectInputStream
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        isRunning.set(true);
        while (isRunning.get()) {
            try {
                Thread.sleep(2000);
                int bpm = 40 + (int) (Math.random() * 161);

                oos.writeObject(bpm); // Autoboxing int -> Integer (Serializable)
                oos.flush();
                System.out.println("valore rilevato: " + bpm);

            } catch (InterruptedException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
                break;
            }
        }
    }

    public void termina() {
        isRunning.set(false);
        try {
            if (oos != null) {
                oos.close(); // Corretto: chiude oos (invia EOF)
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}