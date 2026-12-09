
// consumatore 
import java.io.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class MonitoraPaziente implements Runnable {
    private PipedInputStream pis = null;
    private BufferedReader br = null;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);

    public MonitoraPaziente(PipedInputStream pis) {
        this.pis = pis;
        this.br = new BufferedReader(new InputStreamReader(this.pis));
    }

    @Override
    public void run() {
        isRunning.set(true);
        try {
            String line;

            // br.readLine() attende \n
            while (isRunning.get() && (line = br.readLine()) != null) {
                int bpm = Integer.parseInt(line); // converte stringa ricevuta in int
                System.out.println("frequenza cardiaca " + bpm + "bpm");

                if (bpm > 120) {
                    System.out.println("rischio tachicardia (" + bpm + "bpm)");
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
