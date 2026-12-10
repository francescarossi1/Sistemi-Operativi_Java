import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaConsumi implements Runnable {
    private Consumi consumo;
    private AtomicBoolean isRunning;

    public SimulaConsumi(Consumi consumo) {
        isRunning = new AtomicBoolean(true);
        this.consumo = consumo;
    }

    @Override
    public void run() {
        Random rand = new Random();
        float num;

        try {
            while (isRunning.get()) {
                num = rand.nextFloat(0, 31);
                consumo.setConsumo(num);

                System.out.println(num);

                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
            System.out.println("thread terminato");
        } catch (Exception e) {
            System.out.println("Errore " + e);
        }
    }

    public void termina() {
        isRunning.set(false);
    }
}
