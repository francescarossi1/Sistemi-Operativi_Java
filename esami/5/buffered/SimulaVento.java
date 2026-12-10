// scrittore 


import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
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

        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(pos));) {
            while (isRunning.get()) {
                velocitaVento = rand.nextInt(0, 121);
                timestamp = System.currentTimeMillis();
                
                //
                bw.write(""+velocitaVento);
                bw.newLine(); //invia 
                bw.flush();
                bw.write(""+timestamp);
                bw.newLine();
                bw.flush();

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
