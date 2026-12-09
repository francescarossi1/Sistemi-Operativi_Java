import java.io.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class MonitoraPaziente implements Runnable {
    private PipedInputStream pis = null;
    private ObjectInputStream ois = null; // Dichiarato l'attributo ois
    private final AtomicBoolean isRunning = new AtomicBoolean(false);

    public MonitoraPaziente(PipedInputStream pis) {
        this.pis = pis; // Rimossa la vecchia riga this.br = ...
    }

    @Override
    public void run() {
        isRunning.set(true);
        try {
            // Creato nel run() perché legge l'header in modo bloccante
            this.ois = new ObjectInputStream(this.pis);

            while (isRunning.get()) {
                int bpm = (Integer) ois.readObject();
                System.out.println("Frequenza cardiaca: " + bpm + " bpm");
                if (bpm > 120) {
                    System.out.println("warning: rischio tachicardia (" + bpm + " bpm)");
                }
            }
        } catch (EOFException e) {
            // Normale terminazione quando SimulaBattito chiama oos.close()
            System.out.println("Stream oggetti chiuso dal produttore.");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            try {
                if (ois != null) ois.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}