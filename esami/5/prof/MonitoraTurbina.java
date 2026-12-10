import java.io.IOException;
import java.io.ObjectInputStream;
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
        VelocitaAttuale v;
        try (ObjectInputStream ois = new ObjectInputStream(pis);) {
            while (isRunning.get()) {
                v = (VelocitaAttuale) ois.readObject();
                System.out.println("oggetto ricevuto");
                System.out.println("velocita" + v.getVelocitaVento());
                System.out.println("Timestamp" + v.getTimestamp());

                if (v.getVelocitaVento() > 90) {
                    System.out.println("warning allerta danneggiamento");
                }
            }
        } catch (IOException e) { // su object
            System.out.println("terminazione " + e);
        } catch (Exception e) {
            e.printStackTrace();
        }

    } // no sleep perche read è bloccante

    public void termina() {
        isRunning.set(false);
    }
}
