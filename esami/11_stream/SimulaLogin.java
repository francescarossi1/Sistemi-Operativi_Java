import java.io.IOException;
import java.io.PipedOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaLogin extends Thread {
    private PipedOutputStream pos;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);

    public SimulaLogin(PipedOutputStream pos) {
        this.pos = pos;
    }

    @Override
    public void run() {
        isRunning.set(true);

        Random rand = new Random();
        int numeroTentativi = 0;
        while (isRunning.get()) {
            try {

                numeroTentativi = rand.nextInt(0, 51);
                String messaggio = "" + numeroTentativi;
                byte[] data = messaggio.getBytes(StandardCharsets.UTF_8);
                pos.write(data, 0, data.length);
                pos.flush();

                Thread.sleep(10000);
            } catch (IOException e) {
                e.printStackTrace();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }
        try {
            pos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void termina() {
        isRunning.set(false);
    }
}