import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;

public class Main {
    public static void main(String[] args) {
        try {
            PipedOutputStream pos=new PipedOutputStream();
            PipedInputStream pis = new PipedInputStream(pos);

            SimulaLogin simula = new SimulaLogin(pos);
            MonitoraLogin monitora = new MonitoraLogin(pis);

            simula.start();
            monitora.start();

            Thread.sleep(120000);

            simula.termina();
            simula.join();

           
            monitora.join();
        } catch (IOException e) {
            e.printStackTrace();
        }catch(InterruptedException e )
        {
            e.printStackTrace();
        }
    }

}
