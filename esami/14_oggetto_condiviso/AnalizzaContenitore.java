
import java.util.concurrent.atomic.AtomicBoolean;

public class AnalizzaContenitore extends Thread {
    Contenitore c;

    private final AtomicBoolean isRunning = new AtomicBoolean(false);

    public AnalizzaContenitore(Contenitore c) {
        this.c=c;
    }

    @Override
    public void run() {
        isRunning.set(true);

        
        try {
            while (isRunning.get()) {
                int livello = c.getLivello();

                Thread.sleep(3000);
                System.out.println(livello);
                if (livello < 20) {
                    System.out.println("esaurimento");
                }
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }

    public void termina() {
        isRunning.set(false);
    }
}
