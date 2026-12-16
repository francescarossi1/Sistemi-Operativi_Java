import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaContenitore extends Thread{
   Contenitore c;

    private final AtomicBoolean isRunning=new AtomicBoolean(false);

    public SimulaContenitore(Contenitore c)
    {
        this.c=c;
    }
    @Override
    public void run() {
        isRunning.set(true); 

        Random rand=new Random(); 
        int num=0;

        while(isRunning.get())
        {
            num=rand.nextInt(0,101);
            c.setLivello(num);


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
