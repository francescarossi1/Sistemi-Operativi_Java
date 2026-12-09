// consumatore 
import java.io.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class MonitoraPaziente implements Runnable {
    private PipedInputStream pis = null;
    private DataInputStream dis = null;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);

    public MonitoraPaziente(PipedInputStream pis) {
        this.pis = pis;
        this.dis = new DataInputStream(this.pis);
    }

    @Override
    public void run() {
        isRunning.set(true);
        try {
            while (isRunning.get()) {
                int bpm = dis.readInt(); // Legge 4 byte alla volta
                System.out.println("Frequenza cardiaca: " + bpm + " bpm");

                if (bpm > 120) {
                    System.out.println("warning: rischio tachicardia (" + bpm + " bpm)");
                }
            }
        } catch (EOFException e) { // 1. Va messo PRIMA di IOException e con la variabile 'e'
            System.out.println("Stream chiuso dal produttore.");
        } catch (IOException e) {  // 2. Va messo DOPO EOFException
            e.printStackTrace();
        } finally {
            try {
                if (dis != null) dis.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}