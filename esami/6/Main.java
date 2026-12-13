import java.io.*;

public class Main {
    public static void main(String[] args) {
        PipedInputStream pis = new PipedInputStream();
        PipedOutputStream pos = null;

        try {
            pos = new PipedOutputStream(pis);
        } catch (IOException e) {
            e.printStackTrace();
        }

        InputUtente iu = new InputUtente(pos);
        Thread t1 = new Thread(iu);
        t1.start();

        ScansionaInput si = new ScansionaInput(pis);
        Thread t2 = new Thread(si);
        t2.start();

        try {
            Thread.sleep(30000);
            iu.termin();
            si.termina();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
