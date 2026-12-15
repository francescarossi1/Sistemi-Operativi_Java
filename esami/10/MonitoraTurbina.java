import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.PipedInputStream;
import java.util.concurrent.atomic.AtomicBoolean;

public class MonitoraTurbina extends Thread {
    PipedInputStream pis;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);

    public MonitoraTurbina(PipedInputStream pis) {
        this.pis = pis;
    }

    @Override
    public void run() {
        VelocitaAttuale v;
        isRunning.set(true);
        try (ObjectInputStream ois = new ObjectInputStream(pis)) {
            while (isRunning.get()) {
                v = (VelocitaAttuale) ois.readObject();
                int velocita = v.getVelocitaVento();
                System.out.println(velocita);
                if (velocita > 90) {
                    System.out.println("allerta");
                }
            }
        } catch (EOFException e) {
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void termina() {
        isRunning.set(false);
    }
}