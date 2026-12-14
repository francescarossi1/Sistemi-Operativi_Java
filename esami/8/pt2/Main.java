import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;

public class Main {
    public static void main(String[] args) {
        PipedInputStream pis = new PipedInputStream();
        PipedOutputStream pos = null;
        Overall over = new Overall();

        try {
            pos = new PipedOutputStream(pis);
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(-1);
        }

        Machine machine = new Machine(pos);
        machine.start();

        Quality quality = new Quality(pis, over);
        quality.start();

        boolean keepGoing = true;

        while (keepGoing) { // senno ciclo infinito
            try {
                Thread.sleep(1000);

                if (over.getDifetti() > over.getCorretti()) {
                    System.out.println("difetti > di corretti: " + over.getDifetti()+ " difettosi "+ over.getCorretti()+" corretti");

                    machine.termina();
                    quality.termina();

                    keepGoing = false;
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        try {
            machine.join();
            quality.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}