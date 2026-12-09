// consumatore 
import java.io.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaBattito implements Runnable {
    private PipedOutputStream pos = null;
    private BufferedWriter bw = null;

    private final AtomicBoolean isRunning = new AtomicBoolean(false); // modifiche thread main visibili subito da t1

    public SimulaBattito(PipedOutputStream pos) {
        this.pos = pos;
        this.bw = new BufferedWriter(new OutputStreamWriter(this.pos));
    }

    @Override
    public void run() {
        isRunning.set(true); // thread attivo
        while (isRunning.get()) {
            try {

                Thread.sleep(2000); // 2 sec

                int bpm = 40 + (int) (Math.random() * 161); // genera numero casuale tra 40 e 200 inclusi
                                                            // random da 0 a 1 compresi *161 +40 = [40, 200]
                bw.write(Integer.toString(bpm)); // converte int a stringa
                bw.newLine(); // \n
                bw.flush(); // forza svuotamento immediato del buffer nella pipe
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
            bw.close(); // EOF
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
