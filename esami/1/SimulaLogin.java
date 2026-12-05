import java.util.concurrent.atomic.AtomicBoolean;
import java.io.*;
import java.nio.charset.Charset;


// produttore 
public class SimulaLogin extends Thread {
    private PipedOutputStream pos;
    private AtomicBoolean isRunning = new AtomicBoolean(true); // thread safe

    public SimulaLogin(PipedOutputStream pos) {
        this.pos = pos;
    }

    @Override
    public void run() {
        while (isRunning.get()) {
            try {
                int numeroTentativi = (int) (Math.random() * 51);

                // conversione da int -> String -> byte[]
                String msg = "" + numeroTentativi;
                byte[] data = msg.getBytes(Charset.forName("UTF-8"));

                pos.write(data, 0, data.length);
                pos.flush(); // forza l'invio immediato nella pipe
                System.out.println("Valore rilevato: " + numeroTentativi);

                Thread.sleep(10 * 1000); // attesa di 10 secondi

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        try {
            pos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("SimulaLogin terminato");
    }

    public void termina() { // ferma thread
        isRunning.set(false);
    }
}
