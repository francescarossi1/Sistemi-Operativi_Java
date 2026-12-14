import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.PipedInputStream;
import java.util.concurrent.atomic.AtomicBoolean;

public class Quality extends Thread {
    private final PipedInputStream pis;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);

    public Quality(PipedInputStream pis) {
        this.pis = pis;
    }

    @Override
    public void run() {
        isRunning.set(true);

        try (ObjectInputStream ois = new ObjectInputStream(pis)) {
            while (isRunning.get()) {
                Message m = (Message) ois.readObject();
                float num = m.getNum();

                if (num > 0) {
                    System.out.println("OK");
                } else {
                    System.out.println("Errore, per pezzo numero " + m.getNumeroProdotti());
                }
            }
        } catch (EOFException e) {
            // Stream chiuso da Machine: terminazione regolare
        } catch (IOException | ClassNotFoundException e) {
            if (isRunning.get()) {
                e.printStackTrace();
            }
        }
    }

    public void termina() {
        isRunning.set(false);
    }
}