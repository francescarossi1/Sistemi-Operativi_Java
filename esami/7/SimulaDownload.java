import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaDownload extends Thread {
    private final AtomicBoolean isRunning = new AtomicBoolean(false);
    private Download dow = null;

    public SimulaDownload(Download dow) {
        this.dow = dow;
    }

    @Override
    public void run() {
        isRunning.set(true);

        Random rand = new Random();
        float num;

        while (isRunning.get()) {

            float precedente = dow.getLivello();
            num = rand.nextFloat(0, 0.26f);
            float nuovo=num+precedente;
            if (nuovo > 1) {
                dow.setLivello(1);
            } else {
                dow.setLivello(nuovo);
            }
            System.err.println(dow.getLivello());
            try{
                Thread.sleep(1000);

            }catch(InterruptedException e )
            {
                e.printStackTrace();
            }
        }

    }

    public void termina() {
        isRunning.set(false);
    }
}