import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaContenitore extends Thread {
    private Contenitore contenitore;

    private AtomicBoolean isRunning = new AtomicBoolean(true);

    public SimulaContenitore(Contenitore contenitore) {
        this.contenitore = contenitore;
    }

    public void run() {
        isRunning.set(true);
        while (isRunning.get()) {
            int livello = (int) (Math.random() * 101);
            contenitore.setlivello(livello);

            try {
                Thread.sleep(1000);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void termina()
    {
        isRunning.set(false);
    }

}
