
// produttore 
import java.io.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class RilevatoreAria extends Thread {
    private PipedOutputStream pos = null;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);

    public RilevatoreAria(PipedOutputStream pos) {
        this.pos = pos;
    }

    @Override
    public void run() {
        isRunning.set(true);
        // incapsulamento per ottenere la pipe bufferizzata in scrittura
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(pos));

        while (isRunning.get()) {
            try {
                // invio valore pollini tra 0 e 110
                bw.write((int) (111.0 * Math.random()) + "");
                bw.newLine();

                // invio timestamp in secondi
                bw.write((System.currentTimeMillis() / 1000) + "");
                bw.newLine();

                bw.flush();

            } catch (IOException e) {
                e.printStackTrace();
            }

            try {
                Thread.sleep(12000); // 12 secondi di attesa
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void fermaRilevatoreAria() {
        isRunning.set(false);
    }

}
