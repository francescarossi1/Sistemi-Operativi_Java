import java.io.PipedInputStream;
import java.io.PipedOutputStream;

public class Main {
    public static void main(String[] args) {

        try {
            PipedOutputStream pos = new PipedOutputStream();
            PipedInputStream pis = new PipedInputStream(pos);
            SimulaVento simula = new SimulaVento(pos);
            MonitoraTurbina monitora = new MonitoraTurbina(pis);
            simula.start(); // sono thread non serve thread t1
            monitora.start();

            Thread.sleep(30000);

            simula.termina();
            monitora.termina();

            simula.join();
            monitora.join();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}