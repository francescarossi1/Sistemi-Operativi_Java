import java.io.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class InputUtente implements Runnable {
    private PipedOutputStream pos = null;
    final private AtomicBoolean isRunning = new AtomicBoolean(false);

    public InputUtente(PipedOutputStream pos) {
        this.pos = pos;
    }

    @Override
    public void run() {
        isRunning.set(true);

        final BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(pos));
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        while (isRunning.get()) {
            System.out.println("Inserisci una stringa");

            try {
                String line = br.readLine();

                System.out.println(Thread.currentThread() + line + "letto   ");

                bw.write(line);
                bw.newLine();
                bw.flush();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void termin() {
        isRunning.set(false);
    }
}