import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PipedOutputStream;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class RilevatoreAria extends Thread {
    private PipedOutputStream pos;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);

    public RilevatoreAria(PipedOutputStream pos) {
        this.pos = pos;
    }

    @Override
    public void run() {
        isRunning.set(true);
        Random rand = new Random();
        
        long timestamp;

        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(pos))) {
            while (isRunning.get()) {
                int quantitaPollini = rand.nextInt(0, 111);
                timestamp = System.currentTimeMillis() / 1000;

                String message = quantitaPollini + " " + timestamp;

                bw.write(message);
                bw.newLine();
                bw.flush();

                Thread.sleep(12000);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (IOException e) {
            if (isRunning.get()) {
                e.printStackTrace();
            }
        }
    }

    public void termina() {
        isRunning.set(false);
        this.interrupt();
    }
}