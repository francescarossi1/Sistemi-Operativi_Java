import java.io.IOException;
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
        byte[] buffer = new byte[1024];
        int bytesLetti;
        String velocita, timestamp;

        try {
            while (isRunning.get() && (bytesLetti = pis.read(buffer)) != -1) {
                String dato = new String(buffer, 0, bytesLetti);

                if (dato.length() > 13) {
                    // I due write sono arrivati attaccati in un'unica read
                    int splitIndex = dato.length() - 13;
                    velocita = dato.substring(0, splitIndex);
                    timestamp = dato.substring(splitIndex);
                } else {
                    // Arrivata solo velocita, leggo timestamp nella seconda read
                    velocita = dato;
                    int bytesTimestamp = pis.read(buffer);
                    if (bytesTimestamp == -1) {
                        break;
                    }
                    timestamp = new String(buffer, 0, bytesTimestamp);
                }

                System.out.println("Oggetto ricevuto");
                System.out.println("Velocita: " + velocita);
                System.out.println("Timestamp: " + timestamp);

                if (Float.parseFloat(velocita) > 90) {
                    System.out.println("Warning: allerta danneggiamento");
                }
            }
        } catch (IOException e) {
            System.out.println("Terminazione: " + e);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                pis.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void termina() {
        isRunning.set(false);
    }
}