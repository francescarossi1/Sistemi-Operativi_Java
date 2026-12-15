
import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;

public class Main {
    public static void main(String[] args) {

        try {
            PipedOutputStream pos = new PipedOutputStream();
            PipedInputStream pis = new PipedInputStream(pos);

            SimulaVento simula = new SimulaVento(pos);
            MonitoraTurbina monitora = new MonitoraTurbina(pis);

            simula.start();
            monitora.start();

            Thread.sleep(30000);

            simula.termina();
            simula.interrupt();
            simula.join();

            monitora.termina();
            monitora.join();

        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}