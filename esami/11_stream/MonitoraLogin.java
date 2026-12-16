import java.io.IOException;
import java.io.PipedInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

public class MonitoraLogin extends Thread {
    private PipedInputStream pis;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);

    public MonitoraLogin(PipedInputStream pis) {
        this.pis = pis;
    }

    @Override
    public void run() {
        isRunning.set(true);

        while (isRunning.get()) {

            try {
                byte[] data = new byte[1024];
                int nread = 0;

                while ((nread = pis.read(data)) > 0) {
                    byte[] buffer = Arrays.copyOfRange(data, 0, nread);
                    String messaggio = new String(buffer, StandardCharsets.UTF_8);

                    int numeroTentativi = Integer.parseInt(messaggio);

                    if (numeroTentativi > 20) {
                        System.out.println("allerta");
                    }

                    System.out.println("num tentativi " + numeroTentativi);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }

        }
        
    }

   
}
