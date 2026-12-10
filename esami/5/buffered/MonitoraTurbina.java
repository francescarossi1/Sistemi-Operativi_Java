import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PipedInputStream;
import java.util.concurrent.atomic.AtomicBoolean;

public class MonitoraTurbina extends Thread {
    private PipedInputStream pis;
    private AtomicBoolean isRunning;

    public MonitoraTurbina(PipedInputStream pis) {
        this.pis = pis;
        isRunning = new AtomicBoolean(true);
    }

    @Override
    public void run() {
        String velocita, timestamp;
        try (BufferedReader br = new BufferedReader(new InputStreamReader(pis))) { // chiude in automatico
            while (isRunning.get() && (velocita=br.readLine()) != null) {
    
                timestamp = br.readLine();
                if (timestamp==null)
                {
                    break;
                }

                System.out.println("oggetto ricevuto");
                System.out.println("velocita" + velocita);
                System.out.println("Timestamp" + timestamp);

                if (Float.parseFloat(velocita) > 90) {
                    System.out.println("warning allerta danneggiamento");
                }
            }
        } catch (IOException e) { 
            System.out.println("terminazione " + e);
        } catch (Exception e) {
            e.printStackTrace();
        }

    } // no sleep perche read è bloccante

    public void termina() {
        isRunning.set(false);
    }
}
