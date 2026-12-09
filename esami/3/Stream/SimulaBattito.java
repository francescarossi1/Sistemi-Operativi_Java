
// consumatore 
import java.io.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaBattito implements Runnable {
    private PipedOutputStream pos = null;
    private DataOutputStream dos = null; // modificato

    private final AtomicBoolean isRunning = new AtomicBoolean(false); // modifiche thread main visibili subito da t1

    public SimulaBattito(PipedOutputStream pos) {
        this.pos = pos;
        this.dos = new DataOutputStream(this.pos); // modificato
    }

    @Override
    public void run() {
        isRunning.set(true); // thread attivo
        while (isRunning.get()) {
            try {

                Thread.sleep(2000); // 2 sec

                int bpm = 40 + (int) (Math.random() * 161); // genera numero casuale tra 40 e 200 inclusi
                                                            // random da 0 a 1 compresi *161 +40 = [40, 200]
                dos.writeInt(bpm); // modificato
                dos.flush(); // modificato
                System.out.println("valore rilevato " + bpm);

            } catch (InterruptedException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
                break;
            }

        }
    }

    public void termina() {
        isRunning.set(false); // per far terminare ciclo while di run()
        try {
            dos.close(); // modificato
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
