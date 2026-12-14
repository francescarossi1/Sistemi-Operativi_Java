import java.util.concurrent.atomic.AtomicBoolean;

public class AnalizzaDownload extends Thread {
    private final AtomicBoolean isRunning = new AtomicBoolean(false);
    private Download dow = null;

    public AnalizzaDownload(Download dow) {
        this.dow = dow;
    }

    @Override
    public void run() {
        isRunning.set(true);

        while (isRunning.get()) {

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            float percentuale = dow.getLivello();
            if (percentuale > 0.8) {
                System.out.println("download quasi completato"+percentuale);
            }

        }

    }

    public void termina() {
        isRunning.set(false);
    }
}