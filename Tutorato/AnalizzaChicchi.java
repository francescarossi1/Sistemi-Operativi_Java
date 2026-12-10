import java.util.concurrent.atomic.AtomicBoolean;

public class AnalizzaChicchi extends Thread {
    private Contenitore contenitore;
    private AtomicBoolean isRunning = new AtomicBoolean(true);

    public AnalizzaChicchi(Contenitore contenitore) {
        this.contenitore = contenitore;
    }

    public void run() {
        isRunning.set(true);

        while (isRunning.get()) {
            int livello = contenitore.getLivello();
            System.out.println("Livello di chicchi" + livello + "%");

            if (livello < 20) {
                System.out.println("WARNING: scorte di chicchi <20");
            }
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }
    }

    public void termina() {
        isRunning.set(false);
    }
}
