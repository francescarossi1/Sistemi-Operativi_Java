import java.io.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class ScansionaInput implements Runnable {
    private PipedInputStream pis = null;
    final private AtomicBoolean isRunning = new AtomicBoolean(false);

    public ScansionaInput(PipedInputStream pis) {
        this.pis = pis;
    }

    @Override
    public void run() {
        isRunning.set(true);
        BufferedReader br = new BufferedReader(new InputStreamReader(pis));

        while (isRunning.get()) {
            String line = null;

            try {
                line = br.readLine();

            } catch (IOException e) {
                e.printStackTrace();
            }

            System.out.println("inviato " + line);

            if (line.equals("abcde") || line.equals("1234")) {
                System.out.println("pericolo");
            } else {
                System.out.println("ok");
            }
        }

    }

    public void termina() {
        isRunning.set(false);
    }
}
