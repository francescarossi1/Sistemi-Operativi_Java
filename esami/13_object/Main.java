import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;

public class Main {
    public static void main(String[] args) {

        try {
            PipedOutputStream pos = new PipedOutputStream();
            PipedInputStream pis = new PipedInputStream(pos);

            SimulaVento sim = new SimulaVento(pos);
            MonitoraTurbina mon = new MonitoraTurbina(pis);

            sim.start();
            mon.start();

            Thread.sleep(30000);

            sim.termina();
            sim.join();

            mon.termina();
            mon.join();

        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}
